plugins {
    id("com.android.application") // Android application plugin
    id("org.jetbrains.kotlin.android") version "1.7.20" // Kotlin plugin with version
}

android {
    namespace = "com.example.imageclassifierd"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.imageclassifierd"
        minSdk = 24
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

    buildFeatures {
        mlModelBinding = true
    }
}

dependencies {
    implementation("org.tensorflow:tensorflow-lite:2.11.0") // Add tensorflow-lite
    implementation("org.tensorflow:tensorflow-lite-support:2.11.0") // Add support
    implementation("org.tensorflow:tensorflow-lite-metadata:2.11.0") // Add metadata

    // Other dependencies
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.tensorflow.lite.support)
    implementation(libs.tensorflow.lite.metadata)
    implementation(libs.litert.support.api)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
