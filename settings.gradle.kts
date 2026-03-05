
rootProject.name = "demo-project"

dependencyResolutionManagement {
    repositories {
        mavenCentral()

    }
}

pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
    }
}

include(":business-logic")
include(":data-model")
include(":app")