package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class phC extends oIF implements com.bytedance.sdk.component.adexpress.dynamic.lc {
    private int[] EW;
    private int NP;
    private int fg;

    public phC(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lc
    @SuppressLint({"SetTextI18n"})
    public void EW(CharSequence charSequence, boolean z, int i, boolean z2) {
        String EW = com.bytedance.sdk.component.utils.du.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), "tt_reward_screen_skip_tx");
        if (i == 0) {
            this.Jjt.setVisibility(0);
            ((TextView) this.Jjt).setText("| ".concat(String.valueOf(EW)));
            this.Jjt.measure(-2, -2);
            this.EW = new int[]{this.Jjt.getMeasuredWidth() + 1, this.Jjt.getMeasuredHeight()};
            View view = this.Jjt;
            int[] iArr = this.EW;
            view.setLayoutParams(new FrameLayout.LayoutParams(iArr[0], iArr[1]));
            ((TextView) this.Jjt).setGravity(17);
            ((TextView) this.Jjt).setIncludeFontPadding(false);
            EW();
            this.Jjt.setPadding(this.ypP.lc(), this.NP, this.ypP.Zd(), this.fg);
        }
        requestLayout();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA
    public void bTk() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.oIF, this.dZO);
        layoutParams.gravity = 8388629;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.Jjt).getText())) {
            setMeasuredDimension(0, this.dZO);
        } else {
            setMeasuredDimension(this.oIF, this.dZO);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oIF, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        super.seu();
        ((TextView) this.Jjt).setText("");
        return true;
    }

    private void EW() {
        this.NP = ((this.dZO - ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.oA()))) / 2) - this.ypP.EW();
        this.fg = 0;
    }
}
