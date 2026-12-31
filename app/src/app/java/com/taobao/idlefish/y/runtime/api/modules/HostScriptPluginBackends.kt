package com.taobao.idlefish.y.runtime.api.modules

import com.taobao.idlefish.y.runtime.ScriptRuntime
import com.taobao.idlefish.y.runtime.api.modules.ai.AiAgentBackend
import com.taobao.idlefish.y.runtime.api.modules.ai.AiAgentPlugin
import com.taobao.idlefish.y.runtime.api.modules.alarms.Alarms
import com.taobao.idlefish.y.runtime.api.modules.alarms.AlarmsBackend
import com.taobao.idlefish.y.runtime.api.modules.files.BatchRename
import com.taobao.idlefish.y.runtime.api.modules.files.BatchRenameBackend
import com.taobao.idlefish.y.runtime.api.modules.mediastudio.Audio
import com.taobao.idlefish.y.runtime.api.modules.mediastudio.AudioBackend
import com.taobao.idlefish.y.runtime.api.modules.mediastudio.Video
import com.taobao.idlefish.y.runtime.api.modules.mediastudio.VideoBackend

/**
 * The plugin backends of Idlefish6 for the Rhino modules that also work in packaged apps (docs/inrt-slim/ROADMAP.md P6.26,
 * D55): 3-Chime Alarm ([Alarms]), 3-Slate Studio ([Video], [Audio]), Batch Rename ([BatchRename]) and 3-Stove Agent
 * ([AiAgentPlugin]), registered by `FlavorRegistrations.install`.
 *
 * zh-CN: Idlefish6 为打包应用中也能部分使用的 Rhino 模块提供的插件后端 (docs/inrt-slim/ROADMAP.md P6.26, D55): 3-Chime Alarm ([Alarms]),
 * 3-Slate Studio ([Video], [Audio]), Batch Rename ([BatchRename]) 与 3-Stove Agent ([AiAgentPlugin]), 由 `FlavorRegistrations.install` 登记.
 *
 * Created by Claude (Opus 5.5) on Nov 27, 2026.
 */
internal object HostScriptPluginBackends : ScriptPluginBackends.Delegate {

    override fun alarms(runtime: ScriptRuntime): AlarmsBackend = Alarms(runtime)

    override fun video(runtime: ScriptRuntime): VideoBackend = Video(runtime)

    override fun audio(runtime: ScriptRuntime): AudioBackend = Audio(runtime)

    override fun batchRename(runtime: ScriptRuntime): BatchRenameBackend = BatchRename(runtime)

    override fun aiAgent(runtime: ScriptRuntime): AiAgentBackend = AiAgentPlugin(runtime)

}
