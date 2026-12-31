package com.taobao.idlefish.y.core.plugin.idlefish4

import android.os.Bundle
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import com.taobao.idlefish.y.core.plugin.AidlPluginHost
import com.taobao.idlefish.y.core.plugin.FakeRemote
import com.taobao.idlefish.y.core.plugin.allocate
import com.taobao.idlefish.y.core.plugin.registeredLease
import com.taobao.idlefish.y.plugin.idlefish4.runtime.api.IIdlefish4RuntimePlugin
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * An Idlefish4 admission that answers after the admission deadline (docs/memory/ROADMAP.md appendix C Q59): the engine waits on
 * the script thread in a plain `runBlocking`, gives up with a timeout, and the late admission is cancelled in the runtime over
 * the Binder of its own dedicated binding before that binding is released.
 * zh-CN: 受理截止时间之后才应答的 Idlefish4 受理 (docs/memory/ROADMAP.md 附录 C Q59): 引擎在脚本线程上以普通 `runBlocking` 等待, 超时后放弃,
 * 迟到的受理经其专用绑定的 Binder 在运行时中取消, 随后释放该绑定.
 */
class Idlefish4LateAdmissionTest {

    @Test
    fun anAdmissionAnsweringAfterTheDeadlineIsCancelledInTheRuntimeAndReleasesTheBinding() {
        val runtime = FakeRemote()
        val plugin = runtime.remote(IIdlefish4RuntimePlugin::class.java)
        val lease = registeredLease()
        val admission = Idlefish4RuntimePluginClient.Admission(allocate(Bundle::class.java), FakeRemote(localInterface = { plugin }).binder)

        val failure = runCatching {
            runBlocking {
                AidlPluginHost.withTimeoutAbandoningLate(
                    DEADLINE_MS,
                    { late: Idlefish4RuntimePluginClient.Admission -> late.abandon(EXECUTION_ID) },
                ) {
                    delay(1)
                    Thread.sleep(LATE_MS)
                    AidlPluginHost.LeasedCall(admission, lease)
                }
            }
        }.exceptionOrNull()

        assertTrue(failure is TimeoutCancellationException)
        assertEquals(listOf("cancelScript($EXECUTION_ID)"), runtime.calls)
        assertTrue(lease.isClosed)
    }

    private companion object {
        const val EXECUTION_ID = "execution-1"
        const val DEADLINE_MS = 100L
        const val LATE_MS = 400L
    }
}
