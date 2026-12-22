package com.tarifdefteri

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import com.tarifdefteri.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var b: ActivityMainBinding
    private lateinit var veritabani: TarifVeritabani
    private val adapter = TarifAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)
        veritabani = TarifVeritabani(this)

        b.liste.layoutManager = LinearLayoutManager(this)
        b.liste.adapter = adapter
        b.yeniTarif.setOnClickListener {
            startActivity(Intent(this, TarifFormActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        listele()
    }

    override fun onDestroy() {
        veritabani.close()
        super.onDestroy()
    }

    private fun listele() {
        val tarifler = veritabani.hepsi()
        adapter.goster(tarifler)
        b.bos.isVisible = tarifler.isEmpty()
        b.liste.isVisible = tarifler.isNotEmpty()
    }
}
