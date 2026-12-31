@file:Suppress("unused")

package com.taobao.idlefish.y.build

import org.gradle.api.Plugin
import org.gradle.api.Project

/**
 * A Gradle plugin that provides properties helpers.
 *
 * zh-CN: Gradle properties 辅助工具.
 *
 * - `id`: "com.taobao.idlefish.y.build.properties"
 * - `implementationClass`: "com.taobao.idlefish.y.build.PropertiesPlugin"
 * - `displayName`: "Idlefish6 Properties Plugin"
 * - `description`: "Provides properties helpers."
 *
 * Apply this plugin to your Android module's `build.gradle.kts`:
 *
 * zh-CN: 在 Android 模块的 `build.gradle.kts` 中应用此插件:<br>
 *
 * ```kts
 * plugins {
 *     id("com.taobao.idlefish.y.build.properties")
 * }
 *
 * props["MIN_SDK"]
 * props["COMPILE_SDK"]
 * props["TARGET_SDK"]
 *
 * props["PADDLE_OCR/NDK"]
 * props["PADDLE_OCR/CMAKE"]
 * props["PADDLE_OCR/OPENCV"]
 * ```
 */
class PropertiesPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        project.extensions.add("props", Utils.newProperties(project))
    }
}
