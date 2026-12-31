package com.taobao.idlefish.y.plugin.dexcompiler.fake

import com.taobao.idlefish.y.plugin.dexcompiler.api.DexCompilerErrorCode
import com.taobao.idlefish.y.plugin.dexcompiler.api.DexCompilerFailurePhase

class FakeDexCompileFailure(
    val code: DexCompilerErrorCode,
    val phase: DexCompilerFailurePhase,
    message: String,
    cause: Throwable? = null,
) : IllegalArgumentException(message, cause)
