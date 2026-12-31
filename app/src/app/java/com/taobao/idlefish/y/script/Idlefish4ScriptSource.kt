package com.taobao.idlefish.y.script

import com.taobao.idlefish.y.pio.PFiles
import com.taobao.idlefish.y.project.ProjectConfig
import com.taobao.idlefish.y.util.FileUtils
import com.taobao.idlefish.y.plugin.idlefish4.runtime.api.Idlefish4RuntimeContract
import java.io.File

/**
 * A script that the user explicitly asked to run with the Idlefish4 Runtime plugin ("Run with
 * Idlefish4"). It carries the absolute file path, the Idlefish4 source type and, for project
 * folders, the project directory; the plugin reads the file itself (roadmap D4).
 *
 * zh-CN: 用户通过 "使用 Idlefish4 运行" 显式交给 Idlefish4 Runtime 插件执行的脚本. 持有绝对路径,
 * Idlefish4 源类型以及项目文件夹 (如有); 文件由插件自行读取 (roadmap D4).
 */
class Idlefish4ScriptSource private constructor(
    val file: File,
    val sourceType: String,
    val projectDirectory: File?,
) : ScriptSource(PFiles.getNameWithoutExtension(file.path), PFiles.getExtension(file.name).lowercase()) {

    override val engineName: String
        get() = ENGINE

    val workingDirectory: String
        get() = projectDirectory?.path ?: file.parent ?: file.path

    override fun toString(): String = file.path

    companion object {
        const val ENGINE = "idlefish4"

        @JvmStatic
        fun isEligibleFile(file: File): Boolean = file.isFile && (
            JavaScriptSource.isJavaScriptFileName(file.name) || AutoFileSource.isAutoFileName(file.name)
            )

        @JvmStatic
        fun isEligibleProject(directory: File): Boolean = directory.isDirectory && ProjectConfig.isProject(directory)

        @JvmStatic
        fun forFile(file: File): Idlefish4ScriptSource {
            val normalized = file.absoluteFile
            val sourceType = if (AutoFileSource.isAutoFileName(normalized.name)) {
                Idlefish4RuntimeContract.SOURCE_TYPE_AUTO
            } else {
                Idlefish4RuntimeContract.SOURCE_TYPE_JAVASCRIPT
            }
            return Idlefish4ScriptSource(normalized, sourceType, projectDirectory = null)
        }

        /**
         * Resolves the `main` entry of `project.json` like Idlefish4's `ProjectLauncher` does.
         * Returns null when the project has no usable main script.
         */
        @JvmStatic
        fun forProject(directory: File): Idlefish4ScriptSource? {
            val config = ProjectConfig.fromProjectDir(directory.absolutePath) ?: return null
            return resolveProjectMain(directory, config.mainScriptFileName)
        }

        /** Pure part of [forProject]: maps the `main` entry of `project.json` to a source, or null when unusable. */
        @JvmStatic
        fun resolveProjectMain(directory: File, mainScriptFileName: String?): Idlefish4ScriptSource? {
            val normalized = directory.absoluteFile
            val mainName = mainScriptFileName?.takeIf { it.isNotBlank() } ?: return null
            val main = File(normalized, mainName)
            if (!main.isFile) return null
            return Idlefish4ScriptSource(main, Idlefish4RuntimeContract.SOURCE_TYPE_JAVASCRIPT, projectDirectory = normalized)
        }

        @JvmStatic
        fun isIdlefish4FileType(type: FileUtils.TYPE): Boolean =
            type == FileUtils.TYPE.JAVASCRIPT || type == FileUtils.TYPE.AUTO
    }
}
