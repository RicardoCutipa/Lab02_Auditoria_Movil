package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class MsH extends bTk implements com.bytedance.sdk.component.adexpress.dynamic.lc {
    int EW;
    boolean NP;
    private boolean Ps;
    private int fg;
    private int phC;

    public MsH(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        this.phC = 0;
        setTag(Integer.valueOf(getClickArea()));
        EW();
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().rkJ()) {
            View view = this.Jjt;
            if (view != null) {
                view.setVisibility(8);
            }
            setVisibility(8);
        }
    }

    private void EW() {
        List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> YB = this.dms.YB();
        if (YB == null || YB.size() <= 0) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> it2 = YB.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO next = it2.next();
            if (TextUtils.equals("skip-with-time-skip-btn", next.AJB().NP())) {
                int EW = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, next.dZO() + (com.bytedance.sdk.component.adexpress.Zd.NP() ? next.dms() : 0));
                this.fg = EW;
                this.EW = this.oIF - EW;
            }
        }
        this.phC = this.oIF - this.EW;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA
    public void bTk() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.NP) {
            layoutParams.leftMargin = this.seu;
        } else {
            layoutParams.leftMargin = this.seu + this.phC;
        }
        if (this.Ps && this.ypP != null) {
            layoutParams.leftMargin = ((this.seu + this.phC) - ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.lc()))) - ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.Zd()));
        }
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            layoutParams.topMargin = this.AJB - ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.NP()));
        } else {
            layoutParams.topMargin = this.AJB;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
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
        if (this.Ps && this.ypP != null) {
            setMeasuredDimension(this.fg + ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.lc())) + ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.Zd())), this.dZO);
        } else if (this.NP) {
            setMeasuredDimension(this.oIF, this.dZO);
        } else {
            setMeasuredDimension(this.EW, this.dZO);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        if (com.bytedance.sdk.component.adexpress.Zd.oIF.NP(this.Wd.getRenderRequest().Zd())) {
            return true;
        }
        super.seu();
        setPadding((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.lc()), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.NP()), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.Zd()), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.EW()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc
    public void EW(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (z2 && this.Ps != z2) {
            this.Ps = z2;
            bTk();
            return;
        }
        if (z && this.NP != z) {
            this.NP = z;
            bTk();
        }
        this.NP = z;
    }
}
