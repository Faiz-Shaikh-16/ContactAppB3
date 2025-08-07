package com.example.contactappb3.di

import android.app.Application
import androidx.room.Room
import com.example.contactappb3.model.database.ContactDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)    //object will be created only once throughout app
object DiModules {

    @Provides
    @Singleton
    fun provideDatabase(context : Application): ContactDatabase {
        return Room.databaseBuilder(
            context,
            ContactDatabase::class.java,
            "contacts_table"
        ).build()
    }



    /*fun provideDatabase1(context : Application) =
        Room.databaseBuilder(
            context,
            ContactDatabase::class.java,
            "contacts_table"
        ).build()*/

   /* @Provides
    @Singleton
    fun provideDatabase(context : Application): ContactDatabase {
        val room = Room.databaseBuilder(
            context,
            ContactDatabase::class.java,
            "contacts_table"

        ).build()
        return room

    }*/
}