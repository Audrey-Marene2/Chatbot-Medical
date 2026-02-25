buildscript {
    repositories {
        google()  // Référentiel pour les outils Android et autres dépendances Google
        mavenCentral()  // Référentiel pour Maven Central
    }
    dependencies {
        // Plugin Android (mettez à jour avec la dernière version stable)
        classpath("com.android.tools.build:gradle:7.4.2") // Dernière version stable du plugin Android

        // Plugin Kotlin (mettez à jour avec la dernière version stable)
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.0") // Version la plus récente de Kotlin
    }
}

allprojects {
    repositories {
        google()  // Référentiel pour les outils Android et autres dépendances Google
        mavenCentral()  // Référentiel pour Maven Central
    }
}
