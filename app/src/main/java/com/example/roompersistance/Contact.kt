package com.example.roompersistance

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

/*🔹Primitive & basic types
      These work directly — no headache:
         Int
         Long
         Float
         Double
         Boolean
         String
  🔹 Byte & binary
         ByteArray
* */


@Entity(tableName = "contact")
data class Contact(
    @PrimaryKey(autoGenerate = true)
    val id : Long,
    val name: String,
    val phone: String,
    // we can't directly save this date that's why we have written a type converter for it.
    val createdDate: Date,
    // using int bcz we can't store boolean in Room
    val isActive: Int
)
