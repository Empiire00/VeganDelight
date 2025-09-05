rootProject.name = "VeganDelight"

pluginManagement {
    val loom_version: String by settings
    plugins {
        id("fabric-loom") version loom_version
    }
    repositories {
        maven("https://maven.fabricmc.net/")
        maven("https://maven.neoforged.net/releases")
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}
// re-enable neoforge, when dependencies are available
include("common", "fabric") //, "neoforge")
