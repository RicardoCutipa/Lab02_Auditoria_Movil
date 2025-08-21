package com.bytedance.sdk.openadsdk.core.lc;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.UtC;
/* loaded from: classes.dex */
public class bTk extends Zd {
    public bTk(Context context, UtC utC, AdSlot adSlot) {
        super(context, utC, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.core.lc.Zd
    public void EW(Context context, UtC utC, AdSlot adSlot) {
        NP np = new NP(context, utC, adSlot);
        this.EW = np;
        np.addOnAttachStateChangeListener(this.bTk);
    }

    public com.bytedance.sdk.openadsdk.multipro.NP.EW lc() {
        lc lcVar = this.EW;
        if (lcVar != null) {
            return ((NP) lcVar).getVideoModel();
        }
        return null;
    }
}
