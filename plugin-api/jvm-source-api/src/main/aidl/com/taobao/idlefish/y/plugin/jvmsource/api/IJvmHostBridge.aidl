package com.taobao.idlefish.y.plugin.jvmsource.api;

import com.taobao.idlefish.y.plugin.jvmsource.api.IJvmHostBridgeCallback;

// Synchronous identity barrier: each hop validates the Binder caller PID before forwarding.
interface IJvmHostBridge {

    void dispatch(in byte[] request, IJvmHostBridgeCallback callback);

    void destroy(in byte[] reason);
}
