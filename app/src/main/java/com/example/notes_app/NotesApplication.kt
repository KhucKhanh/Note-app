// file: NotesApplication.kt
package com.example.notes_app

import android.app.Application
import com.example.notes_app.dao.NoteDatabase
import com.example.notes_app.dao.NoteRepository

class NotesApplication : Application() {
    // lazy = chỉ khởi tạo khi dùng lần đầu
    val database by lazy { NoteDatabase.getDatabase(this) }
    val repository by lazy { NoteRepository(database.noteDao()) }
}
