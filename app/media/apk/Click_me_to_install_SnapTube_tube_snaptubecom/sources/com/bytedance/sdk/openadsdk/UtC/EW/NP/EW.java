package com.bytedance.sdk.openadsdk.UtC.EW.NP;

import com.bytedance.sdk.openadsdk.core.PS;
/* loaded from: classes.dex */
public class EW {
    private static volatile EW NP;
    private String EW = "";

    private EW() {
    }

    public static EW EW() {
        if (NP == null) {
            synchronized (EW.class) {
                try {
                    if (NP == null) {
                        NP = new EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    public String NP() {
        if (PS.Zd().MsH("gaid")) {
            return this.EW;
        }
        return "";
    }

    public void EW(String str) {
        this.EW = str;
    }
}
