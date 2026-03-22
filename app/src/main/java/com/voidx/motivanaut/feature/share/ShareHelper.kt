package com.voidx.motivanaut.feature.share

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast

object ShareHelper {
    fun share(context: Context, platform: SharePlatform, imageUri: Uri) {
        when (platform) {
            SharePlatform.WHATSAPP -> shareWhatsApp(context, imageUri)
            SharePlatform.INSTAGRAM -> shareInstagram(context, imageUri)
            SharePlatform.TIKTOK -> shareTikTok(context, imageUri)
        }
    }

    private fun shareWhatsApp(context: Context, imageUri: Uri) {
        if (!isAppInstalled(context, "com.whatsapp")) {
            Toast.makeText(context, "WhatsApp is not installed", Toast.LENGTH_SHORT).show()
            return
        }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "image/*"
            setPackage("com.whatsapp")
            putExtra(Intent.EXTRA_STREAM, imageUri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(intent)
    }

    private fun shareInstagram(context: Context, imageUri: Uri) {
        if (!isAppInstalled(context, "com.instagram.android")) {
            Toast.makeText(context, "Instagram is not installed", Toast.LENGTH_SHORT).show()
            return
        }
        val intent = Intent("com.instagram.share.ADD_TO_STORY").apply {
            setPackage("com.instagram.android")
            setDataAndType(imageUri, "image/*")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(intent)
    }

    private fun shareTikTok(context: Context, imageUri: Uri) {
        val tiktokPackages = listOf("com.zhiliaoapp.musically", "com.ss.android.ugc.trill")
        val installedPackage = tiktokPackages.firstOrNull { isAppInstalled(context, it) }
        if (installedPackage == null) {
            Toast.makeText(context, "TikTok is not installed", Toast.LENGTH_SHORT).show()
            return
        }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "image/*"
            setPackage(installedPackage)
            putExtra(Intent.EXTRA_STREAM, imageUri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(intent)
    }

    private fun isAppInstalled(context: Context, packageName: String): Boolean {
        return try {
            context.packageManager.getPackageInfo(packageName, 0)
            true
        } catch (e: PackageManager.NameNotFoundException) {
            false
        }
    }
}
