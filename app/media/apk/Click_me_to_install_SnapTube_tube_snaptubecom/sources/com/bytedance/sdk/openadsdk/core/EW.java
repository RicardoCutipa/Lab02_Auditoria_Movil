package com.bytedance.sdk.openadsdk.core;

import android.util.Base64;
/* loaded from: classes.dex */
public final class EW {
    private static final String EW = lc();
    private static final String NP = PS.Zd().lc();

    public static String EW() {
        return new String(Base64.decode(EW, 0)).substring(2);
    }

    public static String NP() {
        return new String(Base64.decode(NP, 0)).substring(2);
    }

    private static String lc() {
        char[] cArr = {203, 182, 168, 176, 207, 148, 149, 178, 205, 182, 149, 166, 134, 178, 184, 176, 206, 174, 187, 178, 150, 185, 167, 166};
        char[] cArr2 = new char[24];
        for (int i = 23; i >= 0; i--) {
            cArr2[23 - i] = (char) (cArr[i] ^ 255);
        }
        return new String(cArr2);
    }
}
