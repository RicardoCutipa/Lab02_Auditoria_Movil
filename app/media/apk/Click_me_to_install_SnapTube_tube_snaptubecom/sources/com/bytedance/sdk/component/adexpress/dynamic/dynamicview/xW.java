package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
/* loaded from: classes.dex */
public class xW extends bTk implements com.bytedance.sdk.component.adexpress.dynamic.oA {
    TextView EW;
    FrameLayout NP;
    boolean fg;

    public xW(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        this.fg = false;
        View view = new View(context);
        this.Jjt = view;
        view.setTag(Integer.valueOf(getClickArea()));
        this.EW = new TextView(context);
        this.NP = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, 40.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, 15.0f));
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.EW.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.EW.setBackground(gradientDrawable);
        this.EW.setTextSize(10.0f);
        this.EW.setGravity(17);
        this.EW.setTextColor(-1);
        this.EW.setVisibility(8);
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            addView(this.NP, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.EW);
        addView(this.Jjt, getWidgetLayoutParams());
        if (!com.bytedance.sdk.component.adexpress.Zd.NP()) {
            addView(this.NP, getWidgetLayoutParams());
        }
        dynamicRootView.videoView = this.NP;
        dynamicRootView.setVideoListener(this);
    }

    private void lc(View view) {
        if (view == this.EW || view == ((bTk) this).du) {
            return;
        }
        try {
            if (((Integer) view.getTag(com.bytedance.sdk.component.adexpress.dynamic.EW.bTk)).intValue() == 1) {
                return;
            }
        } catch (Throwable unused) {
        }
        int i = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i < viewGroup.getChildCount()) {
                lc(viewGroup.getChildAt(i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.oA
    public void EW() {
        this.EW.setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA
    public boolean oA() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.oA
    public void setTimeUpdate(int i) {
        String str;
        String str2;
        if (this.dms.AJB().oA().ke() && i > 0 && !this.fg) {
            if (i >= 60) {
                str = "" + MBridgeConstans.ENDCARD_URL_TYPE_PL + (i / 60);
            } else {
                str = "00";
            }
            String str3 = str + ":";
            int i2 = i % 60;
            if (i2 > 9) {
                str2 = str3 + i2;
            } else {
                str2 = str3 + MBridgeConstans.ENDCARD_URL_TYPE_PL + i2;
            }
            this.EW.setText(str2);
            this.EW.setVisibility(0);
            return;
        }
        this.fg = true;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            lc(getChildAt(i3));
        }
        this.EW.setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        super.seu();
        double d = 0.0d;
        double d2 = 0.0d;
        for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo = this.dms; dzo != null; dzo = dzo.ypP()) {
            d2 = (d2 + dzo.bTk()) - dzo.Zd();
            d = (d + dzo.oIF()) - dzo.oA();
        }
        try {
            float f = (float) d2;
            int EW = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), f);
            int EW2 = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), f + this.oA);
            if (com.bytedance.sdk.component.adexpress.Zd.NP.EW(getContext())) {
                int dynamicWidth = ((UtC) this.Wd.getChildAt(0)).getDynamicWidth();
                int i = dynamicWidth - EW2;
                EW2 = dynamicWidth - EW;
                EW = i;
            }
            if (!"open_ad".equals(this.Wd.getRenderRequest().Zd())) {
                float f2 = (float) d;
                ((UtC) this.Wd.getChildAt(0)).EW.EW(EW, (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), f2), EW2, (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), f2 + this.bTk));
            } else {
                this.Wd.videoView = this.NP;
            }
        } catch (Exception unused) {
        }
        this.Wd.updateRenderInfoForVideo(d2, d, this.oA, this.bTk, this.ypP.Jjt());
        return true;
    }
}
