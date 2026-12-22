package com.tarifdefteri

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.chip.Chip
import com.tarifdefteri.databinding.ActivityTarifFormBinding

class TarifFormActivity : AppCompatActivity() {

    private lateinit var b: ActivityTarifFormBinding
    private lateinit var veritabani: TarifVeritabani
    private val malzemeler = mutableListOf<Malzeme>()

    /** 0 ise yeni tarif ekleniyor, değilse bu numaralı tarif düzenleniyor. */
    private var tarifId = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityTarifFormBinding.inflate(layoutInflater)
        setContentView(b.root)
        veritabani = TarifVeritabani(this)

        tarifId = intent.getLongExtra(TARIF_ID, 0L)
        if (tarifId != 0L) b.ustBar.setTitle(R.string.tarifi_duzenle)

        if (savedInstanceState != null) {
            malzemeleriGeriYukle(savedInstanceState)
        } else if (tarifId != 0L) {
            veritabani.bul(tarifId)?.let { formuDoldur(it) }
        }
        malzemeleriCiz()

        b.ustBar.setNavigationOnClickListener { finish() }
        b.malzemeEkle.setOnClickListener { malzemeEkle() }
        b.malzemeMiktar.setOnEditorActionListener { _, eylem, _ ->
            if (eylem == EditorInfo.IME_ACTION_DONE) {
                malzemeEkle()
                true
            } else {
                false
            }
        }
        b.kaydet.setOnClickListener { kaydet() }
    }

    override fun onDestroy() {
        veritabani.close()
        super.onDestroy()
    }

    // Ekran döndürülünce eklenen malzemeler kaybolmasın.
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putStringArrayList(ADLAR, ArrayList(malzemeler.map { it.ad }))
        outState.putStringArrayList(MIKTARLAR, ArrayList(malzemeler.map { it.miktar }))
    }

    private fun malzemeleriGeriYukle(durum: Bundle) {
        val adlar = durum.getStringArrayList(ADLAR).orEmpty()
        val miktarlar = durum.getStringArrayList(MIKTARLAR).orEmpty()
        malzemeler.addAll(adlar.zip(miktarlar) { ad, miktar -> Malzeme(ad, miktar) })
    }

    private fun formuDoldur(tarif: Tarif) {
        b.tarifAd.setText(tarif.ad)
        b.sure.setText(tarif.sureDk.toString())
        b.kisi.setText(tarif.kisi.toString())
        b.yapilis.setText(tarif.yapilis)
        malzemeler.addAll(tarif.malzemeler)
    }

    private fun malzemeEkle() {
        val ad = b.malzemeAd.text.toString().trim()
        if (ad.isEmpty()) {
            b.malzemeAd.requestFocus()
            return
        }
        malzemeler.add(Malzeme(ad, b.malzemeMiktar.text.toString().trim()))
        b.malzemeAd.setText("")
        b.malzemeMiktar.setText("")
        b.malzemeAd.requestFocus()
        malzemeleriCiz()
    }

    private fun malzemeleriCiz() {
        b.malzemeGrubu.removeAllViews()
        for (malzeme in malzemeler) {
            val chip = Chip(this)
            chip.text = malzeme.yazi()
            chip.isCloseIconVisible = true
            chip.closeIconContentDescription = getString(R.string.malzemeyi_cikar, malzeme.ad)
            chip.setOnCloseIconClickListener {
                malzemeler.remove(malzeme)
                malzemeleriCiz()
            }
            b.malzemeGrubu.addView(chip)
        }
    }

    private fun kaydet() {
        // Kutuda yazılı kalmış ama "Ekle"ye basılmamış malzemeyi de al.
        if (b.malzemeAd.text.toString().isNotBlank()) malzemeEkle()

        val ad = b.tarifAd.text.toString().trim()
        val sure = b.sure.text.toString().toIntOrNull() ?: 0
        val kisi = b.kisi.text.toString().toIntOrNull() ?: 0

        b.tarifAdKutu.error = if (ad.isEmpty()) getString(R.string.hata_ad) else null
        b.sureKutu.error = if (sure <= 0) getString(R.string.hata_sayi) else null
        b.kisiKutu.error = if (kisi <= 0) getString(R.string.hata_sayi) else null
        if (malzemeler.isEmpty()) {
            Toast.makeText(this, R.string.hata_malzeme, Toast.LENGTH_SHORT).show()
        }
        if (ad.isEmpty() || sure <= 0 || kisi <= 0 || malzemeler.isEmpty()) return

        val tarif = Tarif(
            id = tarifId,
            ad = ad,
            sureDk = sure,
            kisi = kisi,
            yapilis = b.yapilis.text.toString().trim(),
            malzemeler = malzemeler.toList()
        )
        if (tarifId == 0L) veritabani.ekle(tarif) else veritabani.guncelle(tarif)
        finish()
    }

    companion object {
        private const val TARIF_ID = "tarif_id"
        private const val ADLAR = "malzeme_adlari"
        private const val MIKTARLAR = "malzeme_miktarlari"

        fun duzenleIntent(context: Context, tarifId: Long): Intent =
            Intent(context, TarifFormActivity::class.java).putExtra(TARIF_ID, tarifId)
    }
}
