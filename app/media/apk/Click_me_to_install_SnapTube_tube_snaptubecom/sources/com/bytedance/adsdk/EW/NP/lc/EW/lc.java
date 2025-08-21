package com.bytedance.adsdk.EW.NP.lc.EW;

import com.bytedance.adsdk.EW.NP.NP.EW.rHn;
import java.util.Deque;
/* loaded from: classes.dex */
public class lc extends bTk {
    @Override // com.bytedance.adsdk.EW.NP.lc.EW.bTk
    public int EW(String str, int i, Deque<com.bytedance.adsdk.EW.NP.NP.EW> deque, com.bytedance.adsdk.EW.NP.lc.EW ew) {
        if (!com.bytedance.adsdk.EW.NP.oA.EW.NP(EW(i, str))) {
            return ew.EW(str, i, deque);
        }
        return EW(str, i, deque);
    }

    private int EW(String str, int i, Deque<com.bytedance.adsdk.EW.NP.NP.EW> deque) {
        int i2;
        int i3 = 0;
        while (true) {
            i2 = i3 + i;
            char EW = EW(i2, str);
            if (!com.bytedance.adsdk.EW.NP.oA.EW.NP(EW) && !com.bytedance.adsdk.EW.NP.oA.EW.lc(EW) && '.' != EW && '[' != EW && ']' != EW && '_' != EW && '-' != EW) {
                break;
            }
            i3++;
        }
        String substring = str.substring(i, i2);
        if (com.bytedance.adsdk.EW.NP.Zd.EW.EW(substring) != null) {
            deque.push(new com.bytedance.adsdk.EW.NP.NP.EW.oIF(substring));
        } else {
            deque.push(new rHn(substring));
        }
        return i2;
    }
}
