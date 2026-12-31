package com.taobao.idlefish.y.plugin.idlefish4.runtime.api;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Idlefish4RuntimeContractTest {
    @Test
    public void identityIsIndependentFromOtherEngines() {
        assertEquals("idlefish4-runtime", Idlefish4PluginIds.ID);
        assertEquals("idlefish4", Idlefish4PluginIds.ENGINE);
        assertEquals("default", Idlefish4PluginIds.VARIANT_DEFAULT);
        assertEquals("com.taobao.idlefish.y.plugin.idlefish4.RUNTIME", Idlefish4PluginActions.RUNTIME);
        assertEquals("idlefish4-runtime", Idlefish4PluginActions.CATEGORY);
        assertEquals("com.taobao.idlefish.y.plugin.INFO", Idlefish4PluginActions.INFO);
        assertEquals(
                "com.taobao.idlefish.y.plugin.idlefish4.runtime.api.IIdlefish4RuntimePlugin",
                Idlefish4RuntimeContract.BINDER_DESCRIPTOR
        );
        assertEquals("com.taobao.idlefish.y.permission.PLUGIN", Idlefish4RuntimeContract.PLUGIN_PERMISSION);
    }

    @Test
    public void protocolVersionAndLimitsArePositiveAndBounded() {
        assertEquals(1, Idlefish4RuntimeContract.PROTOCOL_VERSION);
        assertTrue(Idlefish4RuntimeContract.REQUIRES_HOST_VERSION > 0L);
        assertTrue(Idlefish4RuntimeContract.MAX_PATH_BYTES > 0);
        assertTrue(Idlefish4RuntimeContract.MAX_ARGUMENTS > 0);
        assertTrue(Idlefish4RuntimeContract.MAX_ARGUMENT_VALUE_BYTES > Idlefish4RuntimeContract.MAX_ARGUMENT_KEY_BYTES);
        assertTrue(Idlefish4RuntimeContract.MAX_TERMINAL_MESSAGE_BYTES <= Idlefish4RuntimeContract.MAX_LOG_CHUNK_BYTES);
        assertTrue(Idlefish4RuntimeContract.MAX_STACK_TRACE_BYTES >= Idlefish4RuntimeContract.MAX_TERMINAL_MESSAGE_BYTES);
        assertTrue(Idlefish4RuntimeContract.MAX_CONCURRENT_EXECUTIONS > 0);
        assertTrue(Idlefish4RuntimeContract.ACCEPT_TIMEOUT_MILLIS > 0L);
        assertTrue(Idlefish4RuntimeContract.CANCEL_CONFIRM_TIMEOUT_MILLIS > 0L);
        assertTrue(Idlefish4RuntimeContract.PENDING_CANCELLATION_TTL_MILLIS >= Idlefish4RuntimeContract.CANCEL_CONFIRM_TIMEOUT_MILLIS);
        assertEquals(1, Idlefish4RuntimeContract.DEFAULT_LOOP_TIMES);
    }

    @Test
    public void sourceTypesEventsAndErrorCodesAreExplicitAndDistinct() {
        assertEquals("javascript", Idlefish4RuntimeContract.SOURCE_TYPE_JAVASCRIPT);
        assertEquals("auto", Idlefish4RuntimeContract.SOURCE_TYPE_AUTO);
        assertEquals("started", Idlefish4RuntimeContract.EVENT_STARTED);
        assertEquals("log", Idlefish4RuntimeContract.EVENT_LOG);
        assertEquals("finished", Idlefish4RuntimeContract.EVENT_FINISHED);

        List<String> errors = Arrays.asList(
                Idlefish4RuntimeContract.ERROR_INVALID_REQUEST,
                Idlefish4RuntimeContract.ERROR_PERMISSION_DENIED,
                Idlefish4RuntimeContract.ERROR_FILE_NOT_FOUND,
                Idlefish4RuntimeContract.ERROR_PROJECT_INVALID,
                Idlefish4RuntimeContract.ERROR_BUSY,
                Idlefish4RuntimeContract.ERROR_RUNTIME_UNAVAILABLE,
                Idlefish4RuntimeContract.ERROR_CANCELLED,
                Idlefish4RuntimeContract.ERROR_SCRIPT_EXCEPTION,
                Idlefish4RuntimeContract.ERROR_INTERNAL
        );
        assertEquals(errors.size(), new HashSet<>(errors).size());
        for (String error : errors) {
            assertTrue(error, error.matches("[A-Z_]+"));
        }

        List<String> permissions = Arrays.asList(
                Idlefish4RuntimeContract.PERMISSION_STORAGE,
                Idlefish4RuntimeContract.PERMISSION_OVERLAY,
                Idlefish4RuntimeContract.PERMISSION_ACCESSIBILITY
        );
        assertEquals(permissions.size(), new HashSet<>(permissions).size());
    }

    @Test
    public void capabilityKeysAreNamespacedAndDistinct() {
        List<String> keys = Arrays.asList(
                Idlefish4PluginCapabilityKeys.CONTRACT_VERSION,
                Idlefish4PluginCapabilityKeys.IDLEFISH4_VERSION_NAME,
                Idlefish4PluginCapabilityKeys.IDLEFISH4_VERSION_CODE,
                Idlefish4PluginCapabilityKeys.IDLEFISH4_COMMIT,
                Idlefish4PluginCapabilityKeys.RHINO_VERSION,
                Idlefish4PluginCapabilityKeys.SOURCE_TRANSPORT,
                Idlefish4PluginCapabilityKeys.EXECUTION_MODEL,
                Idlefish4PluginCapabilityKeys.SUPPORTS_UI_MODE,
                Idlefish4PluginCapabilityKeys.SUPPORTS_AUTO_FILES,
                Idlefish4PluginCapabilityKeys.SUPPORTS_PROJECTS,
                Idlefish4PluginCapabilityKeys.SUPPORTS_CANCELLATION,
                Idlefish4PluginCapabilityKeys.SUPPORTS_STREAMING_LOG
        );
        assertEquals(keys.size(), new HashSet<>(keys).size());
        for (String key : keys) {
            assertTrue(key, key.startsWith("com.taobao.idlefish.y.plugin.idlefish4."));
        }
        assertNotEquals(Idlefish4RuntimeContract.KEY_ERROR_CODE, Idlefish4RuntimeContract.KEY_ERROR_MESSAGE);
        assertEquals("file-path", Idlefish4RuntimeContract.SOURCE_TRANSPORT_FILE_PATH);
        assertEquals("1.7.7.2", Idlefish4RuntimeContract.RHINO_VERSION);
    }
}
