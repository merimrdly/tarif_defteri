package com.tarifdefteri

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.tarifdefteri.databinding.ActivityTarifDetayBinding

class TarifDetayActivity : AppCompatActivity() {

    private lateinit var b: ActivityTarifDetayBinding
    private lateinit var veritabani: TarifVeritabani
    private var tarifId = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityTarifDetayBinding.inflate(layoutInflater)
        setContentView(b.root)
        veritabani = TarifVeritabani(this)
        tarifId = intent.getLongExtra(TARIF_ID, 0L)

        b.ustBar.setNavigationOnClickListener { finish() }
        b.duzenle.setOnClickListener {
            startActivity(TarifFormActivity.duzenleIntent(this, tarifId))
        }
        b.sil.setOnClickListener { silmeyiSor() }
    }

    // Düzenlemeden dönünce güncel hali görünsün diye burada okunuyor.
    override fun onResume() {
        super.onResume()
        val tarif = veritabani.bul(tarifId)
        if (tarif == null) finish() else goster(tarif)
    }

    override fun onDestroy() {
        veritabani.close()
        super.onDestroy()
    }

    private fun goster(tarif: Tarif) {
        b.ad.text = tarif.ad
        b.bilgi.text = getString(R.string.tarif_bilgi, tarif.sureDk, tarif.kisi)
        b.malzemeler.text = tarif.malzemeler.joinToString("\n") { "•  ${it.yazi()}" }
        b.yapilis.text = tarif.yapilis.ifBlank { getString(R.string.yapilis_yok) }
    }

    private fun silmeyiSor() {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.sil_baslik)
            .setMessage(getString(R.string.sil_mesaj, b.ad.text))
            .setNegativeButton(R.string.vazgec, null)
            .setPositiveButton(R.string.sil) { _, _ ->
                veritabani.sil(tarifId)
                finish()
            }
            .show()
    }

    companion object {
        private const val TARIF_ID = "tarif_id"

        fun intent(context: Context, tarifId: Long): Intent =
            Intent(context, TarifDetayActivity::class.java).putExtra(TARIF_ID, tarifId)
    }
}
