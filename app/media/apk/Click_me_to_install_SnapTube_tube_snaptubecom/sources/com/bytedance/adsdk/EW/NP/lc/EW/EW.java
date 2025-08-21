package com.bytedance.adsdk.EW.NP.lc.EW;

import com.bytedance.adsdk.EW.NP.NP.EW.phC;
import java.util.Deque;
/* loaded from: classes.dex */
public class EW extends bTk {
    @Override // com.bytedance.adsdk.EW.NP.lc.EW.bTk
    public int EW(String str, int i, Deque<com.bytedance.adsdk.EW.NP.NP.EW> deque, com.bytedance.adsdk.EW.NP.lc.EW ew) {
        if (',' != EW(i, str)) {
            return ew.EW(str, i, deque);
        }
        deque.push(new phC(com.bytedance.adsdk.EW.NP.Zd.Zd.COMMA));
        return i + 1;
    }
}
