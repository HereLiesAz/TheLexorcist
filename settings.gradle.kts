pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        // The standalone Android updater is resolved only from its published Maven repository.
        exclusiveContent {
            forRepository { maven("https://raw.githubusercontent.com/HereLiesAz/AzNavRail/update-maven/") }
            filter {
                includeModule("com.github.HereLiesAz.AzNavRail", "aznavrail-updates-compat")
                includeModule("com.github.HereLiesAz.AzNavRail", "aznavrail-updates-play-compat")
            }
        }
        google()
        mavenCentral()
        maven("https://jitpack.io")
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
        // MSAL's display-mask dependency belongs to the existing Duo SDK feed.
        // Do not let an unrelated retired Compose repository block its resolution.
        exclusiveContent {
            forRepository { maven("https://pkgs.dev.azure.com/MicrosoftDeviceSDK/DuoSDK-Public/_packaging/Duo-SDK-Feed/maven/v1") }
            filter { includeModule("com.microsoft.device.display", "display-mask") }
        }
    }
}

rootProject.name = "The Lexorcist"

// :shared holds the Kotlin/Compose Multiplatform core -- domain models, the
// evidence pipeline contracts and the cross-platform UI. :app is the Android
// entry point and hosts the platform integrations (Google APIs, POI, ML Kit,
// Rhino, Vosk, WorkManager) that cannot be expressed in common code.
include(":shared")
include(":app")
