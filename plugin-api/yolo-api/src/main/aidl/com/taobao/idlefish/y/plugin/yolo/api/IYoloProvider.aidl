package com.taobao.idlefish.y.plugin.yolo.api;

import android.os.ParcelFileDescriptor;
import com.taobao.idlefish.y.plugin.yolo.api.IYoloCallback;
import com.taobao.idlefish.y.plugin.yolo.api.IYoloSession;

interface IYoloProvider {

    byte[] getProviderInfo();

    byte[] getCapabilities();

    IYoloSession openSession(
        in byte[] request,
        in ParcelFileDescriptor[] modelDescriptors,
        IYoloCallback callback
    );
}
