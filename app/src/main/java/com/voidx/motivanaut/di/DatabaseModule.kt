package com.voidx.motivanaut.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.RoomDatabase.PrepackagedDatabaseCallback
import androidx.sqlite.db.SupportSQLiteDatabase
import com.voidx.motivanaut.core.Secrets
import com.voidx.motivanaut.data.local.MotivonautDatabase
import com.voidx.motivanaut.data.local.QuoteDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MotivonautDatabase {
//        val passphrase = Secrets.getSqlCipherPassphrase().toByteArray()
//        val factory = SupportOpenHelperFactory(passphrase)
        return Room.databaseBuilder(context, MotivonautDatabase::class.java, "motivanaut.db")
            .createFromAsset("motivanaut.db", callback = object : PrepackagedDatabaseCallback() {
                override fun onOpenPrepackagedDatabase(db: SupportSQLiteDatabase) {
                    super.onOpenPrepackagedDatabase(db)
                }
            })
            .addCallback(object : RoomDatabase.Callback() {

            })
//            .openHelperFactory(factory)
            .build()
    }

    @Provides
    fun provideQuoteDao(db: MotivonautDatabase): QuoteDao = db.quoteDao()
}
