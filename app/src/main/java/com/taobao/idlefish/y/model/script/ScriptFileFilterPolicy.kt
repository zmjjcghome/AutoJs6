package com.taobao.idlefish.y.model.script

import com.taobao.idlefish.y.script.JavaScriptSource
import com.taobao.idlefish.y.script.JvmSourceKind
import com.taobao.idlefish.y.script.LuaScriptSource
import com.taobao.idlefish.y.script.PythonScriptSource
import com.taobao.idlefish.y.util.FileUtils
import java.io.File

/** Keeps script pickers aligned with the engines admitted by the current host build. */
internal object ScriptFileFilterPolicy {

    fun accepts(file: File, pythonEnabled: Boolean): Boolean {
        return file.isDirectory ||
            JavaScriptSource.isJavaScriptFileName(file.name) ||
            JvmSourceKind.fromFileName(file.name) != null ||
            LuaScriptSource.isLuaFileName(file.name) ||
            file.name.endsWith(FileUtils.TYPE.AUTO.extension, ignoreCase = true) ||
            (pythonEnabled && file.name.endsWith(".${PythonScriptSource.EXTENSION}", ignoreCase = true))
    }
}
