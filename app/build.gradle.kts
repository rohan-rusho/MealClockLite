plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.humonicsglobal.speakerrecognition"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.humonicsglobal.speakerrecognition"
        minSdk = 24
        targetSdk = 36
        versionCode = 711
        versionName = "2.7.71"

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
}