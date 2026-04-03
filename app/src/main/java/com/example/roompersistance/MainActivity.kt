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
import java.util.Date

class MainActivity : AppCompatActivity() {

    /* Room:-
    1. Abstraction over SQLite.
    2. Less Boilerplate code.
    3. Compile time verification of SQL Queries.
    * */

    /* Migration in Room:-
       when we do some changes in database it must be reflected to every user including the
       old ones. so, that's why we use migration, when the old users update their app the db
       also get updates to new version.
    * */

    lateinit var contactDatabase: ContactDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // This is not a good practice ; we use singleton instead.
        /*contactDatabase = Room.databaseBuilder<ContactDatabase>(applicationContext,
            ContactDatabase::class.java,
            "contactDB").build()*/

        contactDatabase = ContactDatabase.getDatabase(this)

        // another instance of db to check its singleton behaviour
        val database2 = ContactDatabase.getDatabase(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        GlobalScope.launch {
            contactDatabase.contactDao().insertContact(
                Contact(0, "Rohit Singh", "8175867365",Date(),1)
            )
        }
    }

    fun getData(view: View) {
        contactDatabase.contactDao().getContact().observe(this){
            Log.d("Main Activity",it.toString())
        }
    }
}