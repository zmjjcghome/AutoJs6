@file:Suppress("unused")

package com.taobao.idlefish.y.build

import org.gradle.api.Plugin
import org.gradle.api.Project

/**
 * A Gradle plugin that provides signing functionality.
 *
 * zh-CN: Gradle 签名功能插件.
 *
 * - `id`: "com.taobao.idlefish.y.build.signs"
 * - `implementationClass`: "com.taobao.idlefish.y.build.SignsPlugin"
 * - `displayName`: "Idlefish6 Signs Plugin"
 * - `description`: "Provides signing helpers."
 *
 * Apply this plugin to your Android module's `build.gradle.kts`:
 *
 * zh-CN: 在 Android 模块的 `build.gradle.kts` 中应用此插件:<br>
 *
 * ```kts
 * plugins {
 *     id("com.taobao.idlefish.y.build.signs")
 * }
 *
 * android {
 *   signingConfigs {
 *     if (signs.isValid) {
 *       create(buildTypeRelease) {
 *         storeFile = signs.properties["storeFile"]?.let { file(it as String) }
 *         keyPassword = signs.properties["keyPassword"] as String
 *         keyAlias = signs.properties["keyAlias"] as String
 *         storePassword = signs.properties["storePassword"] as String
 *       }
 *     }
 *   }
 * }
 * ```
 */
class SignsPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        project.extensions.add("signs", Utils.newSigns(project))
    }
}
