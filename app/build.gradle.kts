plugins {
    alias(libs.plugins.android.application)
    // ❌ remove Kotlin since you are writing Java
    // id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.moklet.dttask"
    compileSdk = 35 // Android 15 = API 35 (not 36)

    defaultConfig {
        applicationId = "com.moklet.dttask"
        minSdk = 26 // safe minimum, 35 is too new
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    implementation("com.github.yuriy-budiyev:flipclock:1.1.0")
}
