rootProject.name = "effective-fortnight"

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    id("com.android.settings") version "9.5.3"
}

android {
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }
    targetSdk {
        version = release(37)
    }
    minSdk {
        version = release(24)
    }
}

include(":androidApp")
include(":desktopApp")
include(":sharedLogic")
include(":sharedUI")
include(":webApp")