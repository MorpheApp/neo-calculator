plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "app.morphe.neoads"
    compileSdk = 37
    resourcePrefix = "neoads_"

    defaultConfig {
        minSdk = 26
        consumerProguardFiles("consumer-rules.pro")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(libs.androidx.core)
}
