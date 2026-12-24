package com.tarifdefteri

import android.os.Bundle
import android.view.inputmethod.EditorInfo
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.chip.Chip
import com.tarifdefteri.databinding.ActivityEvdeNeVarBinding

class EvdeNeVarActivity : AppCompatActivity() {

    private lateinit var b: ActivityEvdeNeVarBinding
    private lateinit var veritabani: TarifVeritabani
    private val adapter = SonucAdapter { tarif ->
        startActivity(TarifDetayActivity.intent(this, tarif.id))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityEvdeNeVarBinding.inflate(layoutInflater)
        setContentView(b.root)
        veritabani = TarifVeritabani(this)

        b.sonuclar.layoutManager = LinearLayoutManager(this)
        b.sonuclar.adapter = adapter

        b.ustBar.setNavigationOnClickListener { finish() }
        b.ekle.setOnClickListener { malzemeEkle() }
        b.malzeme.setOnEditorActionListener { _, eylem, _ ->
            if (eylem == EditorInfo.IME_ACTION_DONE) {
                malzemeEkle()
                true
            } else {
                false
            }
        }
        b.temellerVar.setOnCheckedChangeListener { _, _ -> yenile() }
    }

    override fun onResume() {
        super.onResume()
        yenile()
    }

    override fun onDestroy() {
        veritabani.close()
        super.onDestroy()
    }

    /** "yumurta, süt, un" gibi virgülle yazılanlar ayrı ayrı eklenir. */
    private fun malzemeEkle() {
        b.malzeme.text.toString()
            .split(",")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .forEach { veritabani.evdekiEkle(it) }
        b.malzeme.setText("")
        yenile()
    }

    private fun yenile() {
        val evdekiler = veritabani.evdekiler()
        malzemeleriCiz(evdekiler)

        val sonuclar = MalzemeArama.ara(veritabani.hepsi(), evdekiler, b.temellerVar.isChecked)
        adapter.goster(sonuclar)
        b.sonuclar.isVisible = sonuclar.isNotEmpty()
        b.sonucYok.isVisible = sonuclar.isEmpty()
        b.sonucYok.setText(
            if (evdekiler.isEmpty()) R.string.malzeme_yaz else R.string.uygun_tarif_yok
        )
    }

    private fun malzemeleriCiz(evdekiler: List<String>) {
        b.evdekilerGrubu.removeAllViews()
        for (ad in evdekiler) {
            val chip = Chip(this)
            chip.text = ad
            chip.isCloseIconVisible = true
            chip.closeIconContentDescription = getString(R.string.malzemeyi_cikar, ad)
            chip.setOnCloseIconClickListener {
                veritabani.evdekiSil(ad)
                yenile()
            }
            b.evdekilerGrubu.addView(chip)
        }
    }
}
