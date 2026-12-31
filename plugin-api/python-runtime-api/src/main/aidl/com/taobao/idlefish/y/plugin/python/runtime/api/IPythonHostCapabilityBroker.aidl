package com.taobao.idlefish.y.plugin.python.runtime.api;

interface IPythonHostCapabilityBroker {

    byte[] dispatch(in byte[] request);
}
