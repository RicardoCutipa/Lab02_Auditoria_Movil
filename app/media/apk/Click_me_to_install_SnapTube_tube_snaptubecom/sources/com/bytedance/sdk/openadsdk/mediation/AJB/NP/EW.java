package com.bytedance.sdk.openadsdk.mediation.AJB.NP;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class EW implements NP {
    private final String EW = EW.class.getSimpleName();
    private long NP;
    private String Zd;
    private long lc;

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public void AJB() {
        this.lc = System.currentTimeMillis();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public boolean Jjt() {
        String str = this.Zd;
        String str2 = com.bytedance.sdk.openadsdk.mediation.dZO.EW.lc;
        boolean equals = TextUtils.equals(str, str2);
        String str3 = this.EW;
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(str3, "canUploadInitDuration = " + equals + " when sessionId = " + str2 + " Stored sessionId = " + this.Zd);
        if (!equals) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public boolean Wd() {
        return TextUtils.isEmpty(this.Zd);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public long YB() {
        long j = this.lc - this.NP;
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(this.EW, "InitMethodDuration = ".concat(String.valueOf(j)));
        return j;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public long dms() {
        long currentTimeMillis = System.currentTimeMillis() - this.NP;
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(this.EW, "SplashFillDuration = ".concat(String.valueOf(currentTimeMillis)));
        return currentTimeMillis;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public void oA(String str) {
        this.Zd = str;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public void seu() {
        this.NP = System.currentTimeMillis();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.AJB.NP.NP
    public long ypP() {
        long currentTimeMillis = System.currentTimeMillis() - this.NP;
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(this.EW, "SplashRequestDuration = ".concat(String.valueOf(currentTimeMillis)));
        return currentTimeMillis;
    }
}
