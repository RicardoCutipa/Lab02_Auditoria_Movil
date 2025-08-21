package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
/* loaded from: classes.dex */
public class lc extends ypP {
    public lc(@NonNull Context context) {
        super(context);
        this.NP = false;
    }

    @Override // com.bytedance.sdk.openadsdk.common.ypP
    public void EW() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.lc.1
            @Override // java.lang.Runnable
            public void run() {
                lc lcVar = lc.this;
                if (lcVar.EW != null) {
                    lcVar.setVisibility(0);
                }
            }
        });
    }

    public void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, String str, int i, String str2, long j, boolean z, int i2, long j2) {
        if (getVisibility() != 8) {
            com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str, i, str2, SystemClock.elapsedRealtime() - j, z, i2, j2);
            super.NP();
        }
    }
}
