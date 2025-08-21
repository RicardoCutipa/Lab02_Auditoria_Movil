package com.bytedance.sdk.openadsdk.dms;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.PS;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class seu extends AJB {
    public seu(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.dms.AJB
    public void EW(Context context) {
        int lc = jio.lc(context, 10.0f);
        int lc2 = jio.lc(context, 6.0f);
        int lc3 = jio.lc(context, 16.0f);
        int lc4 = jio.lc(context, 15.0f);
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
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, jio.lc(context, 48.0f));
        layoutParams2.addRule(12);
        oif2.setLayoutParams(layoutParams2);
        oif2.setBackgroundColor(Color.parseColor("#26000000"));
        oif2.setGravity(16);
        oif2.setPadding(lc4, 0, 0, 0);
        oif.addView(oif2);
        PS oIF = oIF(context);
        this.lc = oIF;
        int i2 = com.bytedance.sdk.openadsdk.utils.dms.Xlf;
        oIF.setId(i2);
        int lc5 = jio.lc(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(lc5, lc5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        layoutParams3.leftMargin = lc;
        layoutParams3.setMarginStart(lc);
        this.lc.setLayoutParams(layoutParams3);
        oif2.addView(this.lc);
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(17, i2);
        layoutParams4.addRule(1, i2);
        oAVar.setLayoutParams(layoutParams4);
        oAVar.setGravity(16);
        oAVar.setOrientation(1);
        oif2.addView(oAVar);
        com.bytedance.sdk.openadsdk.core.oA.dZO NP = NP(context);
        this.Zd = NP;
        NP.setId(com.bytedance.sdk.openadsdk.utils.dms.xPu);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(jio.lc(context, 130.0f), jio.lc(context, 20.0f));
        layoutParams5.leftMargin = lc2;
        layoutParams5.setMarginStart(lc2);
        this.Zd.setLayoutParams(layoutParams5);
        oAVar.addView(this.Zd);
        com.bytedance.sdk.openadsdk.core.oA.dZO lc6 = lc(context);
        this.oA = lc6;
        lc6.setId(com.bytedance.sdk.openadsdk.utils.dms.Ws);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = lc2;
        layoutParams6.setMarginStart(lc2);
        this.oA.setLayoutParams(layoutParams6);
        oAVar.addView(this.oA);
        com.bytedance.sdk.openadsdk.core.oA.dZO Zd = Zd(context);
        this.bTk = Zd;
        Zd.setId(com.bytedance.sdk.openadsdk.utils.dms.Do);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(jio.lc(context, 80.0f), jio.lc(context, 30.0f));
        layoutParams7.addRule(21);
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        layoutParams7.rightMargin = lc;
        layoutParams7.setMarginEnd(lc);
        this.bTk.setLayoutParams(layoutParams7);
        oif2.addView(this.bTk);
        View dZO = dZO(context);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, i);
        layoutParams8.leftMargin = lc3;
        layoutParams8.bottomMargin = lc;
        dZO.setLayoutParams(layoutParams8);
        oif.addView(dZO);
    }

    @Override // com.bytedance.sdk.openadsdk.dms.AJB
    public com.bytedance.sdk.openadsdk.core.oA.dZO NP(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo.setEllipsize(TextUtils.TruncateAt.END);
        dzo.setGravity(16);
        dzo.setMaxWidth(jio.lc(context, 153.0f));
        dzo.setSingleLine();
        dzo.setText("Pangle");
        dzo.setTextColor(-1);
        dzo.setTextSize(2, 14.0f);
        return dzo;
    }

    @Override // com.bytedance.sdk.openadsdk.dms.AJB
    public com.bytedance.sdk.openadsdk.core.oA.dZO Zd(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.dZO Zd = super.Zd(context);
        Zd.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_download_corner_bg"));
        Zd.setTextSize(2, 14.0f);
        return Zd;
    }

    @Override // com.bytedance.sdk.openadsdk.dms.AJB
    public com.bytedance.sdk.openadsdk.core.oA.dZO lc(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.dZO lc = super.lc(context);
        lc.setGravity(16);
        lc.setMaxWidth(jio.lc(context, 153.0f));
        lc.setTextColor(-1);
        lc.setTextSize(2, 13.0f);
        return lc;
    }

    public seu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public seu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
