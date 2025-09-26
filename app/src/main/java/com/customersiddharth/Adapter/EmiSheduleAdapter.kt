package com.customersiddharth.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.customersiddharth.MVVM.APIModel.GetEmiDetails.GetEmiDetailRes
import com.customersiddharth.R
import com.customersiddharth.databinding.LayoutEmiSheduleBinding

class EmiSheduleAdapter (val onClick : (GetEmiDetailRes.EmiSchedule) -> Unit) : ListAdapter<GetEmiDetailRes.EmiSchedule, EmiSheduleAdapter.MyViewHolder>(Diff) {
    inner  class MyViewHolder(val binding: LayoutEmiSheduleBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(emi: GetEmiDetailRes.EmiSchedule) {
            try {
                binding.tvEmiId.text = emi.emi_id
                binding.tvBouncePrice.text = emi.bounce_price?.toString()
                binding.tvEmiDate.text = emi.emi_date.toString()
                binding.tvEmiMonth.text = emi.emi_per_month.toString()
                binding.tvTotalPayLoan.text = emi.total_pay_loan.toString()

                if (emi.pay_status == 0){
                    binding.tvStatus.text = "Process"
                    binding.tvPay.setBackgroundResource(R.drawable.pay_back_proccess)
                }
                else if (emi.pay_status == 1){
                    binding.tvStatus.text = "Pay"
                    binding.tvPay.setBackgroundResource(R.drawable.pay_back_pay)
                    itemView.setOnClickListener {
                        binding.tvPay.setOnClickListener {
                            onClick(emi)
                        }
                    }
                }
                else if (emi.pay_status == 2){
                    binding.tvPay.setBackgroundResource(R.drawable.pay_bg)
                    binding.tvStatus.text = "Paid"
                }

            }catch (e: Exception){

            }


        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            LayoutEmiSheduleBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    object Diff : DiffUtil.ItemCallback<GetEmiDetailRes.EmiSchedule>() {
        override fun areItemsTheSame(oldItem: GetEmiDetailRes.EmiSchedule, newItem: GetEmiDetailRes.EmiSchedule): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: GetEmiDetailRes.EmiSchedule, newItem: GetEmiDetailRes.EmiSchedule): Boolean {
            return oldItem == newItem
        }
    }
}