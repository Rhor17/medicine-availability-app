plugins {
    alias(libs.plugins.android.application) // Apply the plugin here
    alias(libs.plugins.kotlin.android)      // Apply the plugin here
}

android {
    namespace = "com.example.yourapp" // Replace with your actual namespace
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.yourapp"
        minSdk = 24
        targetSdk = 34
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    // Add other configurations like buildFeatures, packagingOptions, etc. as needed
}

dependencies {
    // Your app's dependencies
    // e.g., implementation(libs.androidx.core.ktx)
    // implementation(libs.androidx.appcompat)
}