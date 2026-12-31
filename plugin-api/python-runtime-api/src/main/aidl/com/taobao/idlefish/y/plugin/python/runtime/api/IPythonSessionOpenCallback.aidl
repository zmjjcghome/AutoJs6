package com.taobao.idlefish.y.plugin.python.runtime.api;

import com.taobao.idlefish.y.plugin.python.runtime.api.IPythonExecutionSession;

oneway interface IPythonSessionOpenCallback {

    void onOpened(IPythonExecutionSession session);

    void onRejected(in byte[] error);
}
