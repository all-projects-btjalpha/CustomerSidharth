package com.customersiddharth.MVVM.Repository

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.customersiddharth.MVVM.APIModel.AddEmi.EmiRequest
import com.customersiddharth.MVVM.APIModel.AddEmi.EmiResponse
import com.customersiddharth.MVVM.APIModel.AddRetailer.AddRetailerRequest
import com.customersiddharth.MVVM.APIModel.AddRetailer.AddRetailerResponse
import com.customersiddharth.MVVM.APIModel.AllEmiListApi.AllEmiListReq
import com.customersiddharth.MVVM.APIModel.AllEmiListApi.AllEmiListRes
import com.customersiddharth.MVVM.APIModel.CheckCustomerAadhar.CheckCustomerAadharRes
import com.customersiddharth.MVVM.APIModel.CheckCustomerAadhar.CheckCustomerAdharReq
import com.customersiddharth.MVVM.APIModel.City.CityRequest
import com.customersiddharth.MVVM.APIModel.City.CityResponse
import com.customersiddharth.MVVM.APIModel.CustomerDetails.CustomerDetailsReq
import com.customersiddharth.MVVM.APIModel.CustomerDetails.CustomerDetailsRes
import com.customersiddharth.MVVM.APIModel.CustomerList.CustomerListReq
import com.customersiddharth.MVVM.APIModel.CustomerList.CustomerListRes
import com.customersiddharth.MVVM.APIModel.DashboardApi.DashBoardRequest
import com.customersiddharth.MVVM.APIModel.DashboardApi.DashBoardRes
import com.customersiddharth.MVVM.APIModel.EmiDetails.EmiDetailsReq
import com.customersiddharth.MVVM.APIModel.EmiDetails.EmiDetailsRes
import com.customersiddharth.MVVM.APIModel.GetCustomer.GetCustomerReq
import com.customersiddharth.MVVM.APIModel.GetCustomer.GetCustomerRes
import com.customersiddharth.MVVM.APIModel.GetEmiDetails.GetEmiDetailReq
import com.customersiddharth.MVVM.APIModel.GetEmiDetails.GetEmiDetailRes
import com.customersiddharth.MVVM.APIModel.GetEmiState.EmiStateRequest
import com.customersiddharth.MVVM.APIModel.GetEmiState.EmiStateResponse
import com.customersiddharth.MVVM.APIModel.PayEmiCash.PayEmiCashReq
import com.customersiddharth.MVVM.APIModel.PayEmiCash.PayEmiCashRes
import com.customersiddharth.MVVM.APIModel.PinCode.PinCodeRequest
import com.customersiddharth.MVVM.APIModel.PinCode.PinCodeResponse
import com.customersiddharth.MVVM.APIModel.PrimaryNumberVerify.PrimaryNumVerifyRes
import com.customersiddharth.MVVM.APIModel.PrimaryNumberVerify.primaryNumVerifyReq
import com.customersiddharth.MVVM.APIModel.Product.ProductRequest
import com.customersiddharth.MVVM.APIModel.Product.ProductResponse
import com.customersiddharth.MVVM.APIModel.ProductList.ProductListRequest
import com.customersiddharth.MVVM.APIModel.ProductList.ProductsListResponse
import com.customersiddharth.MVVM.APIModel.SendOtpEmail.SendOtpEmailReq
import com.customersiddharth.MVVM.APIModel.SendOtpEmail.SendOtpEmailRes
import com.customersiddharth.MVVM.APIModel.SendOtpPrimaryNum.SendOtpPrimaryNumReq
import com.customersiddharth.MVVM.APIModel.SendOtpPrimaryNum.SendOtpPrimaryNumResp
import com.customersiddharth.MVVM.APIModel.States.AllStatesResponse
import com.customersiddharth.MVVM.APIModel.TenureLoanLimit.RetailerLimitReq
import com.customersiddharth.MVVM.APIModel.TenureLoanLimit.RetailerLimitRes
import com.customersiddharth.MVVM.APIModel.VerifyMail.VerifyMailReq
import com.customersiddharth.MVVM.APIModel.VerifyMail.VerifyMailRes
import com.customersiddharth.MVVM.APIModel.login.RetailerLoginRequest
import com.customersiddharth.MVVM.APIModel.login.RetailerLoginResponse

import com.customersiddharth.MVVM.RequestBuilder.AuthService
import com.customersiddharth.MVVM.RequestBuilder.RequestBuilder
import dagger.hilt.android.qualifiers.ActivityContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject

class AuthRepo @Inject constructor(@ActivityContext val context: Context) {

    private val request: AuthService = RequestBuilder.retrofit.create(AuthService::class.java)

//    private  val  _addRegisterRetailer  = MutableLiveData<AddRetailerResponse>()
//    val addRetailerLiveData : LiveData<AddRetailerResponse>
//        get() = _addRegisterRetailer


    private val productListLiveData = MutableLiveData<ProductsListResponse>()
    val productList: LiveData<ProductsListResponse>
        get() = productListLiveData

    fun productListFun(page: ProductListRequest) {
        val call = request.productListServices(page)
        call.enqueue(object : Callback<ProductsListResponse?> {
            override fun onResponse(
                call: Call<ProductsListResponse?>,
                response: Response<ProductsListResponse?>
            ) {
                if (response.code() == 200) {
                    productListLiveData.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<ProductsListResponse?>, t: Throwable) {

            }
        })

    }

    val productLiveData = MutableLiveData<ProductResponse>()
    val product: LiveData<ProductResponse>
        get() = productLiveData

    fun productFun(pid: ProductRequest) {
        val call = request.productServices(pid)
        call.enqueue(object : Callback<ProductResponse?> {
            override fun onResponse(
                call: Call<ProductResponse?>,
                response: Response<ProductResponse?>
            ) {
                if (response.code() == 200) {
                    productLiveData.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<ProductResponse?>, t: Throwable) {

            }
        })
    }

    private val retailerLoginApi = MutableLiveData<RetailerLoginResponse>()
    val retailerLoginApiLiveData: LiveData<RetailerLoginResponse> get() = retailerLoginApi
    fun retailerLoginApi(body: RetailerLoginRequest) {
        val result = request.retailerLoginApi(body)
        result.enqueue(object : Callback<RetailerLoginResponse?> {
            override fun onResponse(
                call: Call<RetailerLoginResponse?>,
                response: Response<RetailerLoginResponse?>
            ) {
                retailerLoginApi.postValue(response.body())
            }

            override fun onFailure(call: Call<RetailerLoginResponse?>, t: Throwable) {
//
            }
        })
    }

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

    private val AddEmi = MutableLiveData<EmiResponse>()
    val AddEmiLiveData : LiveData<EmiResponse>
        get() = AddEmi
    fun AddEmiFun(body : EmiRequest){
        val result = request.AddEmi(body)
        result.enqueue(object : Callback<EmiResponse?> {
            override fun onResponse(
                call: Call<EmiResponse?>, response: Response<EmiResponse?>) {
                if(response.code()==200){
                    AddEmi.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<EmiResponse?>, t: Throwable) {
                TODO("Not yet implemented")
            }
        })

    }

    private val getEmiState = MutableLiveData<EmiStateResponse>()
    val getEmiStateLiveData : LiveData<EmiStateResponse>
        get() = getEmiState
    fun getEmiStateFun(body : EmiStateRequest){
        val result = request.getEmiState(body)
        result.enqueue(object : Callback<EmiStateResponse?>{
            override fun onResponse(
                call: Call<EmiStateResponse?>,
                response: Response<EmiStateResponse?>
            ) {
                if(response.code()==200){
                    getEmiState.postValue(response.body())
                }

                }

            override fun onFailure(call: Call<EmiStateResponse?>, t: Throwable) {
                TODO("Not yet implemented")
            }
        })
    }

    private val primaryNumVerify = MutableLiveData<PrimaryNumVerifyRes>()
    val primaryNumVerifyLiveData:LiveData<PrimaryNumVerifyRes>
        get() = primaryNumVerify
    fun primaryNumVerifyFun(body : primaryNumVerifyReq){
        val result = request.primaryNumVerify(body)
        result.enqueue(object:Callback<PrimaryNumVerifyRes?>{
            override fun onResponse(
                call: Call<PrimaryNumVerifyRes?>,
                response: Response<PrimaryNumVerifyRes?>
            ) {
               if (response.code()==200){
                   primaryNumVerify.postValue(response.body())
               }
            }

            override fun onFailure(call: Call<PrimaryNumVerifyRes?>, t: Throwable) {
                TODO("Not yet implemented")
            }

        })
    }

    private val sendOtpPrimaryNum = MutableLiveData<SendOtpPrimaryNumResp>()
    val sendOtpPrimaryNumLiveData:LiveData<SendOtpPrimaryNumResp>
        get() = sendOtpPrimaryNum
    fun sendOtpPrimaryNumFun(body : SendOtpPrimaryNumReq){
        val result = request.sendOtpPrimaryNum(body)
        result.enqueue(object :Callback<SendOtpPrimaryNumResp>{
            override fun onResponse(
                call: Call<SendOtpPrimaryNumResp>,
                response: Response<SendOtpPrimaryNumResp>
            ) {
                if (response.code() == 200){
                    sendOtpPrimaryNum.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<SendOtpPrimaryNumResp>, t: Throwable) {
                TODO("Not yet implemented")
            }

        })
    }

    private val sendOtpEmail = MutableLiveData<SendOtpEmailRes>()
    val sendOtpEmailLiveData:LiveData<SendOtpEmailRes>
        get() = sendOtpEmail
    fun sendOtpEmailFun(body : SendOtpEmailReq){
        val result = request.sendOtpEmail(body)
        result.enqueue(object : Callback<SendOtpEmailRes>{
            override fun onResponse(
                call: Call<SendOtpEmailRes>,
                response: Response<SendOtpEmailRes>
            ) {
                if (response.code() ==200){
                    sendOtpEmail.postValue(response.body())
                }
            }
            override fun onFailure(call: Call<SendOtpEmailRes>, t: Throwable) {
                TODO("Not yet implemented")
            }

        })

    }

    private val verifyMail = MutableLiveData<VerifyMailRes>()
    val verifyMailLiveData:LiveData<VerifyMailRes>
        get() = verifyMail
    fun verifyMailFun(body : VerifyMailReq){
        val result = request.verifyMail(body)
        result.enqueue(object : Callback<VerifyMailRes>{
            override fun onResponse(call: Call<VerifyMailRes>, response: Response<VerifyMailRes>) {
                if (response.code()==200){
                    verifyMail.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<VerifyMailRes>, t: Throwable) {
                TODO("Not yet implemented")
            }

        })
    }

    private val checkCustomerAadhaar = MutableLiveData<CheckCustomerAadharRes>()
    val checkCustomerAadhaarLiveData:LiveData<CheckCustomerAadharRes>
        get() = checkCustomerAadhaar
    fun checkCustomerAadhaarFun(body: CheckCustomerAdharReq){
        val result = request.checkCustomerAadhaar(body)
        result.enqueue(object :Callback<CheckCustomerAadharRes>{
            override fun onResponse(
                call: Call<CheckCustomerAadharRes>,
                response: Response<CheckCustomerAadharRes>
            ) {
                if (response.code() == 200){
                    checkCustomerAadhaar.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<CheckCustomerAadharRes>, t: Throwable) {
                TODO("Not yet implemented")
            }

        })
    }

    private val customerDetails = MutableLiveData<CustomerDetailsRes>()
    val customerDetailsLiveData:LiveData<CustomerDetailsRes>
        get() = customerDetails
    fun customerDetailsFun(body:CustomerDetailsReq){
        val result = request.customerDetails(body)
        result.enqueue(object :Callback<CustomerDetailsRes>{
            override fun onResponse(
                call: Call<CustomerDetailsRes>,
                response: Response<CustomerDetailsRes>
            ) {
                if (response.code() == 200){
                    customerDetails.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<CustomerDetailsRes>, t: Throwable) {
                TODO("Not yet implemented")
            }

        })
    }

    private val emiDetails = MutableLiveData<EmiDetailsRes>()
    val emiDetailsLiveData:LiveData<EmiDetailsRes>
        get() = emiDetails
    fun emiDetailsFun(body: EmiDetailsReq){
        val result = request.emiDetails(body)
        result.enqueue(object :Callback<EmiDetailsRes>{
            override fun onResponse(call: Call<EmiDetailsRes>, response: Response<EmiDetailsRes>) {
                if (response.code() == 200){
                    emiDetails.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<EmiDetailsRes>, t: Throwable) {
                TODO("Not yet implemented")
            }

        })
    }

    private val customerList = MutableLiveData<CustomerListRes>()
    val customerListLiveData:LiveData<CustomerListRes>
        get() = customerList
    fun customerListFun(body: CustomerListReq){
        val result = request.customerList(body)
        result.enqueue(object :Callback<CustomerListRes>{
            override fun onResponse(
                call: Call<CustomerListRes>,
                response: Response<CustomerListRes>
            ) {
                if (response.code() == 200){
                    customerList.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<CustomerListRes>, t: Throwable) {
                TODO("Not yet implemented")
            }

        })
    }

    private val getCustomer = MutableLiveData<GetCustomerRes>()
    val getCustomerLiveData:LiveData<GetCustomerRes>
        get() = getCustomer
fun getCustomerFun(body: GetCustomerReq){
    val result = request.getCustomer(body)
    result.enqueue(object :Callback<GetCustomerRes>{
        override fun onResponse(call: Call<GetCustomerRes>, response: Response<GetCustomerRes>) {
            if (response.code()==200){
                getCustomer.postValue(response.body())
            }
        }

        override fun onFailure(call: Call<GetCustomerRes>, t: Throwable) {
            TODO("Not yet implemented")
        }


    })

}

    private val getEmiDetail = MutableLiveData<GetEmiDetailRes>()
    val getEmiDetailLiveData:LiveData<GetEmiDetailRes>
        get() = getEmiDetail
    fun getEmiDetailFun(body: GetEmiDetailReq){
        val result = request.getEmiDetail(body)
        result.enqueue(object : Callback<GetEmiDetailRes>{
            override fun onResponse(
                call: Call<GetEmiDetailRes>,
                response: Response<GetEmiDetailRes>
            ) {
               if (response.code() ==200){
                   getEmiDetail.postValue(response.body())
               }
            }

            override fun onFailure(call: Call<GetEmiDetailRes>, t: Throwable) {
                Log.e("AuthRepo", "Error fetching EMI details", t)
            }

        })
    }

    private val payEmiCash = MutableLiveData<PayEmiCashRes>()
    val payEmiCashLiveData:LiveData<PayEmiCashRes>
        get() = payEmiCash
    fun payEmiCashFun(body: PayEmiCashReq){
        val result = request.payEmiCash(body)
        result.enqueue(object : Callback<PayEmiCashRes>{
            override fun onResponse(call: Call<PayEmiCashRes>, response: Response<PayEmiCashRes>) {
                if (response.code()==200){
                    payEmiCash.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<PayEmiCashRes>, t: Throwable) {
                //TODO("Not yet implemented")

            }

        })
    }

    private val retailerLimit = MutableLiveData<RetailerLimitRes>()
    val retailerLimitLiveData:LiveData<RetailerLimitRes>
        get() = retailerLimit
    fun retailerLimitFun(body: RetailerLimitReq){
        val result = request.retailerLimit(body)
        result.enqueue(object : Callback<RetailerLimitRes>{
            override fun onResponse(
                call: Call<RetailerLimitRes>,
                response: Response<RetailerLimitRes>
            ) {
                if (response.code()==200){
                    retailerLimit.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<RetailerLimitRes>, t: Throwable) {
                TODO("Not yet implemented")
            }

        })
    }

    private val dashboardApi = MutableLiveData<DashBoardRes>()
    val dashboardApiLiveData:LiveData<DashBoardRes>
        get() = dashboardApi
    fun dashboardApiFun(body:DashBoardRequest){
        val result = request.dashboardApi(body)
        result.enqueue(object : Callback<DashBoardRes>{
            override fun onResponse(call: Call<DashBoardRes>, response: Response<DashBoardRes>) {
                if (response.code()==200){
                    dashboardApi.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<DashBoardRes>, t: Throwable) {
                TODO("Not yet implemented")
            }

        })
    }


    private val allEmiListApi = MutableLiveData<AllEmiListRes>()
    val allEmiListApiLiveData:LiveData<AllEmiListRes>
        get() = allEmiListApi
    fun allEmiListApiFun(body: AllEmiListReq){
        val result = request.allEmiListApi(body)
        result.enqueue(object :Callback<AllEmiListRes>{
            override fun onResponse(call: Call<AllEmiListRes>, response: Response<AllEmiListRes>) {
                if (response.code() == 200){
                    allEmiListApi.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<AllEmiListRes>, t: Throwable) {
                TODO("Not yet implemented")
            }

        })
    }

}






