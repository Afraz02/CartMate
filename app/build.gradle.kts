plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.android.libraries.mapsplatform.secrets.gradle.plugin)
    alias(libs.plugins.google.gms.google.services)
}

android {
    namespace = "com.example.cartmate"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.cartmate"
        minSdk = 21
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

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.imageslideshow)
    implementation(libs.preference)
    implementation("de.hdodenhof:circleimageview:3.1.0")

    implementation(libs.zxing.android.embedded)
    implementation(libs.material.v120)

    implementation(libs.play.services.maps)
    implementation(platform(libs.firebase.bom))
    implementation(libs.google.firebase.messaging)
    implementation(libs.firebase.firestore)
    implementation(libs.firebase.storage)

    implementation(libs.glide)
    // ✅ REMOVED: implementation(libs.recyclerview.v7) ❌
    implementation("androidx.recyclerview:recyclerview:1.3.1") // ✅ Use AndroidX instead

    annotationProcessor(libs.compiler)

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
