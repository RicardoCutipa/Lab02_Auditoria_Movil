package com.bytedance.adsdk.EW.NP.lc.EW;

import java.util.Deque;
/* loaded from: classes.dex */
public abstract class bTk {
    public char EW(int i, String str) {
        if (i >= str.length()) {
            return (char) 26;
        }
        return str.charAt(i);
    }

    public abstract int EW(String str, int i, Deque<com.bytedance.adsdk.EW.NP.NP.EW> deque, com.bytedance.adsdk.EW.NP.lc.EW ew);

    public int NP(int i, String str) {
        while (com.bytedance.adsdk.EW.NP.oA.EW.EW(EW(i, str))) {
            i++;
        }
        return i;
    }
}
