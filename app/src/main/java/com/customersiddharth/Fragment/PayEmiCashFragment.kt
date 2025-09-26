package com.customersiddharth.Fragment

import android.Manifest
import android.app.DatePickerDialog
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.MVVM.APIModel.PayEmiCash.PayEmiCashReq
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentPayEmiCashBinding
import dagger.hilt.android.AndroidEntryPoint
import java.util.Calendar
import javax.inject.Inject

@AndroidEntryPoint
class PayEmiCashFragment : BaseFragment<FragmentPayEmiCashBinding>(){
    @Inject
    lateinit var viewModel: AuthViewModel
    val args: PayEmiCashFragmentArgs by navArgs()
    private var selectedImageBase64: String? = null
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentPayEmiCashBinding = FragmentPayEmiCashBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.toolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }

        imagePick()
        payEmiCashApi()
        payPrice()

        binding.etDob.setOnClickListener {
            showDatePicker()
        }
    }
    private fun payPrice(){
        binding.etPrice.setText(args.TotalLoanPrice)
    }

    private fun payEmiCashApi(){
        binding.tvSubmit.setOnClickListener {
            binding.tvSubmit.isEnabled = false
            val price = binding.etPrice.text.toString()
            val date = binding.etDob.text.toString()
            if (validate()){
              viewModel.payEmiCashFun(PayEmiCashReq(args.EmiId,args.payDate,selectedImageBase64.toString(),args.payPrice,date,price))
                viewModel.payEmiCashLiveData.observe(viewLifecycleOwner){
                    try {
                        if (it.status == "success"){
                            showErrorSnackBar(it.msg,false)
                            findNavController().navigate(PayEmiCashFragmentDirections.actionPayEmiCashFragmentToGetEmiDetailsFragment(args.EmiId))
                        }
                    }catch (e:Exception){

                    }
                }
            }
        }
    }
    private fun validate():Boolean{
        val price = binding.etPrice.text.toString()
        val date = binding.etDob.text.toString()

        if (selectedImageBase64 == null) {
            showErrorSnackBar("Please upload pay Image", false)
            return false
        }
        if (price.isEmpty()) {
            showErrorSnackBar("Please enter price", false)
            return false
        }
        if (price>=args.payPrice){
            showErrorSnackBar("Please enter valid price", false)
            return false
        }
        if (date.isEmpty()) {
            showErrorSnackBar("Please enter date", false)
            return false
        }

        return true
    }

    private fun showDatePicker() {
        val payDate = args.payDate // PayDate ko input se le rahe hain
        val calendar = Calendar.getInstance()

        // Create calendar instances for minDate and maxDate
        val minCalendar = Calendar.getInstance()
        val maxCalendar = Calendar.getInstance()

        // If payDate is not empty or null, parse it and set the minDate to the same day or the next day
        if (!payDate.isNullOrEmpty()) {
            val parts = payDate.split("-") // Expecting payDate in format "dd-MM-yyyy"
            if (parts.size == 3) {
                val day = parts[0].toInt()
                val month = parts[1].toInt() - 1 // Months are 0-indexed in Calendar
                val year = parts[2].toInt()
                minCalendar.set(year, month, day) // Set the payDate itself as the min date
            }
        }

        // Set maxDate to the current month’s last day, or the next month’s last day
        maxCalendar.add(Calendar.MONTH, 1)
        maxCalendar.set(Calendar.DAY_OF_MONTH, maxCalendar.getActualMaximum(Calendar.DAY_OF_MONTH))

        // Create the date picker dialog
        val datePickerDialog = DatePickerDialog(
            requireContext(),
            { _, selectedYear, selectedMonth, selectedDay ->
                val formattedDate = String.format("%02d-%02d-%04d", selectedDay, selectedMonth + 1, selectedYear)
                binding.etDob.setText(formattedDate)
            },
            calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)
        )

        // Set minDate and maxDate
        datePickerDialog.datePicker.minDate = minCalendar.timeInMillis // Allow selecting the payDate
        datePickerDialog.datePicker.maxDate = maxCalendar.timeInMillis

        // Show the dialog
        datePickerDialog.show()
    }





    private fun imagePick(){
        binding.ivImage.setOnClickListener{
            if (checkAndRequestPermissions()) {
                openCamera()
            }
        }
    }
    // Function to open camera
    private val captureImageLauncher =
        registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap: Bitmap? ->
            if (bitmap != null) {
                 binding.ivImage.setImageBitmap(bitmap)
                 selectedImageBase64 = getStringImage(bitmap)
            } else {
                Toast.makeText(requireContext(), "Image capture canceled", Toast.LENGTH_SHORT).show()
            }
        }

    private fun openCamera() {
        captureImageLauncher.launch(null)
    }

    // Check and request camera permissions
    private fun checkAndRequestPermissions(): Boolean {
        val cameraPermission = ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
        return if (cameraPermission != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                requireActivity(),
                arrayOf(Manifest.permission.CAMERA),
                CAMERA_PERMISSION_REQUEST_CODE
            )
            false
        } else {
            true
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == CAMERA_PERMISSION_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera()
            } else {
                Toast.makeText(requireContext(), "Camera permission required", Toast.LENGTH_SHORT).show()
            }
        }
    }

    companion object {
        private const val CAMERA_PERMISSION_REQUEST_CODE = 1001
    }

}
