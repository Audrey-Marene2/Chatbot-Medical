plugins {
    id("com.android.application")
    kotlin("android")
}

android {

    compileSdk = 33
    defaultConfig {
        applicationId = "com.example.medassist"
        minSdk = 23  // Mettre à jour minSdk à 23 pour utiliser Network Security Config
        targetSdk = 33
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true  // Active Jetpack Compose
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.0"  // Version compatible de Kotlin pour Compose

    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    namespace = "com.example.medassist"
    kotlinOptions {
        jvmTarget = "1.8"
    }
}
dependencies {
    // Jetpack Compose
    implementation("androidx.compose.ui:ui:1.4.0")
    implementation("androidx.compose.material3:material3:1.0.0")
    implementation("androidx.compose.ui:ui-tooling-preview:1.4.0")
    implementation("androidx.activity:activity-compose:1.7.0")
    implementation ("androidx.appcompat:appcompat:1.5.0")


    // OkHttp pour les requêtes HTTP
    implementation ("com.squareup.okhttp3:okhttp:4.10.0")
    implementation("com.squareup.okhttp3:okhttp:4.10.0")

    // Pour manipuler JSON
    implementation("org.json:json:20210307")


    // Gson pour la gestion des données JSON
    implementation ("com.google.code.gson:gson:2.8.8")
    // Pour manipuler JSON
    implementation("org.json:json:20210307")

    // Utilisation de JSONObject pour traiter les réponses JSON (si nécessaire)
    implementation ("org.json:json:20210307")


        implementation("com.squareup.okhttp3:okhttp:4.10.0")
        implementation("org.json:json:20210307") // Si tu utilises org.json pour manipuler les objets JSON
    



    // Retrofit
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.google.code.gson:gson:2.8.8")
    implementation("com.squareup.okhttp3:okhttp:4.10.0")

    // Kotlin standard library
    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.8.0")

    // Test dependencies
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.3")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.4.0")
}
