package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class Mw extends bTk implements com.bytedance.sdk.component.adexpress.dynamic.NP {
    public Mw(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        ImageView imageView = new ImageView(context);
        this.Jjt = imageView;
        imageView.setTag(5);
        addView(this.Jjt, getWidgetLayoutParams());
        dynamicRootView.setMuteListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().rkJ()) {
            this.Jjt.setVisibility(8);
            setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA
    public boolean oA() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.NP
    public void setSoundMute(boolean z) {
        int Zd;
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            if (z) {
                Zd = com.bytedance.sdk.component.utils.du.Zd(getContext(), "tt_reward_full_mute");
            } else {
                Zd = com.bytedance.sdk.component.utils.du.Zd(getContext(), "tt_reward_full_unmute");
            }
        } else if (z) {
            Zd = com.bytedance.sdk.component.utils.du.Zd(getContext(), "tt_mute");
        } else {
            Zd = com.bytedance.sdk.component.utils.du.Zd(getContext(), "tt_unmute");
        }
        ((ImageView) this.Jjt).setImageResource(Zd);
        if (((ImageView) this.Jjt).getDrawable() != null) {
            ((ImageView) this.Jjt).getDrawable().setAutoMirrored(true);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        super.seu();
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            ((ImageView) this.Jjt).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) this.Jjt).setScaleType(ImageView.ScaleType.CENTER);
        }
        setSoundMute(this.Wd.mIsMute);
        if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
            Drawable EW = com.bytedance.sdk.component.adexpress.Zd.lc.EW(getContext(), this.ypP);
            if (EW != null) {
                ((ImageView) this.Jjt).setBackground(EW);
                return true;
            }
            return true;
        }
        ((ImageView) this.Jjt).setBackgroundDrawable(com.bytedance.sdk.component.adexpress.Zd.seu.EW(0, Integer.valueOf(this.ypP.MsH()), new int[]{this.dZO / 2}, null, null, null));
        return true;
    }
}
