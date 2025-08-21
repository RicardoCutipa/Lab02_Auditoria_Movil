package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class rkJ extends bTk {
    private int EW;

    public rkJ(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        this.EW = 0;
        com.bytedance.sdk.component.adexpress.bTk.rkJ rkj = new com.bytedance.sdk.component.adexpress.bTk.rkJ(context, null);
        this.Jjt = rkj;
        rkj.setTag(Integer.valueOf(getClickArea()));
        addView(this.Jjt, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA
    public void bTk() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.oIF, this.dZO);
        layoutParams.topMargin = this.AJB;
        int i = this.seu + this.EW;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        int EW = (int) ((com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.oA()) * 5.0f) + com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.lc() + com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.Zd())));
        if (this.oIF > EW && 4 == this.ypP.dZO()) {
            this.EW = (this.oIF - EW) / 2;
        }
        this.oIF = EW;
        return new FrameLayout.LayoutParams(this.oIF, this.dZO);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        double d;
        DynamicRootView dynamicRootView;
        super.seu();
        double dms = this.ypP.dms();
        if (com.bytedance.sdk.component.adexpress.Zd.NP() && (dms < 0.0d || dms > 5.0d || ((dynamicRootView = this.Wd) != null && dynamicRootView.getRenderRequest() != null && this.Wd.getRenderRequest().AJB() != 4))) {
            this.Jjt.setVisibility(8);
            return true;
        }
        if (dms >= 0.0d && dms <= 5.0d) {
            d = dms;
        } else {
            d = 5.0d;
        }
        this.Jjt.setVisibility(0);
        ((com.bytedance.sdk.component.adexpress.bTk.rkJ) this.Jjt).EW(d, this.ypP.oIF(), (int) this.ypP.oA(), ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.NP())) + ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.EW())) + ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.oA())));
        return true;
    }
}
