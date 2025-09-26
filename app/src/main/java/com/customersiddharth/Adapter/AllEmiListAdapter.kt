package com.customersiddharth.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.customersiddharth.MVVM.APIModel.AllEmiListApi.AllEmiListRes
import com.customersiddharth.MVVM.APIModel.GetCustomer.GetCustomerRes
import com.customersiddharth.databinding.LayoutAllEmiListBinding
import com.customersiddharth.databinding.LayoutEmiListBinding

class AllEmiListAdapter (val onClick : (AllEmiListRes.EmiDetail) -> Unit) : ListAdapter<AllEmiListRes.EmiDetail, AllEmiListAdapter.MyViewHolder>(Diff) {
    inner  class MyViewHolder(val binding: LayoutAllEmiListBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(emi: AllEmiListRes.EmiDetail) {
            try {
                binding.tvEmiId.text = emi.emi_id
                if (emi.status == "0"){
                    binding.tvStatus.text = "pending"
                }
                else if (emi.status == "1"){
                    binding.rlEmiDate.visibility = View.VISIBLE
                    binding.view.visibility = View.VISIBLE
                    binding.tvStatus.text = "Active"
                }
                else if (emi.status == "2"){
                    binding.tvStatus.text = "Complete"
                }
                else if (emi.status == "3"){
                    binding.tvStatus.text = "Cancel"
                }

                binding.tvImei.text = emi.imei_number_one
                binding.tvLoanAmount.text = emi.loan_amount
                binding.tvTender.text = emi.tenure_month
                binding.tvEmiDate.text = emi.emi_date

            }catch (_: Exception){

            }
            itemView.setOnClickListener {
                onClick(emi)
            }

        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            LayoutAllEmiListBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    object Diff : DiffUtil.ItemCallback<AllEmiListRes.EmiDetail>() {
        override fun areItemsTheSame(oldItem: AllEmiListRes.EmiDetail, newItem: AllEmiListRes.EmiDetail): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: AllEmiListRes.EmiDetail, newItem: AllEmiListRes.EmiDetail): Boolean {
            return oldItem == newItem
        }
    }
}