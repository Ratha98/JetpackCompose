package com.example.learnjetpackcompose.acleda.home.data

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import com.example.learnjetpackcompose.R

object HomeDataSource {
    @Composable
    fun getHomeMenus() : List<TextWithIconModel> {
        val homeMenus = listOf(
            TextWithIconModel(
                txtTitle = "Card",
                icon = painterResource(R.drawable.ic_card)
            ),
            TextWithIconModel(
                txtTitle = "QR",
                icon = painterResource(R.drawable.ic_pka_scan_qr)
            ),
            TextWithIconModel(
                txtTitle = "Transfer",
                icon = painterResource(R.drawable.ic_transfers_new)
            ),
            TextWithIconModel(
                txtTitle = "Deposit",
                icon = painterResource(R.drawable.ic_deposits)
            ),
            TextWithIconModel(
                txtTitle = "Loan",
                icon = painterResource(R.drawable.ic_loan_kh_new)
            ),
            TextWithIconModel(
                txtTitle = "Quick Cash",
                icon = painterResource(R.drawable.ic_quick_cash_new)
            )
        )
        return homeMenus
    }
    @Composable
    fun getHomeOtherMenus() : List<TextWithIconModel> {
        val homeOtherMenu = listOf(
            TextWithIconModel(
                txtTitle = "Card",
                icon = painterResource(R.drawable.ic_card)
            ),
            TextWithIconModel(
                txtTitle = "QR",
                icon = painterResource(R.drawable.ic_pka_scan_qr)
            ),
            TextWithIconModel(
                txtTitle = "Transfer",
                icon = painterResource(R.drawable.ic_transfers_new)
            ),
            TextWithIconModel(
                txtTitle = "Deposit",
                icon = painterResource(R.drawable.ic_deposits)
            ),
            TextWithIconModel(
                txtTitle = "Loan",
                icon = painterResource(R.drawable.ic_loan_kh_new)
            ),
            TextWithIconModel(
                txtTitle = "Quick Cash",
                icon = painterResource(R.drawable.ic_quick_cash_new)
            ),
        )
        return homeOtherMenu
    }
    @Composable
    fun getHomeMenuServices() : List<TextWithIconModel> {
        val homeServicesList = listOf(
            TextWithIconModel(
                txtTitle = "Card",
                icon = painterResource(R.drawable.ic_card)
            ),
            TextWithIconModel(
                txtTitle = "QR",
                icon = painterResource(R.drawable.ic_pka_scan_qr)
            ),
            TextWithIconModel(
                txtTitle = "Transfer",
                icon = painterResource(R.drawable.ic_transfers_new)
            ),
            TextWithIconModel(
                txtTitle = "Deposit",
                icon = painterResource(R.drawable.ic_deposits)
            ),
            TextWithIconModel(
                txtTitle = "Loan",
                icon = painterResource(R.drawable.ic_loan_kh_new)
            ),
            TextWithIconModel(
                txtTitle = "Quick Cash",
                icon = painterResource(R.drawable.ic_quick_cash_new)
            ),
            TextWithIconModel(
                txtTitle = "Transfer",
                icon = painterResource(R.drawable.ic_transfers_new)
            ),
            TextWithIconModel(
                txtTitle = "Deposit",
                icon = painterResource(R.drawable.ic_deposits)
            ),
            TextWithIconModel(
                txtTitle = "Loan",
                icon = painterResource(R.drawable.ic_loan_kh_new)
            ),
            TextWithIconModel(
                txtTitle = "Quick Cash",
                icon = painterResource(R.drawable.ic_quick_cash_new)
            ),
        )
        return homeServicesList
    }
    @Composable
    fun getAppearance() : List<TextWithIconModel>{
        val appearanceList = listOf(
            TextWithIconModel(txtTitle = "Dynamic", painterResource(R.drawable.bg_theme_dynamic)),
            TextWithIconModel(txtTitle = "Glass", painterResource(R.drawable.bg_theme_glass)),
            TextWithIconModel(txtTitle = "Modern", painterResource(R.drawable.bg_theme_modern)),
            TextWithIconModel(txtTitle = "Dynamic", painterResource(R.drawable.bg_theme_dynamic)),
            TextWithIconModel(txtTitle = "Glass", painterResource(R.drawable.bg_theme_glass)),
            TextWithIconModel(txtTitle = "Modern", painterResource(R.drawable.bg_theme_modern)),
            TextWithIconModel(txtTitle = "Dynamic", painterResource(R.drawable.bg_theme_dynamic)),
            TextWithIconModel(txtTitle = "Glass", painterResource(R.drawable.bg_theme_glass)),
            TextWithIconModel(txtTitle = "Modern", painterResource(R.drawable.bg_theme_modern)),
        )
        return appearanceList
    }
}