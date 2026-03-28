package com.example.mywhislistapp.data

import kotlinx.coroutines.flow.Flow

class WishRepository(private  val wishDao: WishDao) {

    suspend fun addAWish(wish: Wish){
        wishDao.addAWish(wish)
    }

    fun  getWishes(): Flow<List<Wish>> = wishDao.getAllWishes()

    fun getAWishById(id: Long) : Flow<Wish>{
        return wishDao.getAWishById(id)
    }

    suspend fun updateAWish(wish: Wish){
        wishDao.updateAWish(wish)
    }

    suspend fun deleteAWish(wish: Wish){
        wishDao.deleteAWish(wish)
    }


 }


//workflow 3
// take care of the wishdao functions and ensuring they happen in right approach
 // it's like bridge between the Dao and the viewModel