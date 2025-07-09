package com.sfasm.ui.salesorder

import R2
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.RecyclerView
import com.sfasm.R
import com.sfasm.data.remote.response.Customer
import com.sfasm.data.remote.response.Item
import com.sfasm.data.remote.response.Product
import com.sfasm.data.remote.response.SalesQuote
import java.text.NumberFormat
import java.util.Locale

class ItemAdapter() :
        RecyclerView.Adapter<ItemAdapter.SingleViewHolder>() {

    private var selected = -1
    var row_index=0
    private var datas = ArrayList<Item>()
    fun setData(data: List<Item>?) {
        if (data == null) return
        datas.addAll(data)
    }

    var onClick: OnItemClickListener? = null

    fun setOnItemClickLitener(mOnItemClickListener: OnItemClickListener) {
        this.onClick = mOnItemClickListener
    }

    fun updateDataByPosition(pos: Int, qty: Int) {
        notifyItemChanged(pos)
    }
    fun clearDataByPosition(pos: Int) {
        datas.removeAt(pos)
        notifyItemRemoved(pos)
    }

    fun setSelection(position: Int) {
        selected = position
        notifyDataSetChanged()
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SingleViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product_sales, parent, false)
        return SingleViewHolder(view)
    }

    override fun getItemCount(): Int {
        return datas.size
    }

    override fun onBindViewHolder(holder: SingleViewHolder, position: Int) {
        val item = datas[position]
        holder.namaProduk.text = item.itemName
        holder.metric.text = item.metricName
        holder.price.text =rupiah( item.unitPrice?.toDouble())
    }
    fun isNumber(s: String?): Boolean {
        return if (s.isNullOrEmpty()) false else s.all { Character.isDigit(it) }
    }


    interface OnItemClickListener {
        fun onItemClick(view: View, position: Int, dataTerpilih: Product)
    }


    inner class SingleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var price: TextView = itemView.findViewById(R.id.tvPrice)
        var namaProduk: TextView = itemView.findViewById(R.id.tvNamaProduk)
        var metric: TextView = itemView.findViewById(R.id.tvMetric)
        var ivNext: ImageView = itemView.findViewById(R.id.ivNext)
    }
    fun rupiah(number: Double?): String{
        val localeID =  Locale("in", "ID")
        val numberFormat = NumberFormat.getCurrencyInstance(localeID)
        return numberFormat.format(number).toString()
    }
}