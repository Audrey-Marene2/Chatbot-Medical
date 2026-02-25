pluginManagement {
    repositories {
        google() // Ajoutez Google
        mavenCentral() // Ajoutez Maven Central
    }
}

dependencyResolutionManagement {
    repositories {
        google() // Ajoutez Google
        mavenCentral() // Ajoutez Maven Central
    }
}


rootProject.name = "MedAssist"
include(":app")
