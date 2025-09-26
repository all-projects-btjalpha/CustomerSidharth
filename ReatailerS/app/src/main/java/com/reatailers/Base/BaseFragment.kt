package com.reatailers.Base

import android.app.AlertDialog
import android.app.Dialog
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.ImageDecoder
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.util.Base64
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding
import com.google.android.material.snackbar.Snackbar
import com.reatailers.R
import java.io.ByteArrayOutputStream
import javax.inject.Inject

abstract class BaseFragment<B : ViewBinding> : Fragment() {

    lateinit var binding: B







    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        binding = getFragmentBinding(inflater, container)



        return binding.root
    }



    abstract fun getFragmentBinding(inflater: LayoutInflater, container: ViewGroup?): B

    fun isValidPhoneNumber(phoneNumber: String): Boolean {
        val phonePattern = Patterns.PHONE // Android's built-in phone number pattern
        return phonePattern.matcher(phoneNumber).matches()
    }


    fun showErrorSnackBar(message: String, errorMessage: Boolean) {
        val snackBar =
            Snackbar.make(
                (requireActivity().findViewById(android.R.id.content)),
                message,
                Snackbar.LENGTH_LONG
            )
        val snackBarView = snackBar.view

        if (errorMessage) {
            snackBarView.setBackgroundColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.colorSnackBarError
                )
            )
        } else {
            snackBarView.setBackgroundColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.colorSnackBarSuccess
                )
            )
        }
        snackBar.show()
    }







    fun uppercaseLowerCase( text : String) : String {
        return   text.replaceFirstChar { it.uppercase() }.lowercase().replaceFirstChar { it.uppercase() }
    }

    fun getRawNumberFromEditText(editText: EditText): Long {
        val text = editText.text.toString()
        val unformattedString = text.replace(Regex("[^\\d]"), "")
        return unformattedString.toLongOrNull() ?: 0
    }

    fun getStringImage(bmp: Bitmap): String {
        val baos = ByteArrayOutputStream()
        bmp.compress(Bitmap.CompressFormat.JPEG, 100, baos)
        val imageBytes = baos.toByteArray()
        val input: String = Base64.encodeToString(imageBytes, Base64.DEFAULT)
        return input
    }

    fun getCapturedImage(selectedPhotoUri: Uri): Bitmap {
        val bitmap = when {
            Build.VERSION.SDK_INT < 28 -> MediaStore.Images.Media.getBitmap(
                requireActivity().contentResolver,
                selectedPhotoUri
            )

            else -> {
                val source =
                    ImageDecoder.createSource(requireActivity().contentResolver, selectedPhotoUri)
                ImageDecoder.decodeBitmap(source)
            }
        }
        return bitmap
    }



    fun showImagePickerDialog(onOptionSelected: (Int) -> Unit) {
        val options = arrayOf("Take Photo", "Choose from Gallery", "Cancel")
        AlertDialog.Builder(requireContext())
            .setTitle("Select Option")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> onOptionSelected(0) // Take Photo
                    1 -> onOptionSelected(1) // Choose from Gallery
                    2 -> onOptionSelected(-1) // Cancel
                }
            }
            .show()
    }

    fun isValidAadhaarNumber(str: String?): Boolean {
        // Regex to check valid Aadhaar number.
        val regex = "^[2-9]{1}[0-9]{3}\\s[0-9]{4}\\s[0-9]{4}$"

        // If the string is null or empty, return false
        if (str.isNullOrEmpty()) {
            return false
        }

        // Pattern and matcher to find matching between given string and regular expression
        val pattern = Regex(regex)

        // Return if the string matches the Regex
        return pattern.matches(str)
    }

    fun isValidPanNumber(str: String?): Boolean {
        // Regex to check valid PAN number format.
        val regex = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$"

        // If the string is null or empty, return false
        if (str.isNullOrEmpty()) {
            return false
        }

        // Use Regex pattern to match the given string
        val pattern = Regex(regex)

        // Return if the string matches the Regex
        return pattern.matches(str)
    }

    fun isValidGstNumber(str: String?): Boolean {
        // Regex to check valid GST number format.
        val regex = "^[0-3][0-7][A-Z]{5}[0-9]{4}[A-Z]{1}[1-9A-Z]{1}Z[0-9A-Z]{1}$"

        // If the string is null or empty, return false
        if (str.isNullOrEmpty()) {
            return false
        }

        // Use Regex pattern to match the given string
        val pattern = Regex(regex)

        // Return if the string matches the Regex
        return pattern.matches(str)
    }






}