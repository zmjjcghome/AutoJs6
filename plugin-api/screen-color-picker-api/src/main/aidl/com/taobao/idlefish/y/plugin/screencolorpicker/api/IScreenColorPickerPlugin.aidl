package com.taobao.idlefish.y.plugin.screencolorpicker.api;

import android.app.PendingIntent;
parcelable com.taobao.idlefish.y.plugin.common.api.PluginInfo;

/** Version 1 control plane for the Screen Color Picker plugin. */
interface IScreenColorPickerPlugin {

    com.taobao.idlefish.y.plugin.common.api.PluginInfo getInfo();

    int getState();

    PendingIntent getStartPendingIntent();

    boolean stop();
}
