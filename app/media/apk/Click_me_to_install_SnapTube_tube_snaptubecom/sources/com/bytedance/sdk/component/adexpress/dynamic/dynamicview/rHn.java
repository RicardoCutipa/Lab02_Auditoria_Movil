package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
/* loaded from: classes.dex */
public class rHn extends bTk implements com.bytedance.sdk.component.adexpress.dynamic.lc {
    private int EW;
    private int NP;
    private int fg;

    public rHn(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        setTag(Integer.valueOf(getClickArea()));
        dynamicRootView.setTimeOutListener(this);
        EW();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc
    public void EW(CharSequence charSequence, boolean z, int i, boolean z2) {
        this.fg = i;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA
    public void bTk() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i = this.seu;
        layoutParams.leftMargin = i;
        layoutParams.topMargin = this.AJB;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.fg == 0) {
            setMeasuredDimension(this.NP, this.dZO);
        } else {
            setMeasuredDimension(this.EW, this.dZO);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        setBackground(getBackgroundDrawable());
        setPadding((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.lc()), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.NP()), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.Zd()), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.EW()));
        return true;
    }

    private void EW() {
        List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> YB = this.dms.YB();
        if (YB == null || YB.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo : YB) {
            if (dzo.AJB().EW() == 21) {
                this.EW = (int) (this.oIF - com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, dzo.dZO()));
            }
            if (dzo.AJB().EW() == 20) {
                this.NP = (int) (this.oIF - com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, dzo.dZO()));
            }
        }
    }
}
