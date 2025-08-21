package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
/* loaded from: classes.dex */
public class lc {
    private static volatile lc EW;

    private lc() {
    }

    public static lc EW(Context context) {
        if (EW == null) {
            synchronized (lc.class) {
                try {
                    if (EW == null) {
                        EW = new lc();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public String NP(String str, String str2) {
        return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("ttopenadsdk", str, str2);
    }

    public int NP(String str, int i) {
        return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("ttopenadsdk", str, i);
    }

    public Long NP(String str, long j) {
        return Long.valueOf(com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("ttopenadsdk", str, j));
    }

    public void EW(String str, String str2) {
        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("ttopenadsdk", str, str2);
    }

    public void EW(String str, int i) {
        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("ttopenadsdk", str, Integer.valueOf(i));
    }

    public void EW(String str, long j) {
        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("ttopenadsdk", str, Long.valueOf(j));
    }
}
