package com.example.roompersistance

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.room.Room
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    lateinit var contactDatabase: ContactDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // This is not a good practice ; we use singleton instead.
        contactDatabase = Room.databaseBuilder<ContactDatabase>(applicationContext,
            ContactDatabase::class.java,
            "contactDB").build()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        GlobalScope.launch {
            contactDatabase.contactDao().insertContact(
                Contact(0, "Rohit Singh", "8175867365")
            )
        }
    }

    fun getData(view: View) {
        contactDatabase.contactDao().getContact().observe(this){
            Log.d("Main Activity",it.toString())
        }
    }
}