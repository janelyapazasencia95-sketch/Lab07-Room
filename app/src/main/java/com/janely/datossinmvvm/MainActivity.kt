package com.janely.datossinmvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import com.janely.datossinmvvm.data.User
import com.janely.datossinmvvm.data.database.UserDatabase
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            UserDatabase::class.java,
            "user-db"
        ).build()

        // INSERTAR
        GlobalScope.launch {
            db.userDao().insert(User(firstName = "Janely", lastName = "Apaza"))
        }

        // LISTAR
        GlobalScope.launch {
            val lista = db.userDao().getAll()
            lista.forEach {
                println(it.firstName)
            }
        }

        // ELIMINAR
        GlobalScope.launch {
            db.userDao().deleteLast()
        }

        setContent {
            // UI vacía por ahora
        }
    }
}