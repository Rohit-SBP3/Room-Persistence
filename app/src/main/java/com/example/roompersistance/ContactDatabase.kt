package com.example.roompersistance

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.db.SupportSQLiteDatabase

// entries array - can have multiple tables so that's why we define a array.
// abstract class and extends room db - RoomDatabase().
@Database(entities = [Contact::class], version = 2, exportSchema = false)
// Defining Type Converter
@TypeConverters(Converters::class)
abstract class ContactDatabase : RoomDatabase() {

    // defining Dao interface :- Contact Dao can be multiple..
    abstract fun contactDao(): ContactDAO

    //Singleton
    companion object {

        // Creating a migration object for migrating..
        val migration_1_2 = object : Migration(1,2){
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE contact ADD COLUMN isActive INTEGER NOT NULL DEFAULT(1)")
            }
        }

        // private database instance
        @Volatile
        private var Instance: ContactDatabase? = null

        // public method to access it
        fun getDatabase(context: Context): ContactDatabase {

            if (Instance == null) {
                synchronized(this) {
                    Instance = Room.databaseBuilder<ContactDatabase>(
                        context.applicationContext,
                        ContactDatabase::class.java,
                        "contactDB",
                    ).addMigrations(migration_1_2).build()
                }
            }
            return Instance!!
        }
    }

}

// volatile :- when anything is written on the instance of db then all the threads working on it
// get to know about the update and its updated value.

// In android there could be multiple thread working on db so to avoid multiple thread changing
// the data at same time we use synchronized block to lock it(singleton).