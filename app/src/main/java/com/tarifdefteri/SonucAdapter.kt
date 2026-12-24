package com.tarifdefteri

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.tarifdefteri.databinding.ItemSonucBinding

class SonucAdapter(private val tiklaninca: (Tarif) -> Unit) :
    RecyclerView.Adapter<SonucAdapter.Tutucu>() {

    private var sonuclar: List<AramaSonucu> = emptyList()

    class Tutucu(val b: ItemSonucBinding) : RecyclerView.ViewHolder(b.root)

    fun goster(yeni: List<AramaSonucu>) {
        sonuclar = yeni
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Tutucu =
        Tutucu(ItemSonucBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount(): Int = sonuclar.size

    override fun onBindViewHolder(holder: Tutucu, position: Int) {
        val sonuc = sonuclar[position]
        val context = holder.b.root.context
        val hepsiVar = sonuc.eksikler.isEmpty()

        holder.b.ad.text = sonuc.tarif.ad
        holder.b.durum.text = if (hepsiVar) {
            context.getString(R.string.hepsi_var)
        } else {
            context.getString(R.string.eksik, sonuc.eksikler.joinToString(", ") { it.ad })
        }
        holder.b.durum.setTextColor(
            ContextCompat.getColor(context, if (hepsiVar) R.color.maydanoz else R.color.domates)
        )
        holder.b.root.setOnClickListener { tiklaninca(sonuc.tarif) }
    }
}
