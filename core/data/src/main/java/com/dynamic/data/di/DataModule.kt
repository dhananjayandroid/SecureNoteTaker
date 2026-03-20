package com.dynamic.data.di

import android.content.Context
import androidx.room.Room
import com.dynamic.data.local.NoteDao
import com.dynamic.data.local.NoteDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import net.sqlcipher.database.SupportFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideDatabaseKey(): ByteArray {
        // Banking apps use EncryptedSharedPreferences for this passkey
        return "banking_grade_super_secret_key_".toByteArray()
    }

    @Provides
    @Singleton
    fun provideNoteDatabase(
        @ApplicationContext context: Context,
        dbKey: ByteArray
    ): NoteDatabase {
        val factory = SupportFactory(dbKey)
        
        return Room.databaseBuilder(
            context,
            NoteDatabase::class.java,
            "banking_encrypted_notes.db"
        )
        .openHelperFactory(factory)
        .fallbackToDestructiveMigration()
        .build()
    }

    @Provides
    @Singleton
    fun provideNoteDao(database: NoteDatabase): NoteDao {
        return database.noteDao()
    }
}
