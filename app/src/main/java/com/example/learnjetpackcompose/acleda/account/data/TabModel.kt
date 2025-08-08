package com.example.learnjetpackcompose.acleda.account.data

data class TabModel (
    val code : TabCode,
    val title : String
)

enum class TabCode {
    BALANCE,
    TRADING,
    CARD,
    LINK
}