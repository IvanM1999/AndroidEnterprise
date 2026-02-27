# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in the SDK, rather than replacing them
# You can edit the include path and order by changing the proguardFiles
# directive in build.gradle.

# Retrofit
-keep class com.squareup.retrofit2.** { *; }
-keepclasseswithmembers class * {
    @retrofit2.* <methods>;
}

# Gson
-keep class com.google.gson.** { *; }
-keepclassmembers class ** {
    @com.google.gson.annotations.SerializedName <fields>;
}

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keepclassmembers @androidx.room.Entity class * { *; }

# OkHttp
-dontwarn okhttp3.**
-dontwarn okio.**

# Java standard library
-keep class java.lang.ClassValue { *; }
-keep class java.lang.invoke.* { *; }

# Applications
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
