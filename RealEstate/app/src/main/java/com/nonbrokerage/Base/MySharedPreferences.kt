package com.nonbrokerage.Base

import android.content.Context
import android.content.SharedPreferences

class  MySharedPreferences  (context: Context){
    private var sharedPreferences: SharedPreferences = context.getSharedPreferences("mySharedPreferences", Context.MODE_PRIVATE)
    private val editor = sharedPreferences.edit()


    fun setToken(token: String) {
        editor.putString("token", token)
        editor.apply()
    }

    fun getToken(): String? {
        return sharedPreferences.getString("token", "e84598dd71eb99b8538f174f02e6196c")
    }

    fun setUser(name : String? , number : String? , userImage : String? ){
        editor.putString("name", name)
        editor.putString("number", number)
        editor.putString("userImage",userImage)
        editor.apply()
    }


    fun getUserName(): String?{
        return sharedPreferences.getString("name", null)
    }
    fun getUserNumber() : String? {
        return sharedPreferences.getString("number", null)
    }

    fun getUserImage() : String? {
        return sharedPreferences.getString("userImage", null)
    }

    fun clearSharedPreferences() {
        editor.clear()
        editor.apply()
    }

}