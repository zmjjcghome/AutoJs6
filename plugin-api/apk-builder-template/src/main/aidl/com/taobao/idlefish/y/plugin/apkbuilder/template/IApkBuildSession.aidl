package com.taobao.idlefish.y.plugin.apkbuilder.template;

import com.taobao.idlefish.y.plugin.apkbuilder.template.ApkBuildProgress;

interface IApkBuildSession {

    void start();

    void cancel();

    void close();

    ApkBuildProgress getProgress();
}
