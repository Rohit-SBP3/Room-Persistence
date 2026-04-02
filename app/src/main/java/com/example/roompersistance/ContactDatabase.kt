package com.example.roompersistance

import androidx.room.Database
import androidx.room.RoomDatabase

// entries array - can have multiple tables so that's why we define a array.
// abstract class and extends room db - RoomDatabase().
@Database(entities = [Contact::class], version = 1, exportSchema = false)
abstract class ContactDatabase: RoomDatabase() {

    // defining Dao interface :- Contact Dao can be multiple..
    abstract fun contactDao(): ContactDAO

}