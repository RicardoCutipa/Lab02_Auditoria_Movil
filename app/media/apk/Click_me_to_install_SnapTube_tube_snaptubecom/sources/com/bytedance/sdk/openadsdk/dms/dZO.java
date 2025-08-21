package com.bytedance.sdk.openadsdk.dms;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.PS;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class dZO extends AJB {
    public dZO(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.dms.AJB
    public void EW(Context context) {
        int lc = jio.lc(context, 10.0f);
        int lc2 = jio.lc(context, 16.0f);
        int lc3 = jio.lc(context, 15.0f);
        int lc4 = jio.lc(context, 20.0f);
        com.bytedance.sdk.openadsdk.core.oA.oIF oif = new com.bytedance.sdk.openadsdk.core.oA.oIF(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        oif.setLayoutParams(layoutParams);
        addView(oif);
        com.bytedance.sdk.openadsdk.core.oA.lc oA = oA(context);
        this.EW = oA;
        oA.setId(com.bytedance.sdk.openadsdk.utils.dms.Pfm);
        this.EW.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        oif.addView(this.EW);
        com.bytedance.sdk.openadsdk.core.oA.Zd bTk = bTk(context);
        this.NP = bTk;
        bTk.setId(com.bytedance.sdk.openadsdk.utils.dms.ZdT);
        this.NP.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        oif.addView(this.NP);
        com.bytedance.sdk.openadsdk.core.oA.oIF oif2 = new com.bytedance.sdk.openadsdk.core.oA.oIF(context);
        int i = com.bytedance.sdk.openadsdk.utils.dms.YG;
        oif2.setId(i);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, jio.lc(context, 60.0f));
        layoutParams2.addRule(12);
        layoutParams2.rightMargin = lc3;
        layoutParams2.leftMargin = lc3;
        layoutParams2.bottomMargin = lc3;
        layoutParams2.setMarginEnd(lc3);
        layoutParams2.setMarginStart(lc3);
        oif2.setBackgroundColor(Color.parseColor("#26000000"));
        oif2.setLayoutParams(layoutParams2);
        oif.addView(oif2);
        PS oIF = oIF(context);
        this.lc = oIF;
        int i2 = com.bytedance.sdk.openadsdk.utils.dms.Xlf;
        oIF.setId(i2);
        int lc5 = jio.lc(context, 50.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(lc5, lc5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.lc.setLayoutParams(layoutParams3);
        oif2.addView(this.lc);
        com.bytedance.sdk.openadsdk.core.oA.dZO NP = NP(context);
        this.Zd = NP;
        NP.setId(com.bytedance.sdk.openadsdk.utils.dms.xPu);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15);
        layoutParams4.leftMargin = lc4;
        layoutParams4.setMarginStart(lc4);
        layoutParams4.addRule(1, i2);
        layoutParams4.addRule(17, i2);
        this.Zd.setLayoutParams(layoutParams4);
        oif2.addView(this.Zd);
        com.bytedance.sdk.openadsdk.core.oA.dZO Zd = Zd(context);
        this.bTk = Zd;
        Zd.setId(com.bytedance.sdk.openadsdk.utils.dms.Do);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(jio.lc(context, 100.0f), jio.lc(context, 30.0f));
        layoutParams5.addRule(21);
        layoutParams5.addRule(11);
        layoutParams5.addRule(15);
        layoutParams5.rightMargin = lc;
        layoutParams5.setMarginEnd(lc);
        this.bTk.setLayoutParams(layoutParams5);
        oif2.addView(this.bTk);
        View dZO = dZO(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(2, i);
        layoutParams6.leftMargin = lc2;
        layoutParams6.bottomMargin = lc;
        dZO.setLayoutParams(layoutParams6);
        oif.addView(dZO);
    }

    @Override // com.bytedance.sdk.openadsdk.dms.AJB
    public com.bytedance.sdk.openadsdk.core.oA.dZO NP(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.dZO NP = super.NP(context);
        NP.setGravity(16);
        NP.setMaxWidth(jio.lc(context, 250.0f));
        NP.setTextColor(-1);
        NP.setTextSize(2, 17.0f);
        NP.setText("APP NAME");
        return NP;
    }

    @Override // com.bytedance.sdk.openadsdk.dms.AJB
    public com.bytedance.sdk.openadsdk.core.oA.dZO Zd(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.dZO Zd = super.Zd(context);
        Zd.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_download_corner_bg"));
        Zd.setTextSize(2, 15.0f);
        return Zd;
    }

    public dZO(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public dZO(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
