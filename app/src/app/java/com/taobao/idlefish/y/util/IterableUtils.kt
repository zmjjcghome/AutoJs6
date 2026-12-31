package com.taobao.idlefish.y.util

import com.taobao.idlefish.y.util.StringUtils.looseKey

object IterableUtils {

    @JvmStatic
    fun Iterable<String>.containsLoosely(value: String): Boolean {
        val key = value.looseKey()
        return any { it.looseKey() == key }
    }

}