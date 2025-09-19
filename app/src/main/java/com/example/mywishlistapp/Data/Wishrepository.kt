package com.example.mywishlistapp.Data

import kotlinx.coroutines.flow.Flow

class Wishrepository(private val wishDao: WishDao) {

    suspend fun addWish(wish:Wish){
        wishDao.addAWish(wish)
    }
    fun getAllWishes(): Flow<List<Wish>> {
        return wishDao.getAllWishes()
    }
    suspend fun updateWish(wish: Wish){
        wishDao.updateAWish(wish)
    }
    suspend fun deleteWish(wish: Wish){
        wishDao.deleteAWish(wish)
    }
    fun getWishById(id:Long):Flow<Wish>{
        return wishDao.getAWishById(id)
    }

}