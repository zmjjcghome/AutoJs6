plugins {
    id("com.taobao.idlefish.y.build.versions")
    id("com.taobao.idlefish.y.build.jvm-convention")
    id("com.android.library")
}

android {
    namespace = "com.taobao.idlefish.y.plugin.ai.common.api"

    compileSdk = versions.sdkVersionCompile

    defaultConfig {
        minSdk = versions.sdkVersionMin
        consumerProguardFiles("consumer-rules.pro")
    }

    lint {
        targetSdk = versions.sdkVersionTarget
        abortOnError = false
    }

    buildFeatures {
        buildConfig = false
    }
}

dependencies {
    api(project(":plugin-api:protocol-wire-api"))

    testImplementation(libs.junit)
}
