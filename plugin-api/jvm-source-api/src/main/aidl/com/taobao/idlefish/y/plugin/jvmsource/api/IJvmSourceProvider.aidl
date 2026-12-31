package com.taobao.idlefish.y.plugin.jvmsource.api;

import android.os.ParcelFileDescriptor;
import com.taobao.idlefish.y.plugin.jvmsource.api.IJvmHostBridge;
import com.taobao.idlefish.y.plugin.jvmsource.api.IJvmSourceCallback;
import com.taobao.idlefish.y.plugin.jvmsource.api.IJvmSourceSession;

interface IJvmSourceProvider {

    byte[] getProviderInfo();

    byte[] getCapabilities();

    IJvmSourceSession openSession(
        in byte[] request,
        in ParcelFileDescriptor sourceFd,
        in ParcelFileDescriptor stdoutFd,
        in ParcelFileDescriptor stderrFd,
        IJvmHostBridge hostBridge,
        IJvmSourceCallback callback
    );
}
