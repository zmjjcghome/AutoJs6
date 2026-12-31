package com.taobao.idlefish.y.plugin.paddle.ocr.api;

import com.taobao.idlefish.y.plugin.paddle.ocr.api.OcrOptions;
import com.taobao.idlefish.y.plugin.paddle.ocr.api.OcrResult;
import android.os.ParcelFileDescriptor;

parcelable com.taobao.idlefish.y.plugin.common.api.PluginInfo;

interface IOcrPlugin {

    com.taobao.idlefish.y.plugin.common.api.PluginInfo getInfo();

    List<String> recognizeText(in ParcelFileDescriptor imageFd, in OcrOptions options);

    List<OcrResult> detect(in ParcelFileDescriptor imageFd, in OcrOptions options);
}
