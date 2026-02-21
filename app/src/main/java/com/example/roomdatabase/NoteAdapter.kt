package com.example.roomdatabase

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.LiveData
import androidx.recyclerview.widget.RecyclerView
import com.example.roomdatabase.databinding.NoteBinding

class NoteAdapter(private var list: List<Note>,
                  private val onEdit:(Note)->Unit,
                  private val onDelete:(Note)->Unit

):RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {
    inner class NoteViewHolder(val binding: NoteBinding):RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = NoteBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return NoteViewHolder(binding)

    }
    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {

        val note = list[position]
        holder.binding.name.text=note.name
        holder.binding.email.text=note.emil
        holder.binding.phone.text=note.num.toString()
        holder.binding.address.text=note.add


        holder.binding.editBtn.setOnClickListener{
            onEdit(note)
        }
        holder.binding.deleteBtn.setOnClickListener{
            onDelete(note)
        }


    }

    override fun getItemCount(): Int =list.size

    fun updateList(newList: List<Note>) {
        list = newList
        notifyDataSetChanged()
    }
}