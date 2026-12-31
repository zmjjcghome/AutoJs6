package com.taobao.idlefish.y.plugin.opencc.api;

parcelable com.taobao.idlefish.y.plugin.common.api.PluginInfo;

interface IOpenccPlugin {

    com.taobao.idlefish.y.plugin.common.api.PluginInfo getInfo();

    String convert(String text, String conversionType);

    List<String> getSupportedConversionTypes();

    List<String> convertBatch(in List<String> texts, String conversionType);

    String convertChain(String text, in List<String> conversionTypes);
}
