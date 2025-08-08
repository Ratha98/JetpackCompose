package com.example.learnjetpackcompose.acleda.home.data

import androidx.annotation.DrawableRes
import com.google.gson.annotations.SerializedName

data class ThemeMode (
    @SerializedName("name"       ) var name       : String? = null,
    @SerializedName("bgTheme" ) var bgTheme : String? = null,
    @SerializedName("title"      ) var title      : Title?  = Title(),
    @SerializedName("child"      ) var childList      : ArrayList<Child> = arrayListOf(),
    @DrawableRes var bgThemeId: Int? = null
)

data class Title (
    @SerializedName("titleEn"  ) var titleEn  : String? = null,
    @SerializedName("titleKh"  ) var titleKh  : String? = null,
    @SerializedName("titleCh"  ) var titleCh  : String? = null,
    @SerializedName("titleLao" ) var titleLao : String? = null
)

data class Child (
    @SerializedName("name"       ) var name       : String? = null,
    @SerializedName("bgChildTheme" ) var bgChildTheme : String? = null,
    @SerializedName("bgChildThemeSelected") var bgChildThemeSelected : String? = null,
    @SerializedName("dotColor") val dotColor: String? = null,
    @DrawableRes var bgChildThemeId: Int? = null,
    @DrawableRes var bgChildThemeSelectedId: Int? = null
)