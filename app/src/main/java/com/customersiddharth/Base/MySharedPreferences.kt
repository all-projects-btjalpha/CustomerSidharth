package com.customersiddharth.Base

import android.content.Context
import android.content.SharedPreferences

class  MySharedPreferences  (context: Context){
    private var sharedPreferences: SharedPreferences = context.getSharedPreferences("mySharedPreferences", Context.MODE_PRIVATE)
    private val editor = sharedPreferences.edit()


    fun setToken(token: String) {
        editor.putString("token", token)
        editor.apply()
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
    fun retailerid(retailerId:String){
        editor.putString("retailerId",retailerId)
        editor.apply()
    }
    fun getRetailerId():String?{
        return sharedPreferences.getString("retailerId",null)
    }
    fun setLoginStatus(isLoggedIn: Boolean) {
        editor.putBoolean("isLoggedIn",isLoggedIn)
        editor.apply()
    }
    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean("isLoggedIn",false)
    }

    fun validLoan(validLoan:String){
        editor.putString("validLoan",validLoan)
        editor.apply()
    }
    fun getvalidLoan():String?{
        return sharedPreferences.getString("validLoan",null)
    }
}