package com.taobao.idlefish.y.core.plugin.center

import com.taobao.idlefish.y.plugin.screencolorpicker.api.ScreenColorPickerContract
import org.junit.Assert.assertEquals
import org.junit.Test

class PluginCenterScreenColorPickerRegistrationTest {

    @Test
    fun engineResolvesToDedicatedServiceAction() {
        assertEquals(
            ScreenColorPickerContract.SERVICE_ACTION,
            PluginCenterViewModel.serviceActionFromEngine(ScreenColorPickerContract.ENGINE),
        )
        assertEquals(
            ScreenColorPickerContract.SERVICE_ACTION,
            PluginCenterViewModel.serviceActionFromEngine(" SCREEN-COLOR-PICKER "),
        )
    }
}
