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
    private lateinit var db:AppDatabase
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
        db = AppDatabase.getDatabase(this)
        loadData()
        binding.recview.layoutManager =LinearLayoutManager(this)

    }

    override fun onResume() {
        super.onResume()
        loadData()
    }
    private fun loadData() {
        db.noteDao().getallNotes().observe(this) { list ->
            // ekhane 'list' ekhon List<Note>
            adapter = NoteAdapter(
                list,
                onEdit = { note ->
                    val intent = Intent(this, AddActivity::class.java)
                    intent.putExtra("id", note.id)
                    intent.putExtra("name", note.name)
                    intent.putExtra("phn", note.num)
                    intent.putExtra("email", note.emil)
                    intent.putExtra("address", note.add)
                    startActivity(intent)
                },
                onDelete = { note ->
                    db.noteDao().delete(note)
                    // LiveData automatic update korbe, manually reload lagbe na
                }
            )
            binding.recview.adapter = adapter
        }
    }



}
