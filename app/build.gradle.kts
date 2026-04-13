import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.kapt")
}

val localProperties = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) {
        file.inputStream().use { load(it) }
    }
}

android {
    namespace = "com.smarttour360.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.smarttour360.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
        buildConfigField("String", "OPEN_METEO_GEOCODING_BASE_URL", "\"https://geocoding-api.open-meteo.com/\"")
        buildConfigField("String", "OPEN_METEO_FORECAST_BASE_URL", "\"https://api.open-meteo.com/\"")
        buildConfigField("String", "WIKIMEDIA_COMMONS_BASE_URL", "\"https://commons.wikimedia.org/\"")
        buildConfigField("String", "WIKIPEDIA_BASE_URL", "\"https://en.wikipedia.org/\"")
        buildConfigField("String", "TICKETMASTER_BASE_URL", "\"https://app.ticketmaster.com/\"")
        buildConfigField("String", "GROQ_BASE_URL", "\"https://api.groq.com/\"")
        buildConfigField("String", "OVERPASS_BASE_URL", "\"https://overpass-api.de/\"")
        buildConfigField(
            "String",
            "AVIATIONSTACK_BASE_URL",
            "\"${localProperties.getProperty("AVIATIONSTACK_BASE_URL", "https://api.aviationstack.com/")}\""
        )
        buildConfigField(
            "String",
            "GOOGLE_PLACES_BASE_URL",
            "\"${localProperties.getProperty("GOOGLE_PLACES_BASE_URL", "https://maps.googleapis.com/")}\""
        )
        buildConfigField(
            "String",
            "TICKETMASTER_API_KEY",
            "\"${localProperties.getProperty("TICKETMASTER_API_KEY", "")}\""
        )
        buildConfigField(
            "String",
            "GROQ_API_KEY",
            "\"${localProperties.getProperty("GROQ_API_KEY", "")}\""
        )
        buildConfigField(
            "String",
            "AVIATIONSTACK_API_KEY",
            "\"${localProperties.getProperty("AVIATIONSTACK_API_KEY", "")}\""
        )
        buildConfigField(
            "String",
            "GOOGLE_PLACES_API_KEY",
            "\"${localProperties.getProperty("GOOGLE_PLACES_API_KEY", "")}\""
        )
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
        buildConfig = true
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.fragment:fragment-ktx:1.6.2")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    implementation("com.google.android.gms:play-services-location:21.2.0")
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("io.coil-kt:coil:2.7.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    kapt("androidx.room:room-compiler:2.6.1")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}
