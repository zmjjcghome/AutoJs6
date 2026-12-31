package com.taobao.idlefish.y.plugin.pinyin.api;

import android.os.Bundle;

parcelable com.taobao.idlefish.y.plugin.common.api.PluginInfo;

interface IPinyinPlugin {

    com.taobao.idlefish.y.plugin.common.api.PluginInfo getInfo();

    String convert(String text, in Bundle options);

    String simple(String text, boolean enableNumericTone, boolean enableSegment);

    String fromCodePoint(int codePoint);

    String fromPhrase(String phrase);
}
