import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl` /* kotlin("jvm") */
    `java-gradle-plugin`
}

repositories {
    mavenCentral()
    google()
}

dependencies {
    implementation(gradleApi())

    implementation(libs.apache.commons.compress)
    implementation(libs.tukaani.xz)

    // @Hint by JetBrains AI Assistant (Claude Opus 5) on Aug 18, 2026.
    //  ! "compileOnly" is mandatory here: convention plugins only need the Android DSL types at
    //  ! compile time, while at runtime the AGP instance loaded by the consuming module must be
    //  ! reused. Bundling a second AGP copy would place the same classes in a different classloader
    //  ! and break the DSL configuration with a ClassCastException.
    //  ! zh-CN: 此处必须使用 "compileOnly": 约定插件仅在编译期需要 Android DSL 类型, 运行时则须复用
    //  ! 消费方模块所加载的那份 AGP 实例. 若打包第二份 AGP, 相同的类将处于不同的类加载器中,
    //  ! 导致配置 DSL 时抛出 ClassCastException.
    compileOnly("com.android.tools.build:gradle:${System.getProperty("gradle.agp.version")}")
}

gradlePlugin {
    plugins {
        register("utils") {
            id = "com.taobao.idlefish.y.build.utils"
            implementationClass = "com.taobao.idlefish.y.build.UtilsPlugin"
            displayName = "Idlefish6 Build Utils Plugin"
            description = "Provides utilities for downloading, extracting archives, and version helpers."
        }
        register("versions") {
            id = "com.taobao.idlefish.y.build.versions"
            implementationClass = "com.taobao.idlefish.y.build.VersionsPlugin"
            displayName = "Idlefish6 Versions Plugin"
            description = "Provides version helpers."
        }
        register("signs") {
            id = "com.taobao.idlefish.y.build.signs"
            implementationClass = "com.taobao.idlefish.y.build.SignsPlugin"
            displayName = "Idlefish6 Signs Plugin"
            description = "Provides signing helpers."
        }
        register("properties") {
            id = "com.taobao.idlefish.y.build.properties"
            implementationClass = "com.taobao.idlefish.y.build.PropertiesPlugin"
            displayName = "Idlefish6 Properties Plugin"
            description = "Provides properties helpers."
        }
        register("jvmConvention") {
            id = "com.taobao.idlefish.y.build.jvm-convention"
            implementationClass = "com.taobao.idlefish.y.build.JvmConventionPlugin"
            displayName = "Idlefish6 JVM Convention Plugin"
            description = "Configures Java/Kotlin targets for Android modules using central Versions."
        }
        register("localAarRegisterConvention") {
            id = "com.taobao.idlefish.y.build.local-arr-register-convention"
            implementationClass = "com.taobao.idlefish.y.build.LocalAarRegisterConventionPlugin"
            displayName = "Idlefish6 Local AAR Register Convention Plugin"
            description = "Provides local AAR register helpers."
        }
    }
}

System.getProperty("gradle.java.version.select").toInt().let { jdk ->
    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(jdk))
        }
    }
    kotlin {
        jvmToolchain(jdk)
    }
}

System.getProperty("gradle.jvm.target.effective").let { jvm ->
    java {
        sourceCompatibility = JavaVersion.toVersion(jvm)
        targetCompatibility = JavaVersion.toVersion(jvm)
    }
    kotlin {
        compilerOptions {
            jvmTarget.set(JvmTarget.fromTarget(jvm))
        }
    }
}
