// Presentation editor UI
plugins {
    id("com.android.library")
}

android {
    namespace = "lib.editors.gslides"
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
    implementation(project(":libtoolkit"))
    implementation(project(":libgeditors"))
    implementation(project(":libslides"))
    implementation(project(":libresources"))

    implementation(libs.ktx)
    implementation(libs.appcompat)
}
