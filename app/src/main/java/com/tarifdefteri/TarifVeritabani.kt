package com.tarifdefteri

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

/** Tarifleri telefonun içinde SQLite ile saklar; internet gerekmez. */
class TarifVeritabani(context: Context) :
    SQLiteOpenHelper(context.applicationContext, "tarifler.db", null, SURUM) {

    override fun onConfigure(db: SQLiteDatabase) {
        // Tarif silinince malzemeleri de silinsin diye gerekli.
        db.setForeignKeyConstraintsEnabled(true)
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE tarif (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "ad TEXT NOT NULL, " +
                "sure_dk INTEGER NOT NULL, " +
                "kisi INTEGER NOT NULL, " +
                "yapilis TEXT NOT NULL)"
        )
        db.execSQL(
            "CREATE TABLE malzeme (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "tarif_id INTEGER NOT NULL REFERENCES tarif(id) ON DELETE CASCADE, " +
                "ad TEXT NOT NULL, " +
                "miktar TEXT NOT NULL)"
        )
        evdekilerTablosunuKur(db)
    }

    // Uygulamanın eski sürümü yüklüyse tarifler korunur, yalnızca yeni tablo eklenir.
    override fun onUpgrade(db: SQLiteDatabase, eskiSurum: Int, yeniSurum: Int) {
        if (eskiSurum < 2) evdekilerTablosunuKur(db)
    }

    private fun evdekilerTablosunuKur(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE evdeki (id INTEGER PRIMARY KEY AUTOINCREMENT, ad TEXT NOT NULL UNIQUE)")
    }

    fun evdekiler(): List<String> = readableDatabase
        .rawQuery("SELECT ad FROM evdeki ORDER BY id", null)
        .use { c -> buildList { while (c.moveToNext()) add(c.getString(0)) } }

    fun evdekiEkle(ad: String) {
        val degerler = ContentValues().apply { put("ad", ad) }
        writableDatabase.insertWithOnConflict(
            "evdeki", null, degerler, SQLiteDatabase.CONFLICT_IGNORE
        )
    }

    fun evdekiSil(ad: String) {
        writableDatabase.delete("evdeki", "ad = ?", arrayOf(ad))
    }

    fun ekle(tarif: Tarif): Long {
        val db = writableDatabase
        db.beginTransaction()
        try {
            val id = db.insertOrThrow("tarif", null, tarifDegerleri(tarif))
            malzemeleriYaz(db, id, tarif.malzemeler)
            db.setTransactionSuccessful()
            return id
        } finally {
            db.endTransaction()
        }
    }

    fun guncelle(tarif: Tarif) {
        val db = writableDatabase
        val id = arrayOf(tarif.id.toString())
        db.beginTransaction()
        try {
            db.update("tarif", tarifDegerleri(tarif), "id = ?", id)
            db.delete("malzeme", "tarif_id = ?", id)
            malzemeleriYaz(db, tarif.id, tarif.malzemeler)
            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
        }
    }

    fun sil(id: Long) {
        writableDatabase.delete("tarif", "id = ?", arrayOf(id.toString()))
    }

    fun bul(id: Long): Tarif? = hepsi().find { it.id == id }

    fun hepsi(): List<Tarif> {
        val malzemeler = malzemeleriOku()
        return readableDatabase
            .rawQuery("SELECT id, ad, sure_dk, kisi, yapilis FROM tarif ORDER BY id DESC", null)
            .use { c ->
                buildList {
                    while (c.moveToNext()) add(tarifOku(c, malzemeler[c.getLong(0)].orEmpty()))
                }
            }
    }

    private fun malzemeleriOku(): Map<Long, List<Malzeme>> {
        val sonuc = mutableMapOf<Long, MutableList<Malzeme>>()
        readableDatabase
            .rawQuery("SELECT tarif_id, ad, miktar FROM malzeme ORDER BY id", null)
            .use { c ->
                while (c.moveToNext()) {
                    sonuc.getOrPut(c.getLong(0)) { mutableListOf() }
                        .add(Malzeme(c.getString(1), c.getString(2)))
                }
            }
        return sonuc
    }

    private fun tarifOku(c: Cursor, malzemeler: List<Malzeme>) = Tarif(
        id = c.getLong(0),
        ad = c.getString(1),
        sureDk = c.getInt(2),
        kisi = c.getInt(3),
        yapilis = c.getString(4),
        malzemeler = malzemeler
    )

    private fun tarifDegerleri(tarif: Tarif) = ContentValues().apply {
        put("ad", tarif.ad)
        put("sure_dk", tarif.sureDk)
        put("kisi", tarif.kisi)
        put("yapilis", tarif.yapilis)
    }

    private fun malzemeleriYaz(db: SQLiteDatabase, tarifId: Long, malzemeler: List<Malzeme>) {
        for (m in malzemeler) {
            val degerler = ContentValues().apply {
                put("tarif_id", tarifId)
                put("ad", m.ad)
                put("miktar", m.miktar)
            }
            db.insertOrThrow("malzeme", null, degerler)
        }
    }

    companion object {
        private const val SURUM = 2
    }
}
