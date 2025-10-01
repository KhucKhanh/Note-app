package com.example.notes_app.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.notes_app.R
import com.example.notes_app.model.Note

class NoteAdapter(
    private val notes: MutableList<Note>,
    private val onLongClick: (Note) -> Unit
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    // ViewHolder: giữ tham chiếu đến các View của mỗi item
    class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textContent: TextView = itemView.findViewById(R.id.textNoteContent)
    }

    // Tạo ViewHolder (gắn layout item)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_note, parent, false)   // item_note.xml là layout của 1 note
        return NoteViewHolder(view)
    }

    // Gán dữ liệu cho ViewHolder
    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = notes[position]
        holder.textContent.text = note.content

        holder.itemView.setOnLongClickListener {
            onLongClick(note) // gọi callback từ Activity
            true
        }
    }

    // Trả về số lượng item
    override fun getItemCount(): Int = notes.size

    fun setNotes(newNotes: List<Note>) {
        notes.clear()
        notes.addAll(newNotes)
        notifyDataSetChanged()
    }

}
