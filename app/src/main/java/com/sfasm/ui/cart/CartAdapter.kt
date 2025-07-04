package com.sfasm.ui.cart

import R2
import android.annotation.SuppressLint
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
import com.sfasm.data.remote.response.Cart
import com.sfasm.data.remote.response.Product


class CartAdapter() :
        RecyclerView.Adapter<CartAdapter.SingleViewHolder>() {

    private var selected = -1
    var row_index=0
    private var datas = ArrayList<Cart>()
    fun setData(data: List<Cart>?) {
        if (data == null) return
        datas.addAll(data)
    }
    @SuppressLint("NotifyDataSetChanged")
    fun clearData(){
        datas.clear()
        notifyDataSetChanged()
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
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return SingleViewHolder(view)
    }

    override fun getItemCount(): Int {
        return datas.size
    }

    override fun onBindViewHolder(holder: SingleViewHolder, position: Int) {
        val product = datas[position]
        val cont = holder.itemView.context
        holder.namaProduk.text = product.itemName.toString()
        holder.qtyProduk.text = product.qty.toString()
        holder.priceProduk.text = product.price.toString()
        holder.satuanProduk.text = product.metricName.toString()
        holder.itemView.setOnClickListener {

        }
        if(position==datas.size-1){
            holder.divider.visibility = View.GONE
        }
    }
    fun isNumber(s: String?): Boolean {
        return if (s.isNullOrEmpty()) false else s.all { Character.isDigit(it) }
    }


    interface OnItemClickListener {
        fun onItemClick(view: View, position: Int, dataTerpilih: Product)
    }


    inner class SingleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var namaProduk: TextView = itemView.findViewById(R.id.tvProductName)
        var satuanProduk: TextView = itemView.findViewById(R.id.tvMatric)
        var qtyProduk: TextView = itemView.findViewById(R.id.tvProductQty)
        var priceProduk: TextView = itemView.findViewById(R.id.tvProductPrice)
        var divider: View = itemView.findViewById(R.id.dividername)
    }

}