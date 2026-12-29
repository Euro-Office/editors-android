// Typed presentation editor API on top of libeditors
plugins {
    id("com.android.library")
}

android {
    namespace = "lib.editors.slides"
    compileSdk = libs.versions.compileSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.minSdk.get().toInt()
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

dependencies {
    implementation(project(":libeditors"))

    implementation(libs.ktx)
}
