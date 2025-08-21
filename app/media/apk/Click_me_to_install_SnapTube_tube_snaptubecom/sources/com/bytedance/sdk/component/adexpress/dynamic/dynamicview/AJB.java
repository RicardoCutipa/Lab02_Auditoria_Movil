package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
/* loaded from: classes.dex */
public class AJB extends bTk {
    public AJB(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            ImageView imageView = new ImageView(context);
            this.Jjt = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.oIF = this.dZO;
        } else {
            this.Jjt = new TextView(context);
        }
        this.Jjt.setTag(3);
        addView(this.Jjt, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.Jjt);
        if (dynamicRootView.getRenderRequest() != null) {
            if (!dynamicRootView.getRenderRequest().dZO() || !dynamicRootView.getRenderRequest().rkJ()) {
                this.Jjt.setVisibility(8);
                setVisibility(8);
            }
        }
    }

    public String getText() {
        return com.bytedance.sdk.component.utils.du.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), "tt_reward_feedback");
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        super.seu();
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            Drawable EW = com.bytedance.sdk.component.adexpress.Zd.lc.EW(getContext(), this.ypP);
            if (EW != null) {
                ((ImageView) this.Jjt).setBackground(EW);
            }
            ((ImageView) this.Jjt).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int Zd = com.bytedance.sdk.component.utils.du.Zd(getContext(), "tt_reward_full_feedback");
            if (Zd > 0) {
                ((ImageView) this.Jjt).setImageResource(Zd);
            }
            return true;
        }
        ((TextView) this.Jjt).setText(getText());
        this.Jjt.setTextAlignment(this.ypP.dZO());
        ((TextView) this.Jjt).setTextColor(this.ypP.oIF());
        ((TextView) this.Jjt).setTextSize(this.ypP.oA());
        this.Jjt.setBackground(getBackgroundDrawable());
        if (!this.ypP.Ps()) {
            ((TextView) this.Jjt).setMaxLines(1);
            ((TextView) this.Jjt).setGravity(17);
            ((TextView) this.Jjt).setEllipsize(TextUtils.TruncateAt.END);
        } else {
            int rHn = this.ypP.rHn();
            if (rHn > 0) {
                ((TextView) this.Jjt).setLines(rHn);
                ((TextView) this.Jjt).setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        this.Jjt.setPadding((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.lc()), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.NP()), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.Zd()), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), this.ypP.EW()));
        ((TextView) this.Jjt).setGravity(17);
        return true;
    }
}
