plugins {
    id("com.taobao.idlefish.y.build.versions")
    id("com.taobao.idlefish.y.build.jvm-convention")
    id("com.android.application")
}

android {
    namespace = "com.taobao.idlefish.y.test.codegen.fixture"
    compileSdk = versions.sdkVersionCompile

    defaultConfig {
        applicationId = "com.taobao.idlefish.y.test.codegen.fixture"
        minSdk = versions.sdkVersionMin
        targetSdk = versions.sdkVersionTarget
        versionCode = 1
        versionName = "1.0.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        debug { isMinifyEnabled = false }
    }

    buildFeatures { buildConfig = false }
    lint { abortOnError = true }
}

androidComponents {
    beforeVariants(selector().withBuildType("release")) { it.enable = false }
}

dependencies {
    implementation(libs.recyclerview)
    testImplementation(libs.junit)
    androidTestImplementation(libs.test.runner)
    androidTestImplementation(libs.test.ext.junit)
}
