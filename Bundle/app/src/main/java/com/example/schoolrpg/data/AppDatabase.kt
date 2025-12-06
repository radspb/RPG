package com.example.schoolrpg.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [DayEntry::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dayDao(): DayDao
}
