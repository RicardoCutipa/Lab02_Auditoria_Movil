package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
/* loaded from: classes.dex */
public class fH extends bTk {
    public fH(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        View view = new View(context);
        this.Jjt = view;
        addView(view, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        super.seu();
        this.Jjt.setBackgroundColor(this.ypP.MsH());
        return true;
    }
}
