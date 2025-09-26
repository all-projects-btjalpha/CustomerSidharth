package com.reatailers.MVVM.RequestBuilder

import com.reatailers.MVVM.APIModel.AddRetailer.AddRetailerRequest
import com.reatailers.MVVM.APIModel.AddRetailer.AddRetailerResponse
import com.reatailers.MVVM.APIModel.Locations.City.CityRequest
import com.reatailers.MVVM.APIModel.Locations.City.CityResponse
import com.reatailers.MVVM.APIModel.Locations.PinCode.PinCodeRequest
import com.reatailers.MVVM.APIModel.Locations.PinCode.PinCodeResponse
import com.reatailers.MVVM.APIModel.Locations.States.AllStatesResponse
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

object RequestBuilder {
    private val intercepter = HttpLoggingInterceptor().apply {
        this.level = HttpLoggingInterceptor.Level.BODY
    }
    private val client = OkHttpClient.Builder().apply { this.addInterceptor(intercepter) }.build()

    private const val BASE_URL = "https://precisionenterprises.online/api/"

    val retrofit: Retrofit =
        Retrofit.Builder().baseUrl(BASE_URL).client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
}


interface AuthService {
    @POST("add_retailer")
    fun registerRetailerServices(@Body body: AddRetailerRequest): Call<AddRetailerResponse>

    @GET("all_states.php")
    fun getAllStates() : Call<AllStatesResponse>

    @POST("fetch_city.php")
    fun getAllCity(@Body body : CityRequest) : Call<CityResponse>

    @POST("fetch_pincode.php")
    fun getAllPinCode(@Body body : PinCodeRequest) :  Call<PinCodeResponse>





}