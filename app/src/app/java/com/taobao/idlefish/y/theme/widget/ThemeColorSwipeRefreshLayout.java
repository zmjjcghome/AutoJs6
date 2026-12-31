package com.taobao.idlefish.y.theme.widget;

import android.content.Context;
import android.util.AttributeSet;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.taobao.idlefish.y.theme.ThemeColor;
import com.taobao.idlefish.y.theme.ThemeColorManager;
import com.taobao.idlefish.y.theme.ThemeColorMutable;
import com.taobao.idlefish.y.util.ColorUtils;
import com.taobao.idlefish.y.R;

/**
 * Created by Stardust on Jan 23, 2018.
 */
public class ThemeColorSwipeRefreshLayout extends SwipeRefreshLayout implements ThemeColorMutable {

    public ThemeColorSwipeRefreshLayout(Context context) {
        super(context);
        init();
    }

    public ThemeColorSwipeRefreshLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        ThemeColorManager.add(this);
        setProgressBackgroundColorSchemeResource(R.color.swipe_refresh_background);
    }

    @Override
    public void setThemeColor(ThemeColor themeColor) {
        int backgroundColor = getContext().getColor(R.color.swipe_refresh_background);
        int adjustedColor = ColorUtils.adjustColorForContrast(backgroundColor, themeColor.colorPrimary, 2.3);
        setColorSchemeColors(adjustedColor);
    }

}
