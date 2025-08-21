package com.bytedance.adsdk.EW.NP.lc.EW;

import com.bytedance.adsdk.EW.NP.NP.EW.phC;
import java.util.Deque;
/* loaded from: classes.dex */
public class Zd extends bTk {
    @Override // com.bytedance.adsdk.EW.NP.lc.EW.bTk
    public int EW(String str, int i, Deque<com.bytedance.adsdk.EW.NP.NP.EW> deque, com.bytedance.adsdk.EW.NP.lc.EW ew) {
        if ('(' != EW(i, str)) {
            return ew.EW(str, i, deque);
        }
        deque.push(new phC(com.bytedance.adsdk.EW.NP.Zd.Zd.LEFT_PAREN));
        return i + 1;
    }
}
