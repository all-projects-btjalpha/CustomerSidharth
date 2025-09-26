package com.nonbrokerage.MVVM.Repository

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.nonbrokerage.MVVM.APIModel.AddProperty.AddPropertyRequest
import com.nonbrokerage.MVVM.APIModel.AddProperty.AddPropertyResponse
import com.nonbrokerage.MVVM.APIModel.Auth.Login.LoginRequest
import com.nonbrokerage.MVVM.APIModel.Auth.Login.LoginResponse

import com.nonbrokerage.MVVM.APIModel.Auth.Register.RegisterWithPhoneRequest
import com.nonbrokerage.MVVM.APIModel.Auth.Register.RegisterWithPhoneResponse
import com.nonbrokerage.MVVM.APIModel.GetProperty.Single.GetSinglePropertyRequest
import com.nonbrokerage.MVVM.APIModel.GetProperty.Single.GetSinglePropertyResponse
import com.nonbrokerage.MVVM.APIModel.NearEstate.NearEstateRequest
import com.nonbrokerage.MVVM.APIModel.Auth.OTP.VerifyOTPRequest
import com.nonbrokerage.MVVM.APIModel.Auth.OTP.VerifyOTPResponse
import com.nonbrokerage.MVVM.APIModel.Auth.ResendOTP.ResendOTPRequest
import com.nonbrokerage.MVVM.APIModel.Auth.ResendOTP.ResendOTPResponse
import com.nonbrokerage.MVVM.APIModel.FCM.FCMRequest
import com.nonbrokerage.MVVM.APIModel.FCM.FCMResponse
import com.nonbrokerage.MVVM.APIModel.NearEstate.NearEstateResponse
import com.nonbrokerage.MVVM.APIModel.Notification.NotificationList.NotificationResponse
import com.nonbrokerage.MVVM.APIModel.Notification.NotificationList.NotificationsRequest
import com.nonbrokerage.MVVM.APIModel.Notification.NotificationScreen.NotificationCheckRequest
import com.nonbrokerage.MVVM.APIModel.Notification.NotificationScreen.NotificationCheckResponse
import com.nonbrokerage.MVVM.APIModel.Profile.GetProfileRequest
import com.nonbrokerage.MVVM.APIModel.Profile.GetProfileResponse
import com.nonbrokerage.MVVM.APIModel.Profile.UpdateProfile.UpdateProfileRequest
import com.nonbrokerage.MVVM.APIModel.Profile.UpdateProfile.UpdateProfileResponse

import com.nonbrokerage.MVVM.RequestBuilder.AuthService
import com.nonbrokerage.MVVM.RequestBuilder.RequestBuilder
import dagger.hilt.android.qualifiers.ActivityContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject

class AuthRepo @Inject constructor(@ActivityContext val context: Context) {

    private val request: AuthService = RequestBuilder.retrofit.create(AuthService::class.java)


    private val registerWithPhoneResponse = MutableLiveData<RegisterWithPhoneResponse>()
    val registerWithPhoneLiveData: LiveData<RegisterWithPhoneResponse>
        get() = registerWithPhoneResponse

    fun registerWithPhoneFun(body: RegisterWithPhoneRequest) {
        val result = request.registerUserAPIService(body)
        result.enqueue(object : Callback<RegisterWithPhoneResponse?> {
            override fun onResponse(
                call: Call<RegisterWithPhoneResponse?>,
                response: Response<RegisterWithPhoneResponse?>
            ) {

                if (response.code() == 200) {
                    registerWithPhoneResponse.postValue(response.body())
                } else {
                    Toast.makeText(context, response.message(), Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<RegisterWithPhoneResponse?>, t: Throwable) {
                Toast.makeText(context, t.message, Toast.LENGTH_SHORT).show()
            }
        })

    }


    private val _addPropertyResponse = MutableLiveData<AddPropertyResponse>()
    val addPropertyLiveData: LiveData<AddPropertyResponse>
        get() = _addPropertyResponse


    fun addPropertyFun(body: AddPropertyRequest) {
        val result = request.addPropertyAPIService(body)
        result.enqueue(object : Callback<AddPropertyResponse?> {
            override fun onResponse(
                call: Call<AddPropertyResponse?>,
                response: Response<AddPropertyResponse?>
            ) {

                if (response.code() == 200) {
                    _addPropertyResponse.postValue(response.body())
                } else {
                    Toast.makeText(context, response.message(), Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<AddPropertyResponse?>, t: Throwable) {
                Toast.makeText(context, t.message, Toast.LENGTH_SHORT).show()

            }
        })
    }


    private val _singlePropertyResponse = MutableLiveData<GetSinglePropertyResponse>()
    val singlePropertyLiveData: LiveData<GetSinglePropertyResponse>
        get() = _singlePropertyResponse

    fun getSinglePropertyFun(body: GetSinglePropertyRequest) {
        val result = request.getSinglePropertyAPIService(body)
        result.enqueue(object : Callback<GetSinglePropertyResponse?> {
            override fun onResponse(
                call: Call<GetSinglePropertyResponse?>,
                response: Response<GetSinglePropertyResponse?>
            ) {
                if (response.code() == 200) {
                    _singlePropertyResponse.postValue(response.body())
                } else {
                    Toast.makeText(context, response.message(), Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<GetSinglePropertyResponse?>, t: Throwable) {
                Toast.makeText(context, t.message, Toast.LENGTH_SHORT).show()

            }
        })
    }

    private val _nearEstateResponse = MutableLiveData<NearEstateResponse>()
    val nearEstateLiveData: LiveData<NearEstateResponse>
        get() = _nearEstateResponse

    fun getNearEstateFun(body: NearEstateRequest) {
        val result = request.getNearEstate(body)
        result.enqueue(object : Callback<NearEstateResponse?> {
            override fun onResponse(
                call: Call<NearEstateResponse?>,
                response: Response<NearEstateResponse?>
            ) {

                if (response.code() == 200) {
                    _nearEstateResponse.postValue(response.body())
                } else {
                    Toast.makeText(context, response.message(), Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<NearEstateResponse?>, t: Throwable) {

                Toast.makeText(context, t.message, Toast.LENGTH_SHORT).show()
            }
        })
    }

    private val _getProfileResponse = MutableLiveData<GetProfileResponse>()
    val getProfileLiveData: LiveData<GetProfileResponse>
        get() = _getProfileResponse

    fun getProfile(body: GetProfileRequest) {
        val result = request.getProfile(body)

        result.enqueue(object : Callback<GetProfileResponse?> {
            override fun onResponse(
                call: Call<GetProfileResponse?>,
                response: Response<GetProfileResponse?>
            ) {
                if (response.code() == 200) {
                    _getProfileResponse.postValue(response.body())
                } else {
                    Toast.makeText(context, response.message(), Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<GetProfileResponse?>, t: Throwable) {

                Toast.makeText(context, t.message, Toast.LENGTH_SHORT).show()

            }
        })
    }


    private val _updateUserResponse = MutableLiveData<UpdateProfileResponse>()
    val updateProfileLiveData: LiveData<UpdateProfileResponse>
        get() = _updateUserResponse

    fun updateProfileFun(body: UpdateProfileRequest) {
        val result = request.updateProfileService(body)
        result.enqueue(object : Callback<UpdateProfileResponse?> {
            override fun onResponse(
                call: Call<UpdateProfileResponse?>,
                response: Response<UpdateProfileResponse?>
            ) {
                if (response.code() == 200) {
                    _updateUserResponse.postValue(response.body())
                } else {
                    Toast.makeText(context, response.message(), Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<UpdateProfileResponse?>, t: Throwable) {

                Toast.makeText(context, t.message, Toast.LENGTH_SHORT).show()
            }
        })
    }

    private val _verifyOTPResponse = MutableLiveData<VerifyOTPResponse>()
    val verifyOTPLiveData: LiveData<VerifyOTPResponse>
        get() = _verifyOTPResponse

    fun verifyOTP(body: VerifyOTPRequest) {
        val result = request.verifyOTP(body)
        result.enqueue(object : Callback<VerifyOTPResponse?> {
            override fun onResponse(
                call: Call<VerifyOTPResponse?>,
                response: Response<VerifyOTPResponse?>
            ) {
                if (response.code() == 200) {
                    _verifyOTPResponse.postValue(response.body())
                } else {
                    Toast.makeText(context, response.message(), Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<VerifyOTPResponse?>, t: Throwable) {

                Toast.makeText(context, t.message, Toast.LENGTH_SHORT).show()
            }
        })
    }


    private val _loginResponse = MutableLiveData<LoginResponse>()
    val loginLiveData: LiveData<LoginResponse>
        get() = _loginResponse

    fun loginFun(body: LoginRequest) {
        val result = request.loginUserAPIService(body)
        result.enqueue(object : Callback<LoginResponse?> {
            override fun onResponse(
                call: Call<LoginResponse?>,
                response: Response<LoginResponse?>
            ) {
                if (response.code() == 200) {
                    _loginResponse.postValue(response.body())
                } else {
                    Toast.makeText(context, response.message(), Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<LoginResponse?>, t: Throwable) {
                Toast.makeText(context, t.message, Toast.LENGTH_SHORT).show()
            }
        })
    }

    private val _resendOTPResponse = MutableLiveData<ResendOTPResponse>()
    val resendOTPLiveData: LiveData<ResendOTPResponse>
        get() = _resendOTPResponse

    fun resendOTP(body: ResendOTPRequest) {
        val result = request.resendOTP(body)
        result.enqueue(object : Callback<ResendOTPResponse?> {
            override fun onResponse(
                call: Call<ResendOTPResponse?>,
                response: Response<ResendOTPResponse?>
            ) {
                if (response.code() == 200) {
                    _resendOTPResponse.postValue(response.body())
                } else {
                    Toast.makeText(context, response.message(), Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<ResendOTPResponse?>, t: Throwable) {
                Toast.makeText(context, t.message, Toast.LENGTH_SHORT).show()
            }
        })
    }

    private val _firebaseFCM = MutableLiveData<FCMResponse>()
    val firebaseFCMLiveData: LiveData<FCMResponse>
        get() = _firebaseFCM

    fun firebaseFMCFun(body: FCMRequest) {
        val result = request.firebaseFMCService(body)
        result.enqueue(object : Callback<FCMResponse?> {
            override fun onResponse(call: Call<FCMResponse?>, response: Response<FCMResponse?>) {
                if (response.code() == 200) {
                    _firebaseFCM.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<FCMResponse?>, t: Throwable) {
                Toast.makeText(context, t.message, Toast.LENGTH_SHORT).show()
            }
        })
    }

    private val _notification = MutableLiveData<NotificationResponse>()
    val notificationLiveData : LiveData<NotificationResponse>
        get() = _notification
    fun notificationFun(body : NotificationsRequest){
        val request = request.notificationsServices(body)
        request.enqueue(object : Callback<NotificationResponse?> {
            override fun onResponse(
                call: Call<NotificationResponse?>,
                response: Response<NotificationResponse?>
            ) {
                if(response.code()==200){
                    _notification.postValue(response.body())
                }else{

                }

            }
            override fun onFailure(call: Call<NotificationResponse?>, t: Throwable) {

                Toast.makeText(context, t.message, Toast.LENGTH_SHORT).show()
            }
        })
    }

    private val _notificationCheck = MutableLiveData<NotificationCheckResponse>()
    val notificationCheck : LiveData<NotificationCheckResponse>
        get() = _notificationCheck

    fun notificationCheck(body : NotificationCheckRequest){
        val result = request.notificationCheckService(body)
        result.enqueue(object : Callback<NotificationCheckResponse?> {
            override fun onResponse(
                call: Call<NotificationCheckResponse?>,
                response: Response<NotificationCheckResponse?>
            ) {
                if(response.code() == 200){
                    _notificationCheck.postValue(response.body())
                }else{

                }
            }

            override fun onFailure(call: Call<NotificationCheckResponse?>, t: Throwable) {

            }
        })
    }

}