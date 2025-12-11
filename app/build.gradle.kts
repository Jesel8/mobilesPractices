plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("kotlin-kapt") // OBLIGATORIO: Para Room
}

android {
    namespace = "com.example.examenu3"
    compileSdk = 35 // Mantenemos la versión estable 35

    defaultConfig {
        applicationId = "com.example.examenu3"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    // --- CORRECCIÓN DE VERSIONES ---
    // No usamos 'libs.androidx.core.ktx' porque trae la versión inestable 1.17.0
    // Usamos la 1.15.0 que funciona con SDK 35
    implementation("androidx.core:core-ktx:1.15.0")

    // No usamos 'libs.androidx.activity.compose' porque trae la versión inestable 1.12.1
    // Usamos la 1.9.3 que es estable
    implementation("androidx.activity:activity-compose:1.9.3")

    // Lifecycle estable
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")

    // Compose BOM (Maneja las versiones de la UI)
    implementation(platform("androidx.compose:compose-bom:2024.04.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")

    // --- NUEVAS DEPENDENCIAS DEL EXAMEN ---

    // 1. Navegación
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // 2. Retrofit + Gson (API)
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // 3. Room (Base de datos local)
    val roomVersion = "2.6.1"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    kapt("androidx.room:room-compiler:$roomVersion")

    // 4. Coil (Imágenes)
    implementation("io.coil-kt:coil-compose:2.6.0")

    // 5. ViewModel
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")

    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.04.01"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}