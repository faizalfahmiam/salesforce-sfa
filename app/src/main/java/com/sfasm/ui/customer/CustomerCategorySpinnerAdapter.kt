package com.sfasm.ui.customer
import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.sfasm.R
import com.sfasm.data.remote.response.CustomerCategory

// Custom adapter for the spinner
class CustomerCategorySpinnerAdapter(private val context: Context, private val items: MutableList<CustomerCategory>?) : BaseAdapter() {

    override fun getCount(): Int = items!!.size

    override fun getItem(position: Int): Any = items!![position]

    override fun getItemId(position: Int): Long = position.toLong()

    // Create and return the view for each item in the spinner
    @SuppressLint("MissingInflatedId")
    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val inflater = LayoutInflater.from(context)
        val view = inflater.inflate(R.layout.customer_category_spinner, parent, false)

        val item = getItem(position) as CustomerCategory

        val text = view.findViewById<TextView>(R.id.tvName)
        text.text = item.name

        return view
    }
}