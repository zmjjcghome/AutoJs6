package com.taobao.idlefish.y.plugin.bun.runtime.api;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.taobao.idlefish.y.plugin.bun.runtime.api.IBunRuntimeCallback;

parcelable com.taobao.idlefish.y.plugin.common.api.PluginInfo;

interface IBunRuntimePlugin {

    com.taobao.idlefish.y.plugin.common.api.PluginInfo getInfo();

    Bundle getRuntimeInfo();

    Bundle runScript(in Bundle request, in ParcelFileDescriptor source, IBunRuntimeCallback callback);

    boolean cancelScript(String executionId);

    Bundle prewarmRuntime();

}
