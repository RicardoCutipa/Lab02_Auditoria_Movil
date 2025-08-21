package com.bytedance.sdk.openadsdk.core.ypP.NP;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
/* loaded from: classes.dex */
public class Zd extends com.bytedance.adsdk.ugeno.NP.lc<FrameLayout> {
    public Zd(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    /* renamed from: EW */
    public FrameLayout Zd() {
        FrameLayout frameLayout = new FrameLayout(this.lc);
        frameLayout.addView(new PAGLogoView(this.lc));
        return frameLayout;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        super.NP();
    }
}
