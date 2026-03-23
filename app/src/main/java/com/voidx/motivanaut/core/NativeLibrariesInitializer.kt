package com.voidx.motivanaut.core

import android.content.Context
import androidx.startup.Initializer

class NativeLibrariesInitializer : Initializer<Unit> {
    override fun create(context: Context) {
        System.loadLibrary("sqlcipher")
        System.loadLibrary("motivanaut")
    }

    override fun dependencies(): List<Class<out Initializer<*>>> = emptyList()
}
