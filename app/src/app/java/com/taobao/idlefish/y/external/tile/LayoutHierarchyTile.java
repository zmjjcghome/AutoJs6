package com.taobao.idlefish.y.external.tile;

import android.content.Context;
import com.taobao.idlefish.y.core.accessibility.Capture;
import com.taobao.idlefish.y.ui.floating.FullScreenFloatyWindow;
import com.taobao.idlefish.y.ui.floating.layoutinspector.LayoutHierarchyFloatyWindow;

public class LayoutHierarchyTile extends LayoutInspectTileService {

    @Override
    protected FullScreenFloatyWindow onCreateWindow(Capture capture, Context context) {
        return new LayoutHierarchyFloatyWindow(capture, context, true) {
            @Override
            public void close() {
                super.close();
                updateTile();
            }
        };
    }
}
