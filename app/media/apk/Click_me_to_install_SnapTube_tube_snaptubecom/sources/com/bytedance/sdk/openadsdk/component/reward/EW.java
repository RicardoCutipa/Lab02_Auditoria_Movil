package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
/* loaded from: classes.dex */
public class EW {
    public static void EW(com.bytedance.sdk.openadsdk.core.model.EW ew, int i, boolean z) {
        if (ew == null || ew.lc() == null || ew.lc().size() <= 0) {
            return;
        }
        if (i >= ew.lc().size()) {
            i = 0;
        }
        UtC utC = ew.lc().get(i);
        Context EW = PS.EW();
        EW(utC, !TextUtils.isEmpty(z ? YB.EW(EW).EW(utC) : Zd.EW(EW).EW(utC)), z);
    }

    public static void EW(final UtC utC, final boolean z, final boolean z2) {
        com.bytedance.sdk.openadsdk.core.Wd.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.1
            @Override // java.lang.Runnable
            public void run() {
                if (UtC.this == null) {
                    return;
                }
                try {
                    Context EW = PS.EW();
                    AdSlot DF = UtC.this.DF();
                    if (DF != null) {
                        int NP = oA.NP();
                        if (NP == 0 || NP == 2) {
                            if (z2) {
                                ypP.EW(EW).EW(DF.getCodeId(), UtC.this);
                            } else {
                                oA.EW(EW).EW(DF.getCodeId(), UtC.this);
                            }
                        }
                        if (z) {
                            if (z2) {
                                ypP.EW(EW).EW(DF);
                            } else {
                                oA.EW(EW).EW(DF);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
