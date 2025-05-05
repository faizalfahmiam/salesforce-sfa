package com.sfasm.ui.home

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.sfasm.ui.customer.CustomerFragment
import com.sfasm.ui.product.ProductFragment
import com.sfasm.ui.salesorder.SalesOrderFragment
import com.sfasm.ui.scanqr.VisitFragment

class ViewPagerAdapter(fragmentActivity: FragmentActivity) :
    FragmentStateAdapter(fragmentActivity) {

    override fun getItemCount(): Int = 5

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> HomeFragment()
            1 -> CustomerFragment()
            2 -> SalesOrderFragment()
            3 -> ProductFragment()
            4 -> VisitFragment()
            else -> HomeFragment()
        }
    }
}