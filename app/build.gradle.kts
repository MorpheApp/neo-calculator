plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "app.morphe.neocalculator"
    compileSdk = 37

    defaultConfig {
        applicationId = "app.morphe.neocalculator"
        minSdk = 26
        targetSdk = 37
        // Set from app/gradle.properties, which semantic-release updates on each release.
        versionName = version.toString()
        // Minutes since the epoch, so every build has a higher version code than the last.
        versionCode = (System.currentTimeMillis() / (60 * 1000)).toInt()
    }

    val keystore = providers.gradleProperty("neoKeystore").orNull

    signingConfigs {
        if (keystore != null) {
            create("release") {
                storeFile = file(keystore)
                storePassword = providers.gradleProperty("neoKeystorePassword").get()
                keyAlias = providers.gradleProperty("neoSigningAlias").get()
                keyPassword = providers.gradleProperty("neoKeyPassword").get()
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.findByName("release") ?: signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(project(":neoads"))
    implementation(libs.androidx.core)

    testImplementation(libs.kotlin.test.junit)
}
