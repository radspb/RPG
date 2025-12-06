package com.example.schoolrpg.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "day_entries")
data class DayEntry(
    @PrimaryKey val date: String,
    val xp: Int,
    val energy: Int,
    val confidence: Int,
    val victories: String?,
    val comment: String?
)
