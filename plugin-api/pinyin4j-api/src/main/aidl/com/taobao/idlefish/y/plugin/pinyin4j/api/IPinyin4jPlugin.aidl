package com.taobao.idlefish.y.plugin.pinyin4j.api;

import android.os.Bundle;

parcelable com.taobao.idlefish.y.plugin.common.api.PluginInfo;

interface IPinyin4jPlugin {

    com.taobao.idlefish.y.plugin.common.api.PluginInfo getInfo();

    String of(String text, in Bundle options);

    String asTone(String text);

    String readings(String text, in Bundle options);
}
