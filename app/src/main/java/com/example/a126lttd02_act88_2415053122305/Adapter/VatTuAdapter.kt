package com.example.a126lttd02_act88_2415053122305.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.a126lttd02_act88_2415053122305.databinding.ActivityMainBinding
import com.example.a126lttd02_act88_2415053122305.databinding.ItemVatTuBinding
import com.example.a126lttd02_act88_2415053122305.models.VatTu

class VatTuAdapter (
    private val dsVatTu : List<VatTu>,
    private val onItemClick : (String )->Unit
) : RecyclerView.Adapter<VatTuAdapter.VatTuVH>(){
    inner class VatTuVH(val binding: ItemVatTuBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType:Int):VatTuVH{
        val binding = ItemVatTuBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return VatTuVH(binding)
    }

    override fun onBindViewHolder(holder: VatTuVH, position: Int) {
        val vt = dsVatTu[position]
        holder.binding.txtDongChinh.text =
            "@{vt.maVatTu_2305} - ${vt.tenVietTat_2305} - Ton dau: ${vt.tonDau_2305}"
        holder.binding.txtDongPhu.text =
            "Viet tat: ${vt.tenVietTat_2305} - Nhom: ${vt.nhomPhanLoai}"
        holder.itemView.setOnClickListener {
            onItemClick(vt.maVatTu_2305)
        }
    }

    override fun getItemCount(): Int = dsVatTu.size
}