package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class seu extends RelativeLayout {
    public seu(Context context) {
        super(context);
        EW();
    }

    private void EW() {
        setId(com.bytedance.sdk.openadsdk.utils.dms.QK);
        setBackgroundColor(-1);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, jio.lc(context, 44.0f)));
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        int i = com.bytedance.sdk.openadsdk.utils.dms.gJT;
        zd.setId(i);
        zd.setClickable(true);
        zd.setFocusable(true);
        zd.setPadding(jio.lc(context, 12.0f), jio.lc(context, 14.0f), jio.lc(context, 12.0f), jio.lc(context, 14.0f));
        zd.setImageResource(du.Zd(context, "tt_ad_xmark"));
        addView(zd, new RelativeLayout.LayoutParams(jio.lc(context, 40.0f), jio.lc(context, 44.0f)));
        com.bytedance.sdk.openadsdk.core.oA.Zd zd2 = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        int i2 = com.bytedance.sdk.openadsdk.utils.dms.XS;
        zd2.setId(i2);
        zd2.setPadding(jio.lc(context, 8.0f), jio.lc(context, 10.0f), jio.lc(context, 8.0f), jio.lc(context, 10.0f));
        zd2.setImageResource(du.Zd(context, "tt_ad_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(jio.lc(context, 40.0f), jio.lc(context, 44.0f));
        layoutParams.addRule(11);
        addView(zd2, layoutParams);
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        dzo.setId(com.bytedance.sdk.openadsdk.utils.dms.XN);
        dzo.setSingleLine(true);
        dzo.setEllipsize(TextUtils.TruncateAt.END);
        dzo.setGravity(17);
        dzo.setTextColor(Color.parseColor("#222222"));
        dzo.setTextSize(2, 17.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(jio.lc(context, 191.0f), jio.lc(context, 24.0f));
        layoutParams2.addRule(15);
        layoutParams2.addRule(0, i2);
        layoutParams2.addRule(1, i);
        int lc = jio.lc(context, 10.0f);
        layoutParams2.leftMargin = lc;
        layoutParams2.rightMargin = lc;
        addView(dzo, layoutParams2);
        com.bytedance.sdk.openadsdk.core.oA.bTk btk = new com.bytedance.sdk.openadsdk.core.oA.bTk(context, null, 16973855);
        btk.setId(com.bytedance.sdk.openadsdk.utils.dms.yh);
        btk.setProgress(1);
        btk.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.dZO.EW(context, "tt_privacy_progress_style"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, jio.lc(context, 2.0f));
        layoutParams3.addRule(12);
        addView(btk, layoutParams3);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, jio.lc(context, 0.5f));
        layoutParams4.addRule(12);
        addView(view, layoutParams4);
    }
}
