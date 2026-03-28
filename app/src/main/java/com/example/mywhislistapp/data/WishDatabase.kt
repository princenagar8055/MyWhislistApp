package com.example.mywhislistapp.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Wish::class],
    version = 1,
    exportSchema = false
)
 abstract class WishDatabase : RoomDatabase (){
    abstract fun wishDao() : WishDao
}

// what the database should be looking like
// multiple entities
// here we creates a wishdatabase which is type of roomdatabase class.