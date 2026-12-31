package com.taobao.idlefish.y.plugin.idlefish4.runtime.api;

import android.os.Bundle;
import com.taobao.idlefish.y.plugin.idlefish4.runtime.api.IIdlefish4RuntimeCallback;

parcelable com.taobao.idlefish.y.plugin.common.api.PluginInfo;

interface IIdlefish4RuntimePlugin {

    com.taobao.idlefish.y.plugin.common.api.PluginInfo getInfo();

    Bundle getRuntimeInfo();

    Bundle runScript(in Bundle request, IIdlefish4RuntimeCallback callback);

    boolean cancelScript(String executionId);

}
