package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class PVN extends oIF implements com.bytedance.sdk.component.adexpress.dynamic.lc {
    private boolean EW;
    private boolean NP;
    private boolean fg;

    public PVN(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(dzo.AJB().NP())) {
            dynamicRootView.setTimedown(this.dZO);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc
    public void EW(CharSequence charSequence, boolean z, int i, boolean z2) {
        String str = "";
        if (!z2 && !this.fg) {
            try {
                if (Integer.parseInt((String) charSequence) <= 0) {
                    setVisibility(8);
                    return;
                }
            } catch (Exception unused) {
            }
            setVisibility(0);
            if (!z && this.Wd.getRenderRequest().EW() && com.bytedance.sdk.component.adexpress.Zd.oIF.NP(this.Wd.getRenderRequest().Zd())) {
                if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                    ((TextView) this.Jjt).setText(i + "s");
                } else {
                    ((TextView) this.Jjt).setText(String.format(com.bytedance.sdk.component.utils.du.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), "tt_reward_full_skip"), Integer.valueOf(i)));
                }
                this.EW = true;
                return;
            } else if (com.bytedance.sdk.component.adexpress.Zd.NP() && !"open_ad".equals(this.Wd.getRenderRequest().Zd()) && this.Wd.getRenderRequest().EW()) {
                this.fg = true;
                setVisibility(8);
                return;
            } else if ("timedown".equals(this.dms.AJB().NP())) {
                ((TextView) this.Jjt).setText(charSequence);
                return;
            } else {
                ((TextView) this.Jjt).setText(((Object) charSequence) + "s");
                this.NP = true;
                if (this.EW) {
                    CharSequence text = ((TextView) this.Jjt).getText();
                    if (text != null) {
                        str = text.toString();
                    }
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (com.bytedance.sdk.component.adexpress.dynamic.oA.YB.NP(str, this.ypP.oA(), true)[0] + com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.lc() + this.ypP.Zd())), this.dZO);
                    layoutParams.gravity = 8388629;
                    this.Jjt.setLayoutParams(layoutParams);
                    this.EW = false;
                    requestLayout();
                    return;
                }
                return;
            }
        }
        ((TextView) this.Jjt).setText("");
        setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA
    public void bTk() {
        if (!TextUtils.equals("skip-with-countdowns-video-countdown", this.dms.AJB().NP()) && !TextUtils.equals("skip-with-time-countdown", this.dms.AJB().NP())) {
            super.bTk();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.oIF, this.dZO);
        layoutParams.gravity = 8388627;
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            layoutParams.leftMargin = this.seu;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.Jjt).getText())) {
            setMeasuredDimension(0, this.dZO);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oIF, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        super.seu();
        if (com.bytedance.sdk.component.adexpress.Zd.oIF.NP(this.Wd.getRenderRequest().Zd())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.dms.AJB().NP())) {
            ((TextView) this.Jjt).setText(String.valueOf((int) Double.parseDouble(this.ypP.AJB())));
            return true;
        }
        ((TextView) this.Jjt).setText(((int) Double.parseDouble(this.ypP.AJB())) + "s");
        return true;
    }
}
