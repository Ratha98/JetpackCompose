package com.example.learnjetpackcompose.acleda.account.presentation

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.LayerDrawable
import android.os.Bundle
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.example.learnjetpackcompose.R
import com.example.learnjetpackcompose.acleda.account.balance.presentation.TradingFragment
import com.example.learnjetpackcompose.acleda.account.data.TabCode
import com.example.learnjetpackcompose.acleda.account.data.TabModel
import com.example.learnjetpackcompose.acleda.accountFragment.balance.presentation.BalanceFragment
import com.example.learnjetpackcompose.acleda.accountFragment.card.presentation.CardFragment
import com.example.learnjetpackcompose.acleda.accountFragment.link.presentation.LinkFragment
import com.example.learnjetpackcompose.databinding.AccountMainActivityBinding
import com.google.android.material.tabs.TabLayout
import java.util.ArrayList

class AccountActivity : AppCompatActivity() {

    private lateinit var binding : AccountMainActivityBinding
    private lateinit var tabList : ArrayList<TabModel>
    private val balanceFragment = BalanceFragment()
    private val tradingFragment = TradingFragment()
    private val cardFragment = CardFragment()
    private val linkFragment = LinkFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.account_main_activity)
        setBackgroundDrawable()

        initTabList()
        setTabLayout()
        initAction()
    }

    private fun setBackgroundDrawable() {
        binding.mainLayout.apply {
            WindowCompat.setDecorFitsSystemWindows(window, false)
            window.addFlags(WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN)
            val backgroundDrawable = ContextCompat.getDrawable(this@AccountActivity, R.drawable.bg_theme_linear)
            val dimColor = ContextCompat.getColor(this@AccountActivity, R.color.black_50)
            val layerDrawable = LayerDrawable(arrayOf(backgroundDrawable, ColorDrawable(dimColor)))
            window.setBackgroundDrawable(layerDrawable)
            window.statusBarColor = Color.TRANSPARENT
        }
    }

    private fun initTabList() {
        tabList = ArrayList(
            listOf(
                TabModel(TabCode.BALANCE, "Balance"),
                TabModel(TabCode.TRADING, "Trading"),
                TabModel(TabCode.CARD, "Card"),
                TabModel(TabCode.LINK, "Link")
            )
        )
    }

    private fun getCurrentFragment (code : TabCode) : Fragment{
        return when (code) {
            TabCode.BALANCE -> balanceFragment
            TabCode.TRADING -> tradingFragment
            TabCode.CARD -> cardFragment
            TabCode.LINK -> linkFragment
        }
    }

    private fun setTabLayout(){
        tabList.forEachIndexed { index, item ->
            binding.tabView.addTab(binding.tabView.newTab().setText(item.title))
            if(index == 0){
                val fragment = getCurrentFragment(item.code)
                supportFragmentManager.beginTransaction().replace(R.id.fragment_container, fragment).commit()
            }

        }
    }

    private fun initAction(){
        binding.tabView.setOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                if(tab != null){
                    val fragment = getCurrentFragment(tabList[tab.position].code)
                    supportFragmentManager.beginTransaction().replace(R.id.fragment_container, fragment).commit()
                    binding.tabView.getTabAt(tab.position)?.select()
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {

            }

            override fun onTabReselected(tab: TabLayout.Tab?) {

            }

        })
    }
}