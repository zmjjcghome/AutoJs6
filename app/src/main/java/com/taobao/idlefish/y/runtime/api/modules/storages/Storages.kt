package com.taobao.idlefish.y.runtime.api.modules.storages

import android.content.Context.MODE_PRIVATE
import com.taobao.idlefish.y.annotation.RhinoFunctionBody
import com.taobao.idlefish.y.annotation.RhinoSingletonFunctionInterface
import com.taobao.idlefish.y.app.GlobalAppContext
import com.taobao.idlefish.y.core.storage.LocalStorage
import com.taobao.idlefish.y.rhino.ArgumentGuards
import com.taobao.idlefish.y.rhino.extension.AnyExtensions.isJsNullish
import com.taobao.idlefish.y.rhino.extension.IterableExtensions.toNativeArray
import com.taobao.idlefish.y.runtime.exception.WrappedIllegalArgumentException
import org.mozilla.javascript.Context
import org.mozilla.javascript.NativeArray

object Storages : ArgumentGuards() {

    @JvmStatic
    @RhinoSingletonFunctionInterface
    fun create(args: Array<out Any?>): StorageNativeObject = ensureArgumentsOnlyOne(args) {
        createRhino(it)
    }

    @JvmStatic
    @RhinoFunctionBody
    fun createRhino(name: Any?): StorageNativeObject = when {
        name.isJsNullish() -> throw WrappedIllegalArgumentException("Argument for storages.create cannot be nullish")
        else -> StorageNativeObject(Context.toString(name))
    }

    @JvmStatic
    @RhinoSingletonFunctionInterface
    fun remove(args: Array<out Any?>) = ensureArgumentsOnlyOne(args) {
        removeRhino(it)
    }

    @JvmStatic
    @RhinoFunctionBody
    fun removeRhino(name: Any?) = when {
        name.isJsNullish() -> throw WrappedIllegalArgumentException("Argument for storages.remove cannot be nullish")
        else -> LocalStorage.NAME_PREFIX + Context.toString(name)
    }.let { GlobalAppContext.get().getSharedPreferences(it, MODE_PRIVATE).edit().clear().apply() }

    @JvmStatic
    @RhinoSingletonFunctionInterface
    fun removeSync(args: Array<out Any?>) = ensureArgumentsOnlyOne(args) {
        removeSyncRhino(it)
    }

    @JvmStatic
    @RhinoFunctionBody
    fun removeSyncRhino(name: Any?) = when {
        name.isJsNullish() -> throw WrappedIllegalArgumentException("Argument for storages.remove cannot be nullish")
        else -> LocalStorage.NAME_PREFIX + Context.toString(name)
    }.let { GlobalAppContext.get().getSharedPreferences(it, MODE_PRIVATE).edit().clear().commit() }

    @JvmStatic
    @RhinoSingletonFunctionInterface
    fun all(args: Array<out Any?>): NativeArray = ensureArgumentsIsEmpty(args) {
        LocalStorage.getAllStorages().toNativeArray()
    }

    @JvmStatic
    @RhinoSingletonFunctionInterface
    fun names(args: Array<out Any?>): NativeArray = ensureArgumentsIsEmpty(args) {
        LocalStorage.getAllStorageNames().toNativeArray()
    }

}