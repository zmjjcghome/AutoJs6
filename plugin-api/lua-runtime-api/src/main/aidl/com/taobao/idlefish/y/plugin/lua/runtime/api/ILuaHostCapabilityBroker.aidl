package com.taobao.idlefish.y.plugin.lua.runtime.api;

import android.os.ParcelFileDescriptor;
import com.taobao.idlefish.y.plugin.lua.runtime.api.ILuaHostCapabilityCallback;

oneway interface ILuaHostCapabilityBroker {

    void invoke(
        in byte[] request,
        in ParcelFileDescriptor[] descriptors,
        ILuaHostCapabilityCallback callback
    );
}
