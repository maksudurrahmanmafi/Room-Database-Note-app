package com.example.roomdatabase

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "notes")
data class Note(
    @PrimaryKey (autoGenerate = true)
    val id :Int =  0,
    val name:String,
    val num :Int,
    val emil:String,
    val add:String
)
