package com.bytedance.sdk.openadsdk.EW.NP.EW;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu.du;
/* loaded from: classes.dex */
public class NP extends lc {
    public NP(@NonNull Context context, UtC utC, AdSlot adSlot) {
        super(context, utC, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.EW.NP.EW.lc
    public void EW() {
        com.bytedance.sdk.openadsdk.core.seu.UtC utC = new com.bytedance.sdk.openadsdk.core.seu.UtC(((lc) this).dZO, this.NP, ((lc) this).seu, this.YB);
        this.AJB = utC;
        this.EW.EW(utC.getVideoController());
        lc();
    }

    public com.bytedance.sdk.openadsdk.multipro.NP.EW NP() {
        du duVar = this.AJB;
        if (duVar != null) {
            return ((com.bytedance.sdk.openadsdk.core.seu.UtC) duVar).getVideoModel();
        }
        return null;
    }
}
