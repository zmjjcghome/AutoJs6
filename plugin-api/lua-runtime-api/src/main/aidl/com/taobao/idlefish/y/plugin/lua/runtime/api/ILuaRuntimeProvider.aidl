package com.taobao.idlefish.y.plugin.lua.runtime.api;

import android.os.ParcelFileDescriptor;
import com.taobao.idlefish.y.plugin.lua.runtime.api.ILuaExecutionCallback;
import com.taobao.idlefish.y.plugin.lua.runtime.api.ILuaExecutionSession;
import com.taobao.idlefish.y.plugin.lua.runtime.api.ILuaHostCapabilityBroker;

interface ILuaRuntimeProvider {

    byte[] getRuntimeInfo();

    ILuaExecutionSession createExecution(
        in byte[] request,
        in ParcelFileDescriptor source,
        ILuaExecutionCallback callback,
        ILuaHostCapabilityBroker hostBroker
    );
}
