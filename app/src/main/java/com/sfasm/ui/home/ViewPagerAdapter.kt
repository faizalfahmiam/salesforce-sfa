package com.sfasm.ui.home

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.sfasm.ui.customer.CustomerFragment
import com.sfasm.ui.product.ProductFragment
import com.sfasm.ui.salesorder.SalesOrderFragment
import com.sfasm.ui.visit.VisitFragment

class ViewPagerAdapter(fragmentActivity: FragmentActivity) :
    FragmentStateAdapter(fragmentActivity) {

    override fun getItemCount(): Int = 5

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> HomeFragment()
            1 -> CustomerFragment()
            2 -> VisitFragment()
            3 -> SalesOrderFragment()
            4 -> ProductFragment()
            else -> HomeFragment()
        }
    }
}