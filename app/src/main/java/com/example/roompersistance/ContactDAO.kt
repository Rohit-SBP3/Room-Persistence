package com.example.roompersistance

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

/* DAO - Data access object:
   1. Interface containing methods to access DB - CRUD Operations.
   2. We can define multiple DAOs.
* */

@Dao
interface ContactDAO {

    /* Suspend keyword:-
       This function can pause without blocking the thread and resume later.
       👉 delay() does NOT block the thread
       👉 It just suspends the function

       To handle:
          API calls
          Database operations
          Long tasks

       👉 Without freezing UI
    */

    @Insert
    suspend fun insertContact(contact: Contact)

    @Update
    suspend fun updateContact(contact: Contact)

    @Delete
    suspend fun deleteContact(contact: Contact)

    // Check livedata and automatically adapt to background thread
    @Query("SELECT * FROM contact")
    fun getContact(): LiveData<List<Contact>>
}