package com.taobao.idlefish.y.theme;

import androidx.core.content.ContextCompat;

import com.taobao.idlefish.y.app.GlobalAppContext;
import com.taobao.idlefish.y.R;

/**
 * Created by Stardust on Mar 12, 2017.
 */
public class ThemeColorManagerCompat {

    public static int getColorPrimary() {
        int color = ThemeColorManager.getColorPrimary();
        return color == 0 ? ContextCompat.getColor(GlobalAppContext.get(), R.color.colorPrimary) : color;
    }

}