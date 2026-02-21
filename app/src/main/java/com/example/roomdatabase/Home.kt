package com.example.roomdatabase

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.roomdatabase.databinding.ActivityHomeBinding

class Home : AppCompatActivity() {
    lateinit var binding: ActivityHomeBinding
    lateinit var adapter: NoteAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.Addbtn.setOnClickListener{
            startActivity(Intent(this,AddActivity::class.java))
        }

//        val notes = listOf(
//            Note("Mafi",0,"%afdmka","Dahkad"),
//            Note("Mafi",0,"%afdmka","Dahkad"),
//            Note("Mafi",0,"%afdmka","Dahkad"),
//            Note("Mafi",0,"%afdmka","Dahkad")
//
//        )

//        adapter = NoteAdapter(notes)
//        binding.recview.layoutManager =LinearLayoutManager(this)
//        binding.recview.adapter = adapter


    }
}