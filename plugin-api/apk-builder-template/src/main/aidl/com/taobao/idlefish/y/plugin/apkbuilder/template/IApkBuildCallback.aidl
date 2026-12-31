package com.taobao.idlefish.y.plugin.apkbuilder.template;

import com.taobao.idlefish.y.plugin.apkbuilder.template.ApkBuildProgress;
import com.taobao.idlefish.y.plugin.apkbuilder.template.ApkBuildResult;

oneway interface IApkBuildCallback {

    void onStarted(in ApkBuildProgress progress);

    void onProgress(in ApkBuildProgress progress);

    void onCompleted(in ApkBuildResult result);

    void onFailed(in ApkBuildResult result);

    void onCancelled(in ApkBuildResult result);
}
