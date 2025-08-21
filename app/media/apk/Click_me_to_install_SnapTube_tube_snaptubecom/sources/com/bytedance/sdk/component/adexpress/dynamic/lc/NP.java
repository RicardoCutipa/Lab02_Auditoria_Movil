package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class NP implements oIF {
    private com.bytedance.sdk.component.adexpress.bTk.lc EW;

    public NP(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        this.EW = new com.bytedance.sdk.component.adexpress.bTk.lc(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, 180.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, 180.0f));
        layoutParams.gravity = 17;
        this.EW.setLayoutParams(layoutParams);
        this.EW.setGuideText(oif.eZ());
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
    public com.bytedance.sdk.component.adexpress.bTk.lc lc() {
        return this.EW;
    }
}
