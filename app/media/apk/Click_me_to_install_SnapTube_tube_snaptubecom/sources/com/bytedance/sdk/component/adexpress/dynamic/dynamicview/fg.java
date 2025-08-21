package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class fg extends oIF implements com.bytedance.sdk.component.adexpress.dynamic.lc {
    public fg(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc
    public void EW(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (i == 0) {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
        } else {
            String EW = com.bytedance.sdk.component.utils.du.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), "tt_reward_full_skip_count_down");
            ((TextView) this.Jjt).setText(" | " + String.format(EW, Integer.valueOf(i)));
        }
        requestLayout();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA
    public void bTk() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.oIF, this.dZO);
        int i = this.seu;
        layoutParams.leftMargin = i;
        layoutParams.gravity = 16;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oIF, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.Jjt).getText())) {
            setMeasuredDimension(0, this.dZO);
        }
    }
}
