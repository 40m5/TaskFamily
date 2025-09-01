package com.example.taskfamily.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.taskfamily.ui.JourFragment

class JourPagerAdapter(
    fa: FragmentActivity,
    private val jours: List<String> // Liste passée depuis JourActivity
) : FragmentStateAdapter(fa) {

    override fun getItemCount(): Int = jours.size

    override fun createFragment(position: Int): Fragment {
        return JourFragment.newInstance(jours[position])
    }
}
