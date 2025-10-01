package com.example.notes_app.dao

import androidx.room.*
import com.example.notes_app.model.Note
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDAO {
    @Query("SELECT * FROM notes ORDER BY ID DESC")
    fun getAllNotes(): Flow<List<Note>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: Note)

    @Delete
    suspend fun deleteNote(note: Note)

    @Query("SELECT * FROM notes WHERE content LIKE '%' || :query || '%' ORDER BY id DESC ")
    fun searchNotes(query: String): Flow<List<Note>>
}