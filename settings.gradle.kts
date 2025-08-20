pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        plugins {
            id("org.jetbrains.kotlin.jvm") version "2.0.0"
            id("org.jetbrains.kotlin.plugin.compose") version "2.0.0"
        }
    }
}
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}
rootProject.name = "JouwFavoHitjes"
include(":app")
