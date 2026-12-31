plugins {
    id("com.taobao.idlefish.y.build.versions")
    id("com.taobao.idlefish.y.build.jvm-convention")
    id("com.android.application")
}

android {
    namespace = "com.taobao.idlefish.y.plugin.ai.provider.fake"
    compileSdk = versions.sdkVersionCompile

    defaultConfig {
        applicationId = "com.taobao.idlefish.y.plugin.ai.provider.fake"
        minSdk = versions.sdkVersionMin
        targetSdk = versions.sdkVersionTarget
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }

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
    beforeVariants(selector().withBuildType("release")) { variant ->
        variant.enable = false
    }
}

dependencies {
    implementation(project(":plugin-api:ai-common-api"))
    implementation(project(":plugin-api:ai-provider-api"))

    testImplementation(libs.junit)
}
