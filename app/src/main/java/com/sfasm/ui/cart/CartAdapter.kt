package com.sfasm.ui.cart

import android.annotation.SuppressLint
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.sfasm.R
import com.sfasm.data.remote.response.Cart
import com.sfasm.data.remote.response.Product
import java.text.NumberFormat
import java.util.Locale

interface CartListener<Cart> {
    fun onItemClick(position: Int, item: Cart)
    fun deleteCart(position: Int, item: Cart)
    fun plusCart(position: Int, item: Cart)
    fun minusCart(position: Int, item: Cart)

}
class CartAdapter(private val listener:CartListener<Cart>) :
        RecyclerView.Adapter<CartAdapter.SingleViewHolder>() {

    private var selected = -1
    var row_index=0
    private var datas = ArrayList<Cart>()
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
        val cart = datas[position]
        val cont = holder.itemView.context
        holder.namaProduk.text = cart.itemName.toString()
        holder.qtyProduk.text = cart.qty.toString()
        holder.priceProduk.text = rupiah(cart.price?.toDouble())
        holder.satuanProduk.text = cart.metricName.toString()
        if(position==datas.size-1){
            holder.divider.visibility = View.GONE
        }
        holder.cbSelect.setChecked(cart.isSelected)
        holder.cbSelect.setOnClickListener {
            setChecked(position,!cart.isSelected)
            listener.deleteCart(position,cart)
        }
        holder.plus.setOnClickListener {
            plusQty(position)
            listener.plusCart(position,cart)
        }
        holder.minus.setOnClickListener {
            minQty(position)
            listener.minusCart(position,cart)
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
        var cbSelect: CheckBox = itemView.findViewById(R.id.cbSelect)
        var plus: TextView = itemView.findViewById(R.id.tvPlus)
        var minus: TextView = itemView.findViewById(R.id.tvMinus)
    }
    @SuppressLint("NotifyDataSetChanged")
    fun setChecked(position: Int,status:Boolean){
        datas[position].isSelected = status
    }
    @SuppressLint("NotifyDataSetChanged")
    fun setCheckedAll(){
        for (i in datas.indices){
            datas[i].isSelected = true
        }
        notifyDataSetChanged()
    }
    @SuppressLint("NotifyDataSetChanged")
    fun setUnCheckedAll(){
        for (i in datas.indices){
            datas[i].isSelected = false
        }
        notifyDataSetChanged()
    }
    fun getData():MutableList<Cart>{
        return datas
    }
    fun getDataCheked():MutableList<Cart>{
        val temp = ArrayList<Cart>()
        for (i in datas.indices){
            if(datas[i].isSelected){
                temp.add(datas[i])
            }
        }
        return temp
    }
    fun rupiah(number: Double?): String{
        val localeID =  Locale("in", "ID")
        val numberFormat = NumberFormat.getCurrencyInstance(localeID)
        return numberFormat.format(number).toString()
    }
    @SuppressLint("NotifyDataSetChanged")
    fun minQty(position: Int){
        if(datas[position].qty!! > 0){
            datas[position].qty = datas[position].qty?.minus(1)
            notifyDataSetChanged()
        }
    }
    fun plusQty(position: Int){
        datas[position].qty = datas[position].qty?.plus(1)
        notifyDataSetChanged()
    }

    fun setData(data: List<Cart>?) {
        if (data == null) return
        datas.addAll(data)
    }
    @SuppressLint("NotifyDataSetChanged")
    fun setDataNew(data: List<Cart>) {
        datas.clear()
        datas.addAll(data)
        notifyDataSetChanged()
    }
    @SuppressLint("NotifyDataSetChanged")
    fun deleteData(cart: Cart){
        Log.e("jmldata","${datas.size}")
        for(i in datas.indices){
            if(datas[i].systemid==cart.systemid){
                Log.e("cartACT","$i")
                datas.removeAt(i)
                notifyItemRemoved(i)
                notifyItemRangeChanged(i, datas.size)
            }
        }
    }
    @SuppressLint("NotifyDataSetChanged")
    fun deleteDataSelected(){
        datas.removeAll { it.isSelected }
        notifyDataSetChanged()
    }
    @SuppressLint("NotifyDataSetChanged")
    fun clearData(){
        datas.clear()
        notifyDataSetChanged()
    }
}