package com.taobao.idlefish.y.plugin.ai.provider.fake

/** Ensures an accepted terminal transition always releases its session resources. */
object FakeTerminalFinalizer {
    fun run(cleanup: () -> Unit, publish: () -> Unit) {
        try {
            publish()
        } finally {
            cleanup()
        }
    }
}
