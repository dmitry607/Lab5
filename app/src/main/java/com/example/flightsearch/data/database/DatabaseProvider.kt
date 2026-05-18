package com.example.flightsearch.data.database

import android.content.Context
import androidx.room.Room

object DatabaseProvider {
    @Volatile
    private var instance: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
        return instance ?: synchronized(this) {
            val db = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "flight_search.db"
            )
                .createFromAsset("databases/flight_search.db")
                .fallbackToDestructiveMigration()
                .build()
            instance = db
            db
        }
    }
}

