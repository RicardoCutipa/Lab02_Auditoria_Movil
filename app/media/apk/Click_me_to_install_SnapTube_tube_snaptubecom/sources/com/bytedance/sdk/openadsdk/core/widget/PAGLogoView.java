package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class PAGLogoView extends LinearLayout {
    public PAGLogoView(Context context) {
        this(context, null);
    }

    private void initView(Context context) {
        jio.lc(context, 1.0f);
        int lc = jio.lc(context, 2.0f);
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(jio.lc(context, 14.0f), jio.lc(context, 6.0f));
        layoutParams.leftMargin = lc;
        zd.setLayoutParams(layoutParams);
        zd.setImageDrawable(com.bytedance.sdk.component.utils.du.lc(context, "tt_ad_logo"));
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams2.leftMargin = lc;
        layoutParams2.rightMargin = lc;
        dzo.setLayoutParams(layoutParams2);
        dzo.setText(com.bytedance.sdk.component.utils.du.EW(context, "tt_logo_en"));
        dzo.setTextSize(1, 8.0f);
        dzo.setGravity(17);
        dzo.setTextColor(Color.parseColor("#BFFFFFFF"));
        addView(zd);
        addView(dzo);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#26000000"));
        gradientDrawable.setCornerRadius(lc);
        setBackground(gradientDrawable);
        setGravity(16);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = -2;
        layoutParams.height = jio.lc(getContext(), 12.0f);
        super.setLayoutParams(com.bytedance.sdk.openadsdk.core.oA.seu.EW(this, layoutParams));
    }

    public PAGLogoView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PAGLogoView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }

    @RequiresApi(api = 21)
    public PAGLogoView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        initView(context);
    }
}
