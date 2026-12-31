package com.taobao.idlefish.y.inrt.idlefish

import android.content.Context
import com.taobao.idlefish.y.engine.LoopBasedJavaScriptEngine
import com.taobao.idlefish.y.engine.encryption.ScriptEncryption
import com.taobao.idlefish.y.pio.PFiles
import com.taobao.idlefish.y.script.EncryptedScriptFileHeader
import com.taobao.idlefish.y.script.EncryptedScriptFileHeader.BLOCK_SIZE
import com.taobao.idlefish.y.script.JavaScriptFileSource
import com.taobao.idlefish.y.script.ScriptSource
import com.taobao.idlefish.y.script.StringScriptSource

class LoopBasedJavaScriptEngineWithDecryption(context: Context) : LoopBasedJavaScriptEngine(context) {

    override fun execute(source: ScriptSource?, callback: ExecuteCallback?) {
        if (source is JavaScriptFileSource) {
            try {
                val file = source.file
                val bytes = PFiles.readBytes(file.path)
                if (EncryptedScriptFileHeader.isValidFile(bytes)) {
                    super.execute(StringScriptSource(file.name, String(ScriptEncryption.decrypt(bytes, BLOCK_SIZE))), callback)
                } else {
                    super.execute(source, callback)
                }
            } catch (e: Throwable) {
                e.printStackTrace()
            }
        } else {
            super.execute(source, callback)
        }
    }

}