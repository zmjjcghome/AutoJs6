package com.taobao.idlefish.y.plugin.bun.runtime.api;

public final class BunPluginCapabilityKeys {
    public static final String CONTRACT_VERSION = "com.taobao.idlefish.y.plugin.bun.CONTRACT_VERSION";
    public static final String RUNTIME_VERSION = "com.taobao.idlefish.y.plugin.bun.RUNTIME_VERSION";
    public static final String RUNTIME_REVISION = "com.taobao.idlefish.y.plugin.bun.RUNTIME_REVISION";
    public static final String SOURCE_TRANSPORT = "com.taobao.idlefish.y.plugin.bun.SOURCE_TRANSPORT";
    public static final String EXECUTION_MODEL = "com.taobao.idlefish.y.plugin.bun.EXECUTION_MODEL";
    public static final String SUPPORTS_TYPESCRIPT = "com.taobao.idlefish.y.plugin.bun.SUPPORTS_TYPESCRIPT";
    public static final String SUPPORTS_CANCELLATION = "com.taobao.idlefish.y.plugin.bun.SUPPORTS_CANCELLATION";
    public static final String SUPPORTS_STREAMING_OUTPUT = "com.taobao.idlefish.y.plugin.bun.SUPPORTS_STREAMING_OUTPUT";
    public static final String SUPPORTS_WORKSPACE_ARCHIVE = "com.taobao.idlefish.y.plugin.bun.SUPPORTS_WORKSPACE_ARCHIVE";
    public static final String SUPPORTS_HOST_INFO = "com.taobao.idlefish.y.plugin.bun.SUPPORTS_HOST_INFO";
    public static final String SUPPORTS_HOST_CAPABILITY_BRIDGE = "com.taobao.idlefish.y.plugin.bun.SUPPORTS_HOST_CAPABILITY_BRIDGE";
    /** Int: the most granted capability IDs one request may carry (BunRuntimeContract.MAX_HOST_CAPABILITY_COUNT of the plugin's contract). */
    public static final String MAX_HOST_CAPABILITY_COUNT = "com.taobao.idlefish.y.plugin.bun.MAX_HOST_CAPABILITY_COUNT";

    private BunPluginCapabilityKeys() {
    }
}
