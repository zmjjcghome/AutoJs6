package com.taobao.idlefish.y.plugin.python.runtime.fake

import com.taobao.idlefish.y.plugin.protocol.wire.TaggedWireDocument
import com.taobao.idlefish.y.plugin.protocol.wire.TaggedWireLimits
import com.taobao.idlefish.y.plugin.python.runtime.api.PythonRequestId
import com.taobao.idlefish.y.plugin.python.runtime.api.PythonRuntimeContract

/** Recovers the correlation ID without accepting the remainder of a malformed request. */
object FakePythonRequestEnvelope {
    private const val REQUEST_ID_TAG = 1
    private val limits = TaggedWireLimits(
        maxDocumentBytes = PythonRuntimeContract.MAX_METADATA_BYTES,
        maxFieldBytes = 64 * 1024,
        maxFields = 1024,
    )

    fun requireUniqueRequestId(bytes: ByteArray): PythonRequestId = TaggedWireDocument
        .decode(bytes, limits)
        .requireSchema(
            PythonRuntimeContract.SCHEMA_EXECUTION_REQUEST,
            PythonRuntimeContract.SCHEMA_MAJOR,
        )
        .validateKnownCardinality(setOf(REQUEST_ID_TAG))
        .requireBytes(REQUEST_ID_TAG)
        .let(PythonRequestId::fromBytes)
}
