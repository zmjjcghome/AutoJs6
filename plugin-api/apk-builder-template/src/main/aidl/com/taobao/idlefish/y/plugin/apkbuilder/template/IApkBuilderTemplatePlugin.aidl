package com.taobao.idlefish.y.plugin.apkbuilder.template;

import com.taobao.idlefish.y.plugin.apkbuilder.template.ApkBuilderTemplateInfo;
import com.taobao.idlefish.y.plugin.apkbuilder.template.ApkBuilderTemplateRequest;
import com.taobao.idlefish.y.plugin.apkbuilder.template.ApkBuilderTemplateResult;
import com.taobao.idlefish.y.plugin.apkbuilder.template.ApkBuildRequest;
import com.taobao.idlefish.y.plugin.apkbuilder.template.ApkKeyStoreRequest;
import com.taobao.idlefish.y.plugin.apkbuilder.template.ApkKeyStoreResult;
import com.taobao.idlefish.y.plugin.apkbuilder.template.IApkBuildCallback;
import com.taobao.idlefish.y.plugin.apkbuilder.template.IApkBuildSession;

parcelable com.taobao.idlefish.y.plugin.common.api.PluginInfo;

interface IApkBuilderTemplatePlugin {

    com.taobao.idlefish.y.plugin.common.api.PluginInfo getInfo();

    ApkBuilderTemplateInfo getTemplateInfo();

    ApkBuilderTemplateResult openTemplate(in ApkBuilderTemplateRequest request);

    IApkBuildSession openBuildSession(in ApkBuildRequest request, IApkBuildCallback callback);

    ApkKeyStoreResult manageKeyStore(in ApkKeyStoreRequest request);
}
