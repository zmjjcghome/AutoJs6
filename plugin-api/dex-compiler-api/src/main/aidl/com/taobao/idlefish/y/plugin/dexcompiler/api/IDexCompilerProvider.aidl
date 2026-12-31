package com.taobao.idlefish.y.plugin.dexcompiler.api;

import android.os.ParcelFileDescriptor;
import com.taobao.idlefish.y.plugin.dexcompiler.api.IDexCompilerCallback;
import com.taobao.idlefish.y.plugin.dexcompiler.api.IDexCompilerSession;

interface IDexCompilerProvider {

    byte[] getCompilerInfo();

    byte[] getCapabilities();

    IDexCompilerSession openSession(
        in byte[] request,
        in ParcelFileDescriptor programFd,
        in ParcelFileDescriptor outputFd,
        IDexCompilerCallback callback
    );
}
