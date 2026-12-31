package com.taobao.idlefish.y.plugin.mlkit.barcode.api;

import com.taobao.idlefish.y.plugin.mlkit.barcode.api.BarcodeOptions;
import com.taobao.idlefish.y.plugin.mlkit.barcode.api.BarcodeResult;
import android.os.ParcelFileDescriptor;

parcelable com.taobao.idlefish.y.plugin.common.api.PluginInfo;

interface IBarcodePlugin {

    com.taobao.idlefish.y.plugin.common.api.PluginInfo getInfo();

    List<BarcodeResult> detect(in ParcelFileDescriptor imageFd, in BarcodeOptions options);
}
