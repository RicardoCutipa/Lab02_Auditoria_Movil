package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class EW implements oIF {
    private com.bytedance.sdk.component.adexpress.bTk.NP EW;

    public EW(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif) {
        double sq = oif.sq();
        sq = sq == 0.0d ? 1.0d : sq;
        double QK = oif.QK();
        double d = QK != 0.0d ? QK : 1.0d;
        int dynamicWidth = (int) (oAVar.getDynamicWidth() * 0.32d * sq);
        int dynamicWidth2 = (int) (oAVar.getDynamicWidth() * 0.32d * d);
        this.EW = new com.bytedance.sdk.component.adexpress.bTk.NP(context, dynamicWidth, dynamicWidth2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicWidth, dynamicWidth2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, oif.OfG() - 7);
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, oif.AVU() - 3);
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
    public ViewGroup lc() {
        return this.EW;
    }
}
