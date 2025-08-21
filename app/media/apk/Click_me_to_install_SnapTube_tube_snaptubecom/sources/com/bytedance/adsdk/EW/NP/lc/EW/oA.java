package com.bytedance.adsdk.EW.NP.lc.EW;

import java.util.Deque;
/* loaded from: classes.dex */
public class oA extends bTk {
    @Override // com.bytedance.adsdk.EW.NP.lc.EW.bTk
    public int EW(String str, int i, Deque<com.bytedance.adsdk.EW.NP.NP.EW> deque, com.bytedance.adsdk.EW.NP.lc.EW ew) {
        char EW;
        int i2 = i;
        while (true) {
            EW = EW(i2, str);
            if (!com.bytedance.adsdk.EW.NP.oA.EW.NP(EW) && !com.bytedance.adsdk.EW.NP.oA.EW.lc(EW)) {
                break;
            }
            i2++;
        }
        if (EW != '(') {
            return ew.EW(str, i, deque);
        }
        deque.push(new com.bytedance.adsdk.EW.NP.NP.EW.AJB(str.substring(i, i2)));
        return i2 + 1;
    }
}
