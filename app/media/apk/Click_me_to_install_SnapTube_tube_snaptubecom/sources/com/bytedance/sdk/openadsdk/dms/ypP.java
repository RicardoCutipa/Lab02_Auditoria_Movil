package com.bytedance.sdk.openadsdk.dms;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class ypP extends com.bytedance.sdk.openadsdk.core.oA.oIF {
    public ypP(Context context) {
        this(context, null);
    }

    private void EW(Context context) {
        setId(com.bytedance.sdk.openadsdk.utils.dms.Me);
        setVisibility(8);
        setBackgroundColor(Color.parseColor("#7f000000"));
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(getContext());
        zd.setId(com.bytedance.sdk.openadsdk.utils.dms.YeO);
        zd.setScaleType(ImageView.ScaleType.CENTER_CROP);
        zd.setImageTintMode(PorterDuff.Mode.SRC_OVER);
        zd.setImageTintList(ColorStateList.valueOf(Color.parseColor("#7f000000")));
        zd.setBackgroundColor(Color.parseColor("#7f000000"));
        zd.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(zd);
        com.bytedance.sdk.openadsdk.core.oA.oIF oif = new com.bytedance.sdk.openadsdk.core.oA.oIF(context);
        oif.setId(com.bytedance.sdk.openadsdk.utils.dms.Ig);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        oif.setLayoutParams(layoutParams);
        addView(oif);
        int lc = jio.lc(context, 44.0f);
        com.bytedance.sdk.openadsdk.core.widget.EW ew = new com.bytedance.sdk.openadsdk.core.widget.EW(context);
        int i = com.bytedance.sdk.openadsdk.utils.dms.qcH;
        ew.setId(i);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(lc, lc);
        layoutParams2.addRule(14);
        ew.setLayoutParams(layoutParams2);
        ew.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        oif.addView(ew);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo.setId(com.bytedance.sdk.openadsdk.utils.dms.kso);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(lc, lc);
        layoutParams3.addRule(8, i);
        layoutParams3.addRule(19, i);
        layoutParams3.addRule(5, i);
        layoutParams3.addRule(7, i);
        layoutParams3.addRule(18, i);
        layoutParams3.addRule(6, i);
        layoutParams3.addRule(14);
        dzo.setLayoutParams(layoutParams3);
        dzo.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_circle_solid_mian"));
        dzo.setGravity(17);
        dzo.setTextColor(-1);
        dzo.setTextSize(2, 19.0f);
        dzo.setTypeface(Typeface.defaultFromStyle(1));
        dzo.setVisibility(8);
        oif.addView(dzo);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo2 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        int i2 = com.bytedance.sdk.openadsdk.utils.dms.pi;
        dzo2.setId(i2);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(3, i);
        layoutParams4.addRule(14);
        layoutParams4.topMargin = jio.lc(context, 6.0f);
        dzo2.setLayoutParams(layoutParams4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        dzo2.setEllipsize(truncateAt);
        dzo2.setMaxLines(1);
        dzo2.setTextColor(-1);
        dzo2.setTextSize(2, 12.0f);
        oif.addView(dzo2);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo3 = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo3.setId(com.bytedance.sdk.openadsdk.utils.dms.ktR);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(jio.lc(context, 100.0f), jio.lc(context, 28.0f));
        layoutParams5.addRule(14);
        layoutParams5.addRule(3, i2);
        layoutParams5.topMargin = jio.lc(context, 20.0f);
        dzo3.setLayoutParams(layoutParams5);
        dzo3.setMinWidth(jio.lc(context, 72.0f));
        dzo3.setMaxLines(1);
        dzo3.setEllipsize(truncateAt);
        dzo3.setTextColor(-1);
        dzo3.setTextSize(2, 14.0f);
        dzo3.setBackground(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_ad_cover_btn_begin_bg"));
        dzo3.setGravity(17);
        int lc2 = jio.lc(context, 10.0f);
        int lc3 = jio.lc(context, 2.0f);
        dzo3.setPadding(lc2, lc3, lc2, lc3);
        dzo3.setVisibility(8);
        oif.addView(dzo3);
    }

    public ypP(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ypP(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        EW(context);
    }
}
