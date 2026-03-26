package com.karim.portfoliosample.notes

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.karim.portfoliosample.notes.databinding.ItemNoteBinding

class NotesAdapter(private val items: List<Note>) : RecyclerView.Adapter<NotesAdapter.VH>() {

    class VH(val binding: ItemNoteBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemNoteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val n = items[position]
        holder.binding.textTitle.text = n.title
        holder.binding.textBody.text = n.body
    }

    override fun getItemCount() = items.size
}
