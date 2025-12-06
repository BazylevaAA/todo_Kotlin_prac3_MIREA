plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.task3_part3"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.task3_part3"
        minSdk = 24
        targetSdk = 36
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    dependencies {

        // обычные зависимости приложения
        implementation(libs.androidx.core.ktx)
        implementation(libs.androidx.lifecycle.runtime.ktx)
        implementation(libs.androidx.activity.compose)
        implementation(platform(libs.androidx.compose.bom))
        implementation(libs.androidx.compose.ui)
        implementation(libs.androidx.compose.ui.graphics)
        implementation(libs.androidx.compose.ui.tooling.preview)
        implementation(libs.androidx.compose.material3)
        implementation(libs.firebase.crashlytics.buildtools)
        implementation(libs.androidx.navigation.compose)
        implementation("com.google.code.gson:gson:2.10.1")

        // ЮНИТ-ТЕСТЫ (JVM)
        testImplementation(libs.junit)
        // вот это в main не нужно, лучше так:
        testImplementation(kotlin("test"))

        // ANDROID UI-ТЕСТЫ
        // JUnit для instrumented tests
        androidTestImplementation("androidx.test.ext:junit:1.1.5")
        // Espresso
        androidTestImplementation("androidx.test.espresso:espresso-core:3.5.0")

        // Compose UI тесты (версия берётся из BOM сверху)
        androidTestImplementation(platform(libs.androidx.compose.bom))
        androidTestImplementation("androidx.compose.ui:ui-test-junit4")
        debugImplementation("androidx.compose.ui:ui-test-manifest")

        // тулзы превью
        debugImplementation(libs.androidx.compose.ui.tooling)
    }


}