package com.bytedance.adsdk.EW.NP.lc.EW;

import com.bytedance.adsdk.EW.NP.NP.EW.Mw;
import java.util.Deque;
/* loaded from: classes.dex */
public class dZO extends bTk {
    @Override // com.bytedance.adsdk.EW.NP.lc.EW.bTk
    public int EW(String str, int i, Deque<com.bytedance.adsdk.EW.NP.NP.EW> deque, com.bytedance.adsdk.EW.NP.lc.EW ew) {
        if (!com.bytedance.adsdk.EW.NP.oA.EW.Zd(EW(i, str))) {
            return ew.EW(str, i, deque);
        }
        int i2 = i + 1;
        String str2 = new String(new char[]{EW(i, str), EW(i2, str)});
        if (com.bytedance.adsdk.EW.NP.Zd.lc.EW(str2) != null) {
            deque.push(new Mw(com.bytedance.adsdk.EW.NP.Zd.lc.EW(str2)));
            return i + 2;
        }
        String valueOf = String.valueOf(EW(i, str));
        if (com.bytedance.adsdk.EW.NP.Zd.lc.EW(valueOf) != null) {
            deque.push(new Mw(com.bytedance.adsdk.EW.NP.Zd.lc.EW(valueOf)));
            return i2;
        }
        throw new IllegalArgumentException("Unrecognized:" + valueOf + "examine:" + str.substring(0, i));
    }
}
