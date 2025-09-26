package com.reatailers.MVVM.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.reatailers.MVVM.APIModel.AddRetailer.AddRetailerRequest
import com.reatailers.MVVM.APIModel.AddRetailer.AddRetailerResponse
import com.reatailers.MVVM.APIModel.Locations.City.CityRequest
import com.reatailers.MVVM.APIModel.Locations.City.CityResponse
import com.reatailers.MVVM.APIModel.Locations.PinCode.PinCodeRequest
import com.reatailers.MVVM.APIModel.Locations.PinCode.PinCodeResponse
import com.reatailers.MVVM.APIModel.Locations.States.AllStatesResponse
import com.reatailers.MVVM.Repository.AuthRepo
import javax.inject.Inject

class AuthViewModel @Inject constructor(private val repo: AuthRepo) : ViewModel() {

    //Register
    val registerRetailerLiveData : LiveData<AddRetailerResponse>
        get() = repo.addRetailerLiveData
    fun registerRetailerFun(body : AddRetailerRequest){
        repo.addRetailerFun(body)
    }
    //State
    val getAllStatesLiveData : LiveData<AllStatesResponse>
        get() = repo.getAllStatesLiveData
    fun getAllStatesFun(){
        repo.getAllStatesFun()
    }
    //City
    val getAllCityLiveData : LiveData<CityResponse>
        get() = repo.getAllCityLiveData
    fun getAllCityFun(body : CityRequest){
        repo.getAllCityFun(body)
    }
    //PinCode
    val getPinCodeLiveData : LiveData<PinCodeResponse>
        get() = repo.getPinCodeLiveData
    fun getPinCode(body : PinCodeRequest){
        repo.getPinCode(body)
    }




}