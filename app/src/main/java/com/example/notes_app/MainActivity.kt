package com.example.notes_app

import android.content.Context
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notes_app.adapter.NoteAdapter
import com.example.notes_app.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: NoteAdapter

    private val noteViewModel: NoteViewModel by viewModels {
        NoteViewModelFactory((application as NotesApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = NoteAdapter(mutableListOf()) { note ->
            AlertDialog.Builder(this)
                .setTitle("Xoá ghi chú")
                .setMessage("Bạn có chắc muốn xoá ghi chú này không?")
                .setPositiveButton("Xoá") { _, _ ->
                    noteViewModel.deleteNote(note)
                }
                .setNegativeButton("Huỷ", null)
                .show()        }
        binding.recyclerViewNotes.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewNotes.adapter = adapter


        lifecycleScope.launch {
            noteViewModel.notes.collect { notes ->
                adapter.setNotes(notes)
            }
        }

        binding.fabAddNote.setOnClickListener {
            val dialogView = layoutInflater.inflate(R.layout.activity_add_note, null)

            val etContent = dialogView.findViewById<EditText>(R.id.etContent)
            val btnCancel = dialogView.findViewById<Button>(R.id.btnCancel)
            val btnSave = dialogView.findViewById<Button>(R.id.btnSave)

            val dialog = AlertDialog.Builder(this)
                .setView(dialogView)
                .setCancelable(false)
                .create()

            btnCancel.setOnClickListener {
                dialog.dismiss()
            }

            btnSave.setOnClickListener {
                val content = etContent.text.toString().trim()
                if (content.isNotEmpty()) {
                    noteViewModel.addNote(content) // thêm vào DB
                    dialog.dismiss()
                } else {
                    etContent.error = "Không được để trống"
                }
            }

            dialog.show()
        }

        binding.searchItem.doAfterTextChanged  { editable ->
            val query = editable.toString()
            lifecycleScope.launch {
                noteViewModel.searchNotes(query).collect { notes ->
                    adapter.setNotes(notes)
                }
            }
        }

        binding.iconSearch.setOnClickListener {
            hideKeyboard()
            binding.searchItem.clearFocus()
        }
    }

    private fun hideKeyboard() {
        val inputMethodManager = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        val currentFocusedView = currentFocus
        currentFocusedView?.let {
            inputMethodManager.hideSoftInputFromWindow(it.windowToken, 0)
        }
    }
}

