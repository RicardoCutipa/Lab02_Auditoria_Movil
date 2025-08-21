package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class lc implements oIF {
    com.bytedance.sdk.component.adexpress.bTk.oA EW;

    public lc(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        this.EW = new com.bytedance.sdk.component.adexpress.bTk.oA(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(oAVar.getDynamicHeight(), oAVar.getDynamicHeight());
        layoutParams.gravity = 17;
        this.EW.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void EW() {
        this.EW.EW();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    public void NP() {
        this.EW.NP();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc.oIF
    /* renamed from: Zd */
    public com.bytedance.sdk.component.adexpress.bTk.oA lc() {
        return this.EW;
    }
}
