package com.taobao.idlefish.y.runtime.api

import com.taobao.idlefish.y.runtime.api.modules.ocr.Ocr

class Ocr {

    @JvmField
    @Volatile
    var mode = Ocr.Companion.OcrMode.AUTO

}
