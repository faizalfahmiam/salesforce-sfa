package com.sfasm.ui.customer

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
import com.sfasm.data.remote.response.Customer
import com.sfasm.data.remote.response.Product

interface CustomerClickListener<Customer> {
    fun onItemClick(position: Int, item: Customer)
    fun onItemLongClick(position: Int, item: Customer)
}
class CustomerAdapter(  private val listener: CustomerClickListener<Customer>,status:Int) :
        RecyclerView.Adapter<CustomerAdapter.SingleViewHolder>() {

    private var selected = -1
    var row_index=0
    val statusFrom = status
    private var datas = ArrayList<Customer>()
    fun setData(data: List<Customer>?) {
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
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_customer, parent, false)
        return SingleViewHolder(view)
    }

    override fun getItemCount(): Int {
        return datas.size
    }

    override fun onBindViewHolder(holder: SingleViewHolder, position: Int) {
        val product = datas[position]
        val cont = holder.itemView.context
        holder.namaProduk.text = product.name.toString()
        if(statusFrom==1){
            holder.stok.text = product.phone.toString()
        }else{
            holder.stok.text = product.statusApprovalMemo.toString()
        }
        holder.ivNext.setOnClickListener {
//            val intent = Intent(cont, DetailProductActivity::class.java)
//            intent.putExtra("brandid", product.systemid)
//            cont.startActivity(intent)
        }
        holder.itemView.setOnClickListener {
            listener.onItemClick(position, product)
//            val intent = Intent(cont, DetailCustomerActivity::class.java)
//            Log.e("brandid","${product.systemid}")
//            intent.putExtra("brandid", product.systemid)
//            cont.startActivity(intent)
        }
    }
    fun isNumber(s: String?): Boolean {
        return if (s.isNullOrEmpty()) false else s.all { Character.isDigit(it) }
    }

    @SuppressLint("NotifyDataSetChanged")
    fun clearData(){
        datas.clear()
        notifyDataSetChanged()
    }
    interface OnItemClickListener {
        fun onItemClick(view: View, position: Int, dataTerpilih: Product)
    }


    inner class SingleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var stok: TextView = itemView.findViewById(R.id.tvStock)
        var namaProduk: TextView = itemView.findViewById(R.id.tvNamaProduk)
        var ivNext: ImageView = itemView.findViewById(R.id.ivNext)
    }

}