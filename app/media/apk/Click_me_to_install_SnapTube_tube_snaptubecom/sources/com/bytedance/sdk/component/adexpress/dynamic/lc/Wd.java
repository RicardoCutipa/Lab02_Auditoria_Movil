package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class Wd implements oIF<com.bytedance.sdk.component.adexpress.bTk.Mw> {
    private com.bytedance.sdk.component.adexpress.bTk.Mw EW;

    public Wd(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        this.EW = new com.bytedance.sdk.component.adexpress.bTk.Mw(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, 180.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, 180.0f));
        layoutParams.gravity = 17;
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, 20.0f);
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
    public com.bytedance.sdk.component.adexpress.bTk.Mw lc() {
        return this.EW;
    }
}
