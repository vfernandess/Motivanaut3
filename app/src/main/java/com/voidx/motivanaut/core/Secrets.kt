package com.voidx.motivanaut.core

object Secrets {
    init {
        System.loadLibrary("motivanaut")
    }
    external fun getUnsplashApiKey(): String
    external fun getSqlCipherPassphrase(): String
    external fun getFacebookAppId(): String
    external fun getFacebookClientToken(): String
    external fun getTiktokClientKey(): String
}
