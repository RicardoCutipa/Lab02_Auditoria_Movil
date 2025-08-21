package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class UtC implements oIF<com.bytedance.sdk.component.adexpress.bTk.YB> {
    private final com.bytedance.sdk.component.adexpress.bTk.YB EW;

    public UtC(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        int i;
        com.bytedance.sdk.component.adexpress.bTk.YB yb = new com.bytedance.sdk.component.adexpress.bTk.YB(context);
        this.EW = yb;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        if (oif.oKp() > 0) {
            i = oif.oKp();
        } else if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            i = 0;
        } else {
            i = 120;
        }
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, i);
        yb.setLayoutParams(layoutParams);
        yb.setClipChildren(false);
        yb.setText(oif.eZ());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void EW() {
        com.bytedance.sdk.component.adexpress.bTk.YB yb = this.EW;
        if (yb != null) {
            yb.EW();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void NP() {
        com.bytedance.sdk.component.adexpress.bTk.YB yb = this.EW;
        if (yb != null) {
            yb.NP();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    /* renamed from: Zd */
    public com.bytedance.sdk.component.adexpress.bTk.YB lc() {
        return this.EW;
    }
}
