plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.businessradar.app"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.businessradar.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0-alpha"
    }
}
