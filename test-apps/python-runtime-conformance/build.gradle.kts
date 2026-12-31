plugins {
    id("com.taobao.idlefish.y.build.versions")
    id("com.taobao.idlefish.y.build.jvm-convention")
    id("com.android.application")
}

android {
    namespace = "com.taobao.idlefish.y.plugin.python.runtime.fake"
    compileSdk = versions.sdkVersionCompile

    defaultConfig {
        applicationId = "com.taobao.idlefish.y.plugin.python.runtime.fake"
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

    lint {
        abortOnError = true
        warningsAsErrors = true
    }
}

androidComponents {
    beforeVariants(selector().withBuildType("release")) { variant ->
        variant.enable = false
    }
}

dependencies {
    implementation(project(":plugin-api:python-runtime-api"))
    implementation(project(":plugin-api:protocol-wire-api"))

    testImplementation(libs.junit)
}
