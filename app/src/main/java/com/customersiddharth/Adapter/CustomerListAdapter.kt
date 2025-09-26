package com.customersiddharth.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.customersiddharth.MVVM.APIModel.CustomerList.CustomerListRes
import com.customersiddharth.MVVM.APIModel.ProductList.Product
import com.customersiddharth.R
import com.customersiddharth.databinding.ItemProductBinding
import com.customersiddharth.databinding.LayoutCustomerListBinding

class CustomerListAdapter (val onClick : (CustomerListRes.Customer) -> Unit) : ListAdapter<CustomerListRes.Customer, CustomerListAdapter.MyViewHolder>(Diff) {
    inner  class MyViewHolder(val binding: LayoutCustomerListBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(customer: CustomerListRes.Customer) {
            try {
                Glide.with(binding.ivProfile).load(customer.profile).placeholder(R.drawable.userr).into(binding.ivProfile)
                binding.tvCustomerId.text = customer.customer_id
                if (customer.approve == "1"){
                    binding.tvApprove.text = "Approved"
                }else{
                    binding.tvApprove.text = "Pending"
                }
                binding.tvFirstName.text = customer.first_name+" "+customer.last_name
                binding.tvDob.text = customer.dob
                binding.tvGender.text = customer.gender
                binding.tvOccupation.text = customer.occupation
                binding.tvMonthlySalary.text = customer.monthly_salary
                binding.tvAdharNumber.text = customer.aadhaar_num
                binding.tvEmail.text = customer.email
                binding.tvPrimaryNumber.text = customer.primary_num
            }catch (_: Exception){

            }
            itemView.setOnClickListener {
                onClick(customer)
            }

        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            LayoutCustomerListBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    object Diff : DiffUtil.ItemCallback<CustomerListRes.Customer>() {
        override fun areItemsTheSame(oldItem: CustomerListRes.Customer, newItem: CustomerListRes.Customer): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: CustomerListRes.Customer, newItem: CustomerListRes.Customer): Boolean {
            return oldItem == newItem
        }
    }
}