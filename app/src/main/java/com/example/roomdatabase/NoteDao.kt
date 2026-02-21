package com.example.roomdatabase

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface NoteDao {
    @Update
    fun update(note: Note)
    @Insert
    fun insert(note: Note)
    @Delete
    fun delete(note: Note)
    @Query("SELECT * FROM notes ORDER BY id DESC")
    fun getallNotes():LiveData<List<Note>>
}