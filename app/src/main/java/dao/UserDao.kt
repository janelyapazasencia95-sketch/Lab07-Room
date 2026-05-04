package com.janely.datossinmvvm.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.janely.datossinmvvm.data.User

@Dao
interface UserDao {

    @Query("SELECT * FROM User")
    suspend fun getAll(): List<User>

    @Insert
    suspend fun insert(user: User)

    @Query("DELETE FROM User WHERE uid = (SELECT MAX(uid) FROM User)")
    suspend fun deleteLast()
}