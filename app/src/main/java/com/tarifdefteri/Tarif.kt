package com.tarifdefteri

data class Malzeme(val ad: String, val miktar: String = "") {
    /** Ekranda gösterilen hali: "2 adet yumurta" */
    fun yazi(): String = if (miktar.isBlank()) ad else "$miktar $ad"
}

data class Tarif(
    val id: Long = 0,
    val ad: String,
    val sureDk: Int,
    val kisi: Int,
    val yapilis: String,
    val malzemeler: List<Malzeme>
)
