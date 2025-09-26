package com.nonbrokerage.Fragment.Auth

import android.annotation.SuppressLint
import android.app.Activity.RESULT_OK
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.media.ExifInterface
import android.media.ExifInterface.ORIENTATION_NORMAL
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.util.Size
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.exifinterface.media.ExifInterface.ORIENTATION_ROTATE_270
import androidx.exifinterface.media.ExifInterface.ORIENTATION_ROTATE_90
import androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.nonbrokerage.Base.BaseFragment
import com.nonbrokerage.MVVM.APIModel.Auth.Register.RegisterWithPhoneRequest
import com.nonbrokerage.MVVM.ViewModel.AuthViewModel
import com.nonbrokerage.R
import com.nonbrokerage.databinding.FragmentRegisterFormBinding
import dagger.hilt.android.AndroidEntryPoint
import java.io.InputStream
import javax.inject.Inject

@AndroidEntryPoint
class RegisterWithEmailFragment : BaseFragment<FragmentRegisterFormBinding>() {

    private val PICK_IMAGE_FROM_CAMERA = 1
    private val PICK_IMAGE_FROM_GALLARY = 2
    private var userProfileImg :String? = null

    @Inject
    lateinit var authViewModel: AuthViewModel

    private var countryCodeWithPlus = "+91"

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentRegisterFormBinding = FragmentRegisterFormBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Login Button
        binding.tvLogin.setOnClickListener {
            val action =
                RegisterWithEmailFragmentDirections.actionRegisterFormFragmentToLogInFormFragment()
            findNavController().navigate(action)
        }


        //toolbar
        binding.toolbarCreateAccount.apply {
            toolbarTitle.text = "Create Account"
            toolbarBack.setOnClickListener {
                findNavController().navigateUp()
            }
        }


        // Image picker
        binding.rlRegisterImage.setOnClickListener {
            val options = arrayOf("Take Photo", "Choose from Gallery", "Cancel")
            val builder = AlertDialog.Builder(requireContext())
            builder.setTitle("Select Option")
            builder.setItems(options) { _, which ->
                when (which) {
                    0 -> checkAndRequestCameraPermission()
                    1 -> openGallery()
                }
            }
            builder.show()
        }


        // user Register
        binding.tvRegisterBtnRE.setOnClickListener {
            hideKeyboard()
            val name = binding.etUserNameRE.text.toString()
            val number = binding.etPHoneNumber.text.toString()

            // Perform validation checks
            if (name.isEmpty()) {
                showErrorSnackBar("Please enter your name", false)
                return@setOnClickListener
            }

            if (number.isEmpty()) {
                showErrorSnackBar("Please enter your number", false)
                return@setOnClickListener
            }

            if (number.length != 10) {
                showErrorSnackBar("Please enter a valid number", false)
                return@setOnClickListener
            }

            // If all validations pass, proceed with registration
            val img = userProfileImg.toString()
            authViewModel.registerWithPhoneViewModel(
                RegisterWithPhoneRequest(
                    name,
                    countryCodeWithPlus,
                    number,
                    img
                )
            )
            // Observe registration result
            authViewModel.registerWithPhoneRequestLiveData.observe(viewLifecycleOwner) { response ->
                if (response.status == "success") {
                    val action =
                        RegisterWithEmailFragmentDirections.actionRegisterFormFragmentToOTPFragment(response.uid)
                    findNavController().navigate(action)
                } else {
                    showErrorSnackBar(response.msg, false)
                }
            }
        }


    }


    private val permissionCameraLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) {
        if (it) {
            openCamera()
        }
    }

    private fun checkAndRequestCameraPermission() {
        val isCamera = ContextCompat.checkSelfPermission(
            requireContext(),
            android.Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED

        if (!isCamera) {
            permissionCameraLauncher.launch(android.Manifest.permission.CAMERA)

        } else {
            openCamera()
        }


    }

    private fun openCamera() {
        val i = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        startActivityForResult(i, PICK_IMAGE_FROM_CAMERA)
    }

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        startActivityForResult(intent, PICK_IMAGE_FROM_GALLARY)
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == RESULT_OK) {
            if (requestCode == PICK_IMAGE_FROM_GALLARY) {
                val uri: Uri = data?.data!!
                userProfileImg = getStringImage(getCapturedImage(uri))
                Glide.with(requireContext()).load(uri).placeholder(R.drawable.user_avatar).into(binding.profileImage)

                val isLarge = isImageSizeGreaterThan2000KB(uri)
                if (isLarge) {
                    Log.d("lawerty","Image size is greater than 2000 KB.")
                } else {
                    Log.d("lawerty","Image size is within limits.")
                }


            }
            if (requestCode == PICK_IMAGE_FROM_CAMERA) {
                val photo: Bitmap = data?.extras?.get("data") as Bitmap
                Glide.with(requireContext()).load(photo).into(binding.profileImage)
                userProfileImg = getStringImage(photo)
                val isLarge = isBitmapSizeGreaterThan2000KB(photo)
                if (isLarge) {
                    Log.d("lawerty","Image size is greater than 2000 KB.")
                } else {
                    Log.d("lawerty","Image size is within limits.")
                }
            }


        }

    }

    private fun isImageSizeGreaterThan2000KB(uri: Uri): Boolean {
        var input: InputStream? = null
        var fileSizeInBytes: Long = 0

        try {
            input = requireContext().contentResolver.openInputStream(uri)

            // First, decode bounds to get dimensions
            val options = BitmapFactory.Options().apply {
                inJustDecodeBounds = true
            }
            BitmapFactory.decodeStream(input, null, options)

            // Reset the InputStream
            input?.close()
            input = requireContext().contentResolver.openInputStream(uri)

            // Calculate the file size in bytes
            fileSizeInBytes = input?.available()?.toLong() ?: 0

            // Handle EXIF orientation (if needed)
            val exif = ExifInterface(input!!)
            val orientation = exif.getAttribute(ExifInterface.TAG_ORIENTATION)?.toInt() ?: ExifInterface.ORIENTATION_NORMAL

            if (orientation == ExifInterface.ORIENTATION_ROTATE_90 || orientation == ExifInterface.ORIENTATION_ROTATE_270) {
                val outWidth = options.outWidth
                val outHeight = options.outHeight
                options.outWidth = outHeight
                options.outHeight = outWidth
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            input?.close()
        }

        // Convert bytes to kilobytes
        val fileSizeInKB = fileSizeInBytes / 1024 // Size in KB

        // Return true if size is greater than 2000 KB, else false
        return fileSizeInKB > 2000
    }
    private fun isBitmapSizeGreaterThan2000KB(bitmap: Bitmap): Boolean {
        // Calculate the size of the Bitmap in bytes
        val fileSizeInBytes = bitmap.byteCount.toLong()

        // Convert bytes to kilobytes
        val fileSizeInKB = fileSizeInBytes / 1024 // Size in KB

        // Return true if size is greater than 2000 KB, else false
        return fileSizeInKB > 2000
    }


}