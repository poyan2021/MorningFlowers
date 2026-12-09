plugins {
    id("com.android.application")
}

android {
    namespace = "ir.golgoli.morning"
    compileSdk = 36

    defaultConfig {
        applicationId = "ir.golgoli.morning"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    // A fixed key, so every new build installs over the old one and keeps the child's flowers.
    // Fine for family sharing. For Google Play, make your own private key and keep it out of the repo.
    signingConfigs {
        create("family") {
            storeFile = file("golgoli-family.jks")
            storePassword = "golgoli-family"
            keyAlias = "golgoli"
            keyPassword = "golgoli-family"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("family")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
