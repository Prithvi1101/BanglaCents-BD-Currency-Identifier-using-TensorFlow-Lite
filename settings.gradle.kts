pluginManagement {
    repositories {
        google() // For Android-related dependencies
        mavenCentral() // For Kotlin plugin
        gradlePluginPortal() // For Gradle plugin portal
    }
}

dependencyResolutionManagement {
    repositories {
        google() // Ensure Google is included here
        mavenCentral() // Ensure Maven Central is included here
    }
}

rootProject.name = "imageclassifierd"  // Make sure the name is correct
include(":app") // This line includes the 'app' module
