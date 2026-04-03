package com.example.roompersistance

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date


@Entity(tableName = "contact")
data class Contact(
    @PrimaryKey(autoGenerate = true)
    val id : Long,
    val name: String,
    val phone: String,
    // we can't directly save this date that's why we have written a type converter for it.
    val createdDate: Date
)
