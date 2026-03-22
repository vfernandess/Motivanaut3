# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

# SQLCipher
-keep class net.zetetic.** { *; }
-keep interface net.zetetic.** { *; }

# Ktor
-keep class io.ktor.** { *; }
-keep class kotlinx.coroutines.** { *; }
-dontwarn io.ktor.**

# Kotlin Serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keep,includedescriptorclasses class com.voidx.motivanaut.**$$serializer { *; }
-keepclassmembers class com.voidx.motivanaut.** {
    *** Companion;
}
-keepclasseswithmembers class com.voidx.motivanaut.** {
    kotlinx.serialization.KSerializer serializer(...);
}

# Facebook SDK
-keep class com.facebook.** { *; }
-dontwarn com.facebook.**

# TikTok SDK
-keep class com.tiktok.** { *; }
-dontwarn com.tiktok.**

# NDK / JNI
-keepclasseswithmembernames class * {
    native <methods>;
}

# Coil
-keep class coil3.** { *; }
-dontwarn coil3.**