package com.taobao.idlefish.y.ui.main.task

import com.taobao.idlefish.y.script.AutoFileSource
import com.taobao.idlefish.y.script.JavaScriptSource
import com.taobao.idlefish.y.timing.IntentTask
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class BunPendingTaskRoutingTest {

    @get:Rule
    val temporaryFolder = TemporaryFolder()

    @Test
    fun missingPendingTaskUsesTheBunMarkerAsItsFailClosedFallback() {
        val script = temporaryFolder.root.resolve("missing.bun.ts")
        val task = Task.PendingTask(null, IntentTask().apply { scriptPath = script.path })

        assertEquals(JavaScriptSource.ENGINE_BUN, task.engineName)
    }

    @Test
    fun fallbackKeepsBunNodeRhinoAndAutoRoutesDistinct() {
        assertEquals(
            JavaScriptSource.ENGINE_BUN,
            Task.PendingTask.resolveFallbackEngineName("worker.BUN.JS", null, null),
        )
        assertEquals(
            JavaScriptSource.ENGINE_BUN,
            Task.PendingTask.resolveFallbackEngineName("worker.bun.tsx", null, null),
        )
        assertEquals(
            JavaScriptSource.ENGINE_NODEJS,
            Task.PendingTask.resolveFallbackEngineName("worker.node.js", null, null),
        )
        assertEquals(
            JavaScriptSource.ENGINE,
            Task.PendingTask.resolveFallbackEngineName("worker.js", null, null),
        )
        assertEquals(
            AutoFileSource.ENGINE,
            Task.PendingTask.resolveFallbackEngineName("worker.auto", null, null),
        )
    }
}
