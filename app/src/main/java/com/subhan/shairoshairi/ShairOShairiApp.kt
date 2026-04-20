package com.subhan.shairoshairi

import android.app.Application
import androidx.room.Room
import com.subhan.shairoshairi.data.local.AppDatabase

class ShairOShairiApp : Application() {
    lateinit var database: AppDatabase
        private set

    override fun onCreate() {
        super.onCreate()
        database = Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "shairoshairi_db"
        ).build()
    }
}
