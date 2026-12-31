package com.taobao.idlefish.y.plugin.quickjs.runtime.api;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.taobao.idlefish.y.plugin.quickjs.runtime.api.IQuickJsRuntimeCallback;

parcelable com.taobao.idlefish.y.plugin.common.api.PluginInfo;

interface IQuickJsRuntimePlugin {

    com.taobao.idlefish.y.plugin.common.api.PluginInfo getInfo();

    Bundle getRuntimeInfo();

    Bundle runScript(in Bundle request, in ParcelFileDescriptor source, IQuickJsRuntimeCallback callback);

    boolean cancelScript(String executionId);

    Bundle prewarmRuntime();

}
