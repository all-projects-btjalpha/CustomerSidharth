package com.reatailers.MVVM.Repository

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.reatailers.MVVM.APIModel.AddRetailer.AddRetailerRequest
import com.reatailers.MVVM.APIModel.AddRetailer.AddRetailerResponse
import com.reatailers.MVVM.APIModel.Locations.City.CityRequest
import com.reatailers.MVVM.APIModel.Locations.City.CityResponse
import com.reatailers.MVVM.APIModel.Locations.PinCode.PinCodeRequest
import com.reatailers.MVVM.APIModel.Locations.PinCode.PinCodeResponse
import com.reatailers.MVVM.APIModel.Locations.States.AllStatesResponse
import com.reatailers.MVVM.RequestBuilder.AuthService
import com.reatailers.MVVM.RequestBuilder.RequestBuilder
import dagger.hilt.android.qualifiers.ActivityContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject

class AuthRepo @Inject constructor(@ActivityContext val context: Context) {

    private val request: AuthService = RequestBuilder.retrofit.create(AuthService::class.java)

    private  val  _addRegisterRetailer  = MutableLiveData<AddRetailerResponse>()
    val addRetailerLiveData : LiveData<AddRetailerResponse>
        get() = _addRegisterRetailer
    fun addRetailerFun(body : AddRetailerRequest){
        val result = request.registerRetailerServices(body)
        result.enqueue(object : Callback<AddRetailerResponse?> {
            override fun onResponse(
                call: Call<AddRetailerResponse?>,
                response: Response<AddRetailerResponse?>
            ) {
                if(response.code()==200){
                    _addRegisterRetailer.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<AddRetailerResponse?>, t: Throwable) {

            }
        })
    }

    private val _getAllStates = MutableLiveData<AllStatesResponse>()
    val getAllStatesLiveData : LiveData<AllStatesResponse>
        get() = _getAllStates
    fun getAllStatesFun(){
        val result = request.getAllStates()
        result.enqueue(object : Callback<AllStatesResponse?> {
            override fun onResponse(
                call: Call<AllStatesResponse?>,
                response: Response<AllStatesResponse?>
            ) {
                if(response.code()==200){
                    _getAllStates.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<AllStatesResponse?>, t: Throwable) {

            }
        })
    }

    private val _getAllCity = MutableLiveData<CityResponse>()
    val getAllCityLiveData : LiveData<CityResponse>
        get() = _getAllCity

    fun getAllCityFun(body : CityRequest) {
        val result = request.getAllCity(body)
        result.enqueue(object : Callback<CityResponse?> {
            override fun onResponse(call: Call<CityResponse?>, response: Response<CityResponse?>) {
                if(response.code()==200){
                    _getAllCity.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<CityResponse?>, t: Throwable) {

            }
        })
    }

    private val _getPinCode = MutableLiveData<PinCodeResponse>()
    val getPinCodeLiveData : LiveData<PinCodeResponse>
        get() = _getPinCode
    fun getPinCode(body : PinCodeRequest){
       val result =  request.getAllPinCode(body)
        result.enqueue(object : Callback<PinCodeResponse?> {
            override fun onResponse(
                call: Call<PinCodeResponse?>,
                response: Response<PinCodeResponse?>
            ) {
                if(response.code()==200){
                    _getPinCode.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<PinCodeResponse?>, t: Throwable) {

            }
        })
    }



}