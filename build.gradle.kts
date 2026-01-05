buildscript {
    repositories {
        google() // For Android-related dependencies
        mavenCentral() // For TensorFlow Lite dependencies
    }

    dependencies {
        classpath("com.android.tools.build:gradle:9.2.1") // Remove this line
    }
}

allprojects {
    repositories {
        google() // Ensure Google is included here
        mavenCentral() // Ensure Maven Central is here
    }
}
