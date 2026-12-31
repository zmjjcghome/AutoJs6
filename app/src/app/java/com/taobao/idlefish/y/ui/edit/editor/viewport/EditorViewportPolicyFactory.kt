package com.taobao.idlefish.y.ui.edit.editor.viewport

import android.view.View
import com.taobao.idlefish.y.ui.edit.editor.engine.EditorEngineType
import com.taobao.idlefish.y.ui.edit.editor.engine.ScriptEditorEngine

object EditorViewportPolicyFactory {

    fun create(editor: ScriptEditorEngine, hostView: View): EditorViewportPolicy {
        return when (editor.engineType) {
            EditorEngineType.NATIVE -> NativeEditorViewportPolicy(editor, hostView)
            EditorEngineType.ACE -> AceEditorViewportPolicy(editor)
        }
    }
}
