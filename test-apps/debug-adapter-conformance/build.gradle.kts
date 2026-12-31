plugins {
    id("com.taobao.idlefish.y.build.versions")
    id("com.taobao.idlefish.y.build.jvm-convention")
    id("com.android.application")
}

android {
    namespace = "com.taobao.idlefish.y.plugin.debug.adapter.fake"
    compileSdk = versions.sdkVersionCompile

    defaultConfig {
        applicationId = "com.taobao.idlefish.y.plugin.debug.adapter.fake"
        minSdk = versions.sdkVersionMin
        targetSdk = versions.sdkVersionTarget
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        debug {
            isMinifyEnabled = false
        }
    }

    buildFeatures {
        buildConfig = false
    }

    packaging {
        jniLibs.useLegacyPackaging = false
    }

    lint {
        abortOnError = false
    }
}

androidComponents {
    beforeVariants(selector().withBuildType("release")) { variantBuilder ->
        variantBuilder.enable = false
    }
}

dependencies {
    implementation(project(":plugin-api:debug-adapter-api"))
    testImplementation(libs.junit)
}
