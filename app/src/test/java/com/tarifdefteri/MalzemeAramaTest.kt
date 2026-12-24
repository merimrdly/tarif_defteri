package com.tarifdefteri

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MalzemeAramaTest {

    private fun tarif(ad: String, vararg malzemeler: String, sure: Int = 20) =
        Tarif(ad = ad, sureDk = sure, kisi = 2, yapilis = "", malzemeler = malzemeler.map { Malzeme(it) })

    @Test
    fun buyukHarfVeTurkceKarakterFarkiOnemsiz() {
        assertTrue(MalzemeArama.eslesir("soğan", "SOĞAN"))
        assertTrue(MalzemeArama.eslesir("soğan", "sogan"))
        assertTrue(MalzemeArama.eslesir("ISPANAK", "ıspanak"))
        assertTrue(MalzemeArama.eslesir("İrmik", "irmik"))
        assertTrue(MalzemeArama.eslesir("ispanak", "Ispanak"))
    }

    @Test
    fun cogulYazilsaDaBulunur() {
        assertTrue(MalzemeArama.eslesir("yumurta", "yumurtalar"))
        assertTrue(MalzemeArama.eslesir("domates", "domatesler"))
    }

    @Test
    fun cesidiYazilanMalzemeBulunur() {
        assertTrue(MalzemeArama.eslesir("beyaz peynir", "peynir"))
        assertTrue(MalzemeArama.eslesir("biber", "yeşil biber"))
    }

    @Test
    fun benzerAmaFarkliMalzemelerKarismaz() {
        assertFalse(MalzemeArama.eslesir("domates salçası", "domates"))
        assertFalse(MalzemeArama.eslesir("un", "uskumru"))
        assertFalse(MalzemeArama.eslesir("limon suyu", "su"))
        assertFalse(MalzemeArama.eslesir("karabiber", "biber"))
    }

    @Test
    fun bosYaziHicbirSeyleEslesmez() {
        assertFalse(MalzemeArama.eslesir("un", "  "))
        assertFalse(MalzemeArama.eslesir("", ""))
    }

    @Test
    fun eksigiAzOlanOnceGelir() {
        val menemen = tarif("Menemen", "yumurta", "domates", "biber")
        val omlet = tarif("Omlet", "yumurta", "tuz")
        val krep = tarif("Krep", "yumurta", "süt", "un")

        val sonuc = MalzemeArama.ara(listOf(krep, menemen, omlet), listOf("yumurta", "domates"), true)

        assertEquals(listOf("Omlet", "Menemen", "Krep"), sonuc.map { it.tarif.ad })
        assertEquals(emptyList<Malzeme>(), sonuc[0].eksikler)
        assertEquals(listOf("biber"), sonuc[1].eksikler.map { it.ad })
    }

    @Test
    fun temelMalzemelerKapaliysaEksikSayilir() {
        val omlet = tarif("Omlet", "yumurta", "tuz")
        val sonuc = MalzemeArama.ara(listOf(omlet), listOf("yumurta"), false)
        assertEquals(listOf("tuz"), sonuc.single().eksikler.map { it.ad })
    }

    @Test
    fun yalnizTemelMalzemesiTutanTarifListelenmez() {
        val pilav = tarif("Pilav", "pirinç", "tuz", "su")
        assertTrue(MalzemeArama.ara(listOf(pilav), listOf("yumurta"), true).isEmpty())
        assertTrue(MalzemeArama.ara(listOf(pilav), emptyList(), true).isEmpty())
    }

    @Test
    fun ornekTariflerAranabilir() {
        val sonuc = MalzemeArama.ara(ORNEK_TARIFLER, listOf("yumurta", "domates", "biber"), true)
        assertEquals("Menemen", sonuc.first().tarif.ad)
        assertTrue(sonuc.first().eksikler.isEmpty())
    }
}
