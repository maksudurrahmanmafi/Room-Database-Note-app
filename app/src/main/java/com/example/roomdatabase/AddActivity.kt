package com.example.roomdatabase

import android.os.Bundle
import android.provider.ContactsContract.CommonDataKinds.Phone
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.roomdatabase.databinding.ActivityAddBinding

class AddActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddBinding
    private lateinit var db:AppDatabase
    private var noteid = -1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        db = AppDatabase.getDatabase(this)
        noteid = intent.getIntExtra("id",-1)
        if(noteid!=-1){
            binding.nameET.setText(intent.getStringExtra("name"))
            binding.phnET.setText(intent.getIntExtra("phn",0).toString())
            binding.emailET.setText(intent.getStringExtra("email"))
            binding.addressET.setText(intent.getStringExtra("address"))
        }

        binding.saveBtn.setOnClickListener{
            val name = binding.nameET.text.toString()
            val phone = binding.phnET.text.toString().toIntOrNull() ?: 0
            val email = binding.emailET.text.toString()
            val address = binding.addressET.text.toString()

            if (noteid== -1){
              val note = Note(
                  name = name,
                  num = phone,
                  emil = email,
                  add = address
              )
                db.noteDao().insert(note)

            }else{
                //Update
                val note = Note(
                    id = noteid,
                    name = name,
                    num = phone,
                    emil = email,
                    add = address
                )
                db.noteDao().update(note)
            }
            Toast.makeText(this@AddActivity, "data saved successfully", Toast.LENGTH_SHORT).show()
            finish()
        }

    }
}