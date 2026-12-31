package com.taobao.idlefish.y.runtime.api.modules.sqlite

import com.taobao.idlefish.y.annotation.RhinoRuntimeFunctionInterface
import com.taobao.idlefish.y.core.database.Database
import com.taobao.idlefish.y.core.database.Database.DatabaseCallback
import com.taobao.idlefish.y.rhino.ArgumentGuards
import com.taobao.idlefish.y.rhino.extension.AnyExtensions.isJsNullish
import com.taobao.idlefish.y.rhino.extension.AnyExtensions.jsBrief
import com.taobao.idlefish.y.rhino.extension.AnyExtensions.jsSanitize
import com.taobao.idlefish.y.rhino.extension.AnyExtensions.jsTryToJava
import com.taobao.idlefish.y.rhino.extension.ScriptableObjectExtensions.inquire
import com.taobao.idlefish.y.runtime.ScriptRuntime
import com.taobao.idlefish.y.runtime.api.SQLite.Companion.DEFAULT_READ_ONLY
import com.taobao.idlefish.y.runtime.api.SQLite.Companion.DEFAULT_VERSION
import com.taobao.idlefish.y.util.RhinoUtils.coerceBoolean
import com.taobao.idlefish.y.util.RhinoUtils.coerceIntNumber
import com.taobao.idlefish.y.util.RhinoUtils.coerceString
import com.taobao.idlefish.y.util.RhinoUtils.newNativeObject
import org.mozilla.javascript.NativeObject

class SQLite(private val scriptRuntime: ScriptRuntime) : ArgumentGuards() {

    fun invoke(vararg args: Any?): Database = ensureArgumentsLengthInRange(args, 1..3) { argList ->
        open(scriptRuntime, argList)
    }

    companion object : ArgumentGuards() {

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun open(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Database = ensureArgumentsLengthInRange(args, 1..3) { argList ->
            val (databaseFilePath, options, callback) = argList

            val filePath = coerceString(databaseFilePath, "")
            require(filePath.isNotEmpty()) { "Argument databaseFilePath of sqlite.open() must not be empty" }

            val niceOptions = if (options.isJsNullish()) newNativeObject(scriptRuntime.topLevelScope) else options
            require(niceOptions is NativeObject) { "Argument \"options\" ${options.jsBrief()} for sqlite.open() must be a JavaScript Object" }

            val niceCallback = callback.jsSanitize()?.jsTryToJava<DatabaseCallback>()
            require(niceCallback is DatabaseCallback?) { "Argument \"callback\" ${callback.jsBrief()} for sqlite.open() must be a DatabaseCallback" }

            scriptRuntime.sqlite.open(
                databaseFilePath = filePath,
                version = niceOptions.inquire("version", ::coerceIntNumber, DEFAULT_VERSION),
                readOnly = niceOptions.inquire("readOnly", ::coerceBoolean, DEFAULT_READ_ONLY),
                callback = niceCallback,
            )
        }

    }

}
