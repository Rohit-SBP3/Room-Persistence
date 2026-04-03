package com.example.roompersistance

import androidx.room.TypeConverter
import java.util.Date

/* Type Converters: SQLite only supports
      1. NULL
      2. INTEGER
      3. REAL
      4. TEXT
      5. BLOB
   * */

class Converters {

    @TypeConverter
    fun fromDateToLong(value: Date): Long{
        return value.time
    }

    @TypeConverter
    fun fromLongToDate(value: Long): Date{
        return Date(value)
    }

}