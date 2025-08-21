package com.bytedance.sdk.openadsdk.mediation.bTk;

import android.annotation.SuppressLint;
import com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd;
/* loaded from: classes.dex */
public class EW {
    @SuppressLint({"StaticFieldLeak"})
    private static volatile EW EW;
    private Zd NP;
    private Zd Zd;
    private Zd lc;

    private EW() {
        Zd EW2 = com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().EW();
        this.NP = EW2;
        EW2.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().AJB());
        Zd NP = com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().NP();
        this.lc = NP;
        NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().YB());
        Zd lc = com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().lc();
        this.Zd = lc;
        lc.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().AJB());
    }

    public static EW EW() {
        if (EW == null) {
            synchronized (EW.class) {
                try {
                    if (EW == null) {
                        EW = new EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public Zd NP() {
        return this.NP;
    }

    public Zd Zd() {
        return this.Zd;
    }

    public Zd lc() {
        return this.lc;
    }
}
