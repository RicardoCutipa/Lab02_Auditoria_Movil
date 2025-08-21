package com.bytedance.sdk.openadsdk.core.seu;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class phC implements com.bytedance.sdk.openadsdk.core.ypP.oA.lc {
    private String bTk;
    private long EW = 0;
    private long NP = 0;
    private int lc = 0;
    private String Zd = null;
    private String oA = null;
    private final AtomicBoolean oIF = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.lc
    public void EW(String str) {
        this.bTk = str;
        this.EW = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.lc
    public void NP(String str) {
        this.oA = str;
        this.NP = SystemClock.elapsedRealtime();
        this.oIF.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ypP.oA.lc
    public void EW(int i, String str, String str2) {
        this.lc = i;
        this.Zd = str;
        this.oA = str2;
        this.NP = SystemClock.elapsedRealtime();
        this.oIF.set(false);
    }

    public void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, String str) {
        if (this.oIF.get()) {
            com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, false, str, "success", this.NP - this.EW, this.oA, this.bTk, 0, null);
        } else {
            com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, false, str, "fail", this.NP - this.EW, this.oA, this.bTk, this.lc, this.Zd);
        }
    }
}
