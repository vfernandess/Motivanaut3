package com.voidx.motivanaut.core

import android.content.Context
import androidx.startup.Initializer
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DatabaseCopyInitializer : Initializer<Unit> {

    override fun create(context: Context) {
        val dbFile = context.getDatabasePath("motivanaut.db")
        if (!dbFile.exists()) {
            CoroutineScope(Dispatchers.IO).launch {
                dbFile.parentFile?.mkdirs()
                context.assets.open("motivanaut.db").use { input ->
                    dbFile.outputStream().use { output ->
                        input.copyTo(output)
                    }
                }
            }
        }
    }

    override fun dependencies(): List<Class<out Initializer<*>>> =
        listOf(NativeLibrariesInitializer::class.java)

}
