package com.taobao.idlefish.y.theme.dialog;

import android.content.Context;

import androidx.annotation.NonNull;

import com.afollestad.materialdialogs.MaterialDialog;

import com.taobao.idlefish.y.theme.ThemeColor;
import com.taobao.idlefish.y.theme.ThemeColorManager;
import com.taobao.idlefish.y.theme.ThemeColorMutable;

/**
 * Created by Stardust on Mar 5, 2017.
 */
public class ThemeColorMaterialDialogBuilder extends MaterialDialog.Builder implements ThemeColorMutable {
    public ThemeColorMaterialDialogBuilder(@NonNull Context context) {
        super(context);
        ThemeColorManager.add(this);
    }

    @Override
    public void setThemeColor(ThemeColor themeColor) {
        int color = themeColor.colorPrimary;
        positiveColor(color);
        negativeColor(color);
        neutralColor(color);
        positiveColorAutoContrast = true;
        negativeColorAutoContrast = true;
        neutralColorAutoContrast = true;
    }
}
