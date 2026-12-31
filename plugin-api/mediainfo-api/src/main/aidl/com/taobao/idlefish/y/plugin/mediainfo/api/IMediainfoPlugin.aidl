package com.taobao.idlefish.y.plugin.mediainfo.api;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;

parcelable com.taobao.idlefish.y.plugin.common.api.PluginInfo;

interface IMediainfoPlugin {

    com.taobao.idlefish.y.plugin.common.api.PluginInfo getInfo();

    String inform(in ParcelFileDescriptor mediaFd, String displayName);

    String get(in ParcelFileDescriptor mediaFd, String displayName, String streamKind, int streamNumber, String parameter);

    String snapshot(in ParcelFileDescriptor mediaFd, String displayName, in Bundle options);

    // Append new transactions to preserve the four original transaction IDs.
    String getDetail(in ParcelFileDescriptor mediaFd, String displayName, String streamKind, int streamNumber, String parameter, String infoKind);

    int countGet(in ParcelFileDescriptor mediaFd, String displayName, String streamKind);
}
