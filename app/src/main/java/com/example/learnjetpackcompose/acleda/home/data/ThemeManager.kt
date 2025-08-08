package com.example.learnjetpackcompose.acleda.home.data

import android.annotation.SuppressLint
import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.IOException

class ThemeManager {
    @SuppressLint("DiscouragedApi")
    private fun Context.getImageId(icon: String?): Int {
        return resources.getIdentifier(icon, "drawable" , packageName)
    }

    fun getThemesListFromJson(context: Context) : List<ThemeMode>? {
        val fileName = "json/theme.json"
        val jsonString: String
        try {
            jsonString = context.assets.open(fileName).bufferedReader().use {
                it.readText()
            }
        } catch (ioException: IOException){
            ioException.printStackTrace()
            return null
        }

        val gson = Gson()
        val listType = object : TypeToken<ArrayList<ThemeMode>>(){}.type
        val themeList: List<ThemeMode> = gson.fromJson(jsonString, listType)
        for (i in themeList.indices){
            themeList[i].bgThemeId = context.getImageId(themeList[i].bgTheme)
            themeList[i].childList.forEach {
                it.bgChildThemeId = context.getImageId(it.bgChildTheme)
                it.bgChildThemeSelectedId = context.getImageId(it.bgChildThemeSelected)
            }
        }
        return themeList
    }

}