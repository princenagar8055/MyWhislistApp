package com.example.mywhislistapp

import android.content.Context
import androidx.room.Room
import com.example.mywhislistapp.data.WishDatabase
import com.example.mywhislistapp.data.WishRepository

object Graph {
    lateinit var database : WishDatabase

    val wishRepository by lazy {
        WishRepository(wishDao = database.wishDao())
    }

    //database initialization
    fun provide(context : Context){
        database = Room.databaseBuilder( context ,
            WishDatabase::class.java,
            "wishlist.db"
        ).build()
    }


}

//This object will be created only when it is used for the first time, and only once.