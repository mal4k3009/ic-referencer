package com.example.icexplainer

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.icexplainer.databinding.ItemIcBinding
import com.example.icexplainer.models.Ic

class IcAdapter(private val onItemClick: (Ic) -> Unit) :
    ListAdapter<Ic, IcAdapter.IcViewHolder>(IcDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IcViewHolder {
        val binding = ItemIcBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return IcViewHolder(binding)
    }

    override fun onBindViewHolder(holder: IcViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class IcViewHolder(private val binding: ItemIcBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }
        }

        fun bind(ic: Ic) {
            binding.apply {
                tvIcName.text = ic.name
                tvShortDescription.text = ic.shortDescription
                chipCategory.text = ic.category
                ivPinDiagram.setImageResource(ic.pinDrawableRes)
            }
        }
    }

    private class IcDiffCallback : DiffUtil.ItemCallback<Ic>() {
        override fun areItemsTheSame(oldItem: Ic, newItem: Ic): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Ic, newItem: Ic): Boolean {
            return oldItem == newItem
        }
    }
}

