package com.example.dataleakprevent

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.dataleakprevent.databinding.ItemLeakEventBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class LeakEventAdapter : ListAdapter<LeakEvent, LeakEventAdapter.ViewHolder>(DiffCallback) {

    object DiffCallback : DiffUtil.ItemCallback<LeakEvent>() {
        override fun areItemsTheSame(oldItem: LeakEvent, newItem: LeakEvent): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: LeakEvent, newItem: LeakEvent): Boolean =
            oldItem == newItem
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemLeakEventBinding.inflate(inflater, parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ViewHolder(private val binding: ItemLeakEventBinding) : RecyclerView.ViewHolder(binding.root) {
        private val formatter = SimpleDateFormat("MMM dd, HH:mm:ss", Locale.getDefault())

        fun bind(event: LeakEvent) {
            binding.txtType.text = event.type
            binding.txtDetails.text = event.details
            binding.txtReason.text = event.reason
            binding.txtTimestamp.text = formatter.format(Date(event.timestamp))
        }
    }
}
