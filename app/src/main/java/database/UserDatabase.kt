package com.janely.datossinmvvm.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.janely.datossinmvvm.data.User
import com.janely.datossinmvvm.data.dao.UserDao

@Database(entities = [User::class], version = 1)
abstract class UserDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}