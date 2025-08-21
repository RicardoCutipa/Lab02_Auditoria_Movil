package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class Wd implements TTClientBidding {
    private final dZO EW;

    public Wd(Context context, com.bytedance.sdk.openadsdk.core.model.EW ew, AdSlot adSlot, boolean z) {
        this.EW = new dZO(context, ew, adSlot, z);
    }

    public dZO EW() {
        return this.EW;
    }

    public void NP() {
        this.EW.EW();
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double d, String str, String str2) {
        this.EW.loss(d, str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double d) {
        this.EW.win(d);
    }
}
