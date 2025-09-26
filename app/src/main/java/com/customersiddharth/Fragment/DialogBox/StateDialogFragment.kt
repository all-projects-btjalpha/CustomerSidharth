package com.customersiddharth.Fragment.DialogBox

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.customersiddharth.Adapter.StateAdapter
import com.customersiddharth.Base.BaseDialogFragment
import com.customersiddharth.MVVM.APIModel.States.State
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentStateDialogBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
@AndroidEntryPoint
class StateDialogFragment(val onItemSelected: (State) -> Unit) : BaseDialogFragment<FragmentStateDialogBinding>() {


    @Inject
    lateinit var viewModel: AuthViewModel
    private var list: List<State> = ArrayList()

    private val stateAdapter by lazy {
        StateAdapter(onItemClicked = {
            onItemSelected(it)
            dismiss()
        })
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentStateDialogBinding  =  FragmentStateDialogBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        viewModel.getAllStatesFun()
        binding.etSearchState.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                filterState(p0.toString().trim())
            }

            override fun afterTextChanged(p0: Editable?) {

            }
        })



        stateApiResponse()
        setStateAdapter()



    }
    private fun setStateAdapter() {
        binding.rvState.apply {
            adapter = stateAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun stateApiResponse() {
        viewModel.getAllStatesLiveData.observe(viewLifecycleOwner) {
            stateAdapter.submitList(it.states)
            list = it.states
        }

    }

    override fun onResume() {
        super.onResume()
        dialog?.window?.setLayout(
            500,
            700
        )
        dialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
    }

    private fun filterState(searchText: String) {
        val filteredList = list.filter {
            it.name.startsWith(searchText.uppercase(), ignoreCase = true)
        }
        stateAdapter.submitList(filteredList)
    }

}