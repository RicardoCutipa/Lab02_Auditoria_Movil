package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class dms implements TTClientBidding {
    private final bTk EW;

    public dms(Context context, com.bytedance.sdk.openadsdk.core.model.EW ew, boolean z) {
        this.EW = new bTk(context, ew, z);
    }

    public bTk EW() {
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

    public void EW(boolean z) {
        this.EW.EW(z);
    }
}
