plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.yemektarifleri"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.yemektarifleri"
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
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    // Retrofit: İnternet üzerinden API ile konuşmamızı sağlar
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    // Gson: API'den gelen karmaşık JSON yazılarını Java nesnelerine çevirir
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

    // Glide: İnternet üzerindeki yemek resimlerini indirip ekranda gösterir
    implementation("com.github.bumptech.glide:glide:4.16.0")

    // Room Database: Favori yemeklerimizi telefona kaydetmek için (v2.6.1)
    val room_version = "2.6.1"
    implementation("androidx.room:room-runtime:$room_version")
    annotationProcessor("androidx.room:room-compiler:$room_version")
}
