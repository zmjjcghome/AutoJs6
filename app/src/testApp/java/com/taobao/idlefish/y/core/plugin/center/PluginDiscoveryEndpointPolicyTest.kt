package com.taobao.idlefish.y.core.plugin.center

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PluginDiscoveryEndpointPolicyTest {

    @Test
    fun commonInfoEndpointWinsRegardlessOfDeclarationOrder() {
        assertNull(
            PluginDiscoveryEndpointPolicy.selectAction(
                listOf("com.taobao.idlefish.y.plugin.OCR", null, "com.taobao.idlefish.y.plugin.BARCODE"),
            ),
        )
    }

    @Test
    fun specializedEndpointOrderIsStableWhenCommonInfoIsAbsent() {
        assertEquals(
            "com.taobao.idlefish.y.plugin.OCR",
            PluginDiscoveryEndpointPolicy.selectAction(
                listOf("com.taobao.idlefish.y.plugin.OCR", "com.taobao.idlefish.y.plugin.BARCODE"),
            ),
        )
    }
}
