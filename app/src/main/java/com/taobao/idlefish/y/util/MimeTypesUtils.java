package com.taobao.idlefish.y.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.taobao.idlefish.y.annotation.ReservedForCompatibility;
import com.taobao.idlefish.y.runtime.api.Mime;

/**
 * Created by Stardust on Feb 12, 2018.
 * Modified by SuperMonster003 as of Apr 11, 2024.
 */
@ReservedForCompatibility
public class MimeTypesUtils {

    @Nullable
    @ReservedForCompatibility
    public static String fromFile(String path) {
        return Mime.fromFile(path);
    }

    @NonNull
    @ReservedForCompatibility
    public static String fromFileOr(String path, @Nullable String defaultType) {
        return Mime.fromFileOr(path, defaultType);
    }

}
