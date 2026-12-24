package com.tarifdefteri

import java.util.Locale

/** Bir tarifin evdeki malzemelere göre durumu. */
data class AramaSonucu(val tarif: Tarif, val eksikler: List<Malzeme>)

/**
 * Evdeki malzemelerle yapılabilecek tarifleri bulur.
 * Android'e bağlı değildir, bu yüzden normal birim testiyle denenebilir.
 */
object MalzemeArama {

    /** Çoğu mutfakta bulunan, istenirse hep var sayılan malzemeler. */
    val TEMEL_MALZEMELER = listOf("tuz", "su", "karabiber", "sıvı yağ")

    private val TURKCE: Locale = Locale.forLanguageTag("tr")

    /**
     * Evdeki malzemelerden en az birini kullanan tarifleri, eksiği en az olan önce
     * gelecek şekilde döndürür. Yalnızca temel malzemesi tutan tarifler listelenmez.
     */
    fun ara(
        tarifler: List<Tarif>,
        evdekiler: List<String>,
        temellerVar: Boolean
    ): List<AramaSonucu> {
        val eldekiler = if (temellerVar) evdekiler + TEMEL_MALZEMELER else evdekiler
        return tarifler
            .filter { tarif -> tarif.malzemeler.any { varMi(it.ad, evdekiler) } }
            .map { tarif ->
                AramaSonucu(tarif, tarif.malzemeler.filterNot { varMi(it.ad, eldekiler) })
            }
            .sortedWith(compareBy({ it.eksikler.size }, { it.tarif.sureDk }))
    }

    fun varMi(malzeme: String, evdekiler: List<String>): Boolean =
        evdekiler.any { eslesir(malzeme, it) }

    /**
     * Türkçede asıl malzeme sonda söylenir: "beyaz peynir" bir peynirdir ama
     * "domates salçası" domates değildir. Bu yüzden kelimeler sondan karşılaştırılır.
     */
    fun eslesir(a: String, b: String): Boolean {
        val x = kelimeler(a)
        val y = kelimeler(b)
        if (x.isEmpty() || y.isEmpty()) return false
        val ortak = minOf(x.size, y.size)
        return x.takeLast(ortak) == y.takeLast(ortak)
    }

    private fun kelimeler(metin: String): List<String> =
        sadelestir(metin).split(" ").filter { it.isNotEmpty() }.map { cogulEkiniAt(it) }

    /** Büyük/küçük harf ve Türkçe karakter farkını kaldırır: "SOĞAN" ve "sogan" aynı olur. */
    private fun sadelestir(metin: String): String = metin
        .lowercase(TURKCE)
        .map { TURKCE_HARFLER[it] ?: it }
        .joinToString("")
        .replace(Regex("[^a-z0-9]+"), " ")
        .trim()

    private fun cogulEkiniAt(kelime: String): String =
        if (kelime.length > 5 && (kelime.endsWith("lar") || kelime.endsWith("ler"))) {
            kelime.dropLast(3)
        } else {
            kelime
        }

    private val TURKCE_HARFLER = mapOf(
        'ç' to 'c', 'ğ' to 'g', 'ı' to 'i', 'ö' to 'o', 'ş' to 's', 'ü' to 'u',
        'â' to 'a', 'î' to 'i', 'û' to 'u'
    )
}
