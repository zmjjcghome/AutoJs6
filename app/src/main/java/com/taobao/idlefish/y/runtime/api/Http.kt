package com.taobao.idlefish.y.runtime.api

import com.taobao.idlefish.y.core.http.MutableOkHttp

/**
 * Created by SuperMonster003 on Jul 7, 2024.
 */
class Http {

    val okhttp = MutableOkHttp()

    fun client() = okhttp.client()

}
