package com.bytedance.sdk.openadsdk.component.seu;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.Mw;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.PS;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class bTk extends lc {
    private final Mw Wd;
    private final com.bytedance.sdk.openadsdk.core.oA.oA dms;

    public bTk(Context context) {
        super(context);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#EDFCFF"), Color.parseColor("#FFF6FD")}));
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        this.dms = oAVar;
        oAVar.setId(520093758);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = jio.lc(context, 24.0f);
        layoutParams.topMargin = jio.lc(context, 56.0f);
        oAVar.setLayoutParams(layoutParams);
        oAVar.setClickable(false);
        oAVar.setGravity(16);
        oAVar.setOrientation(0);
        PS ps = new PS(context);
        this.bTk = ps;
        ps.setId(520093759);
        this.bTk.setLayoutParams(new LinearLayout.LayoutParams(jio.lc(context, 24.0f), jio.lc(context, 24.0f)));
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.oIF = dzo;
        dzo.setId(520093761);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = jio.lc(context, 8.0f);
        this.oIF.setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo2 = this.oIF;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        dzo2.setEllipsize(truncateAt);
        this.oIF.setMaxLines(2);
        this.oIF.setTextColor(Color.parseColor("#161823"));
        this.oIF.setTextSize(12.0f);
        com.bytedance.sdk.openadsdk.core.oA.oIF oif = new com.bytedance.sdk.openadsdk.core.oA.oIF(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(jio.lc(context, 327.0f), -2);
        layoutParams3.addRule(13);
        layoutParams3.leftMargin = jio.lc(context, 24.0f);
        layoutParams3.rightMargin = jio.lc(context, 24.0f);
        oif.setLayoutParams(layoutParams3);
        PS ps2 = new PS(context);
        this.seu = ps2;
        int i = dms.xs;
        ps2.setId(i);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(jio.lc(context, 80.0f), jio.lc(context, 80.0f));
        layoutParams4.addRule(14);
        this.seu.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo3 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.AJB = dzo3;
        int i2 = dms.Oj;
        dzo3.setId(i2);
        this.AJB.setTextSize(24.0f);
        this.AJB.setTextColor(Color.parseColor("#161823"));
        this.AJB.setGravity(17);
        this.AJB.setMaxLines(1);
        this.AJB.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, i);
        layoutParams5.topMargin = jio.lc(context, 12.0f);
        layoutParams5.addRule(14);
        this.AJB.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo4 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.YB = dzo4;
        int i3 = dms.uKl;
        dzo4.setId(i3);
        this.YB.setTextSize(16.0f);
        this.YB.setTextColor(Color.parseColor("#80161823"));
        this.YB.setGravity(17);
        this.YB.setMaxLines(2);
        this.YB.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(3, i2);
        layoutParams6.topMargin = jio.lc(context, 4.0f);
        layoutParams6.addRule(14);
        this.YB.setLayoutParams(layoutParams6);
        Mw mw = new Mw(context);
        this.Wd = mw;
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(14);
        layoutParams7.topMargin = jio.lc(context, 12.0f);
        mw.setLayoutParams(layoutParams7);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo5 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        this.oA = dzo5;
        dzo5.setId(520093717);
        this.oA.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_reward_full_video_backup_btn_bg"));
        this.oA.setEllipsize(truncateAt);
        this.oA.setLines(1);
        this.oA.setGravity(17);
        this.oA.setTextColor(-1);
        this.oA.setTextSize(16.0f);
        this.oA.setTag("open_ad_click_button_tag");
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, jio.lc(context, 44.0f));
        layoutParams8.addRule(3, i3);
        layoutParams8.topMargin = jio.lc(context, 54.0f);
        layoutParams8.addRule(14);
        this.oA.setLayoutParams(layoutParams8);
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        this.Zd = pAGLogoView;
        pAGLogoView.setId(520093757);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, jio.lc(context, 14.0f));
        layoutParams9.leftMargin = jio.lc(context, 16.0f);
        layoutParams9.bottomMargin = jio.lc(context, 24.0f);
        layoutParams9.addRule(12);
        this.Zd.setLayoutParams(layoutParams9);
        addView(this.dZO);
        oAVar.addView(this.bTk);
        oAVar.addView(this.oIF);
        addView(oAVar);
        oif.addView(this.seu);
        oif.addView(this.AJB);
        oif.addView(this.YB);
        oif.addView(mw);
        oif.addView(this.oA);
        addView(oif);
        addView(this.Zd);
    }

    @Override // com.bytedance.sdk.openadsdk.component.seu.lc
    public com.bytedance.sdk.openadsdk.core.oA.Zd getAdIconView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.seu.lc
    public com.bytedance.sdk.openadsdk.core.oA.dZO getAdTitleTextView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.seu.lc
    public Mw getScoreBar() {
        return this.Wd;
    }

    @Override // com.bytedance.sdk.openadsdk.component.seu.lc
    public View getUserInfo() {
        return this.dms;
    }
}
