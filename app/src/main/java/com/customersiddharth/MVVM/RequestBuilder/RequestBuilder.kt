package com.customersiddharth.MVVM.RequestBuilder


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
   @POST("product_list.php")
    fun productListServices(@Body body: ProductListRequest): Call<ProductsListResponse>

    @POST("get_product.php")
    fun productServices(@Body body: ProductRequest): Call<ProductResponse>

    @POST("retailer_login.php")
    fun retailerLoginApi(@Body body: RetailerLoginRequest): Call<RetailerLoginResponse>

    @POST("add_retailer.php")
    fun registerRetailerServices(@Body body: AddRetailerRequest): Call<AddRetailerResponse>

    @GET("all_states.php")
    fun getAllStates() : Call<AllStatesResponse>

    @POST("fetch_city.php")
    fun getAllCity(@Body body : CityRequest) : Call<CityResponse>

    @POST("fetch_pincode.php")
    fun getAllPinCode(@Body body : PinCodeRequest) :  Call<PinCodeResponse>

    @POST("finance_emi.php")
    fun AddEmi(@Body body : EmiRequest) : Call<EmiResponse>

    @POST("get_emi_state.php")
    fun getEmiState(@Body body : EmiStateRequest) : Call<EmiStateResponse>

    @POST("verify_primary_number.php")
    fun primaryNumVerify(@Body body : primaryNumVerifyReq) : Call<PrimaryNumVerifyRes>

    @POST("check_primary_mobile.php")
    fun sendOtpPrimaryNum(@Body body : SendOtpPrimaryNumReq) : Call<SendOtpPrimaryNumResp>

    @POST("check_email.php")
    fun sendOtpEmail(@Body body : SendOtpEmailReq) : Call<SendOtpEmailRes>

    @POST("verify_email.php")
    fun verifyMail(@Body body : VerifyMailReq) : Call<VerifyMailRes>

    @POST("check_aadhaar.php")
    fun checkCustomerAadhaar(@Body body : CheckCustomerAdharReq): Call<CheckCustomerAadharRes>

    @POST("customer_details.php")
    fun customerDetails(@Body body: CustomerDetailsReq):Call<CustomerDetailsRes>

    @POST("emi_details.php")
    fun emiDetails(@Body body: EmiDetailsReq):Call<EmiDetailsRes>

    @POST("customer_list.php")
    fun customerList(@Body body: CustomerListReq):Call<CustomerListRes>

    @POST("get_customer.php")
    fun getCustomer(@Body body: GetCustomerReq):Call<GetCustomerRes>

    @POST("get_emi_details.php")
    fun getEmiDetail(@Body body: GetEmiDetailReq):Call<GetEmiDetailRes>

    @POST("pay_emi_cash.php")
    fun payEmiCash(@Body body: PayEmiCashReq):Call<PayEmiCashRes>

    @POST("retailer_limit_tenure.php")
    fun retailerLimit(@Body body: RetailerLimitReq):Call<RetailerLimitRes>

    @POST("retailer_dashboard.php")
    fun dashboardApi(@Body body: DashBoardRequest):Call<DashBoardRes>

    @POST("emi_list.php")
    fun allEmiListApi(@Body body: AllEmiListReq):Call<AllEmiListRes>
}