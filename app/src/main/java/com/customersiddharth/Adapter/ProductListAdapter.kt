package com.customersiddharth.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.customersiddharth.MVVM.APIModel.ProductList.Product
import com.customersiddharth.databinding.ItemProductBinding

class ProductListAdapter(val onClick : (Product) -> Unit) : ListAdapter<Product, ProductListAdapter.MyViewHolder>(Diff) {
  inner  class MyViewHolder(val binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) {
            try {
                Glide.with(binding.ivProduct).load(product.image).into(binding.ivProduct)
                binding.tvProduct.text = product.title
                binding.tvPrice.text = product.price
            }catch (_: Exception){

            }
            itemView.setOnClickListener {
                onClick(product)
            }

        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            ItemProductBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    object Diff : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem == newItem
        }
    }
}