package com.tarifdefteri

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.tarifdefteri.databinding.ItemTarifBinding

class TarifAdapter(private val tiklaninca: (Tarif) -> Unit) : RecyclerView.Adapter<TarifAdapter.Tutucu>() {

    private var tarifler: List<Tarif> = emptyList()

    class Tutucu(val b: ItemTarifBinding) : RecyclerView.ViewHolder(b.root)

    fun goster(yeni: List<Tarif>) {
        tarifler = yeni
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Tutucu =
        Tutucu(ItemTarifBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount(): Int = tarifler.size

    override fun onBindViewHolder(holder: Tutucu, position: Int) {
        val tarif = tarifler[position]
        holder.b.ad.text = tarif.ad
        holder.b.bilgi.text = holder.b.root.context.getString(
            R.string.tarif_bilgi, tarif.sureDk, tarif.kisi
        )
        holder.b.malzemeler.text = tarif.malzemeler.joinToString(", ") { it.ad }
        holder.b.root.setOnClickListener { tiklaninca(tarif) }
    }
}
