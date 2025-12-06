package com.example.schoolrpg.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface DayDao {
    @Query("SELECT * FROM day_entries ORDER BY date DESC")
    fun getAll(): Flow<List<DayEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: DayEntry)

    @Delete
    suspend fun delete(entry: DayEntry)
}
