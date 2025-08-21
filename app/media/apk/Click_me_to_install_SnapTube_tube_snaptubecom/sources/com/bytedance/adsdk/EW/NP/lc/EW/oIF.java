package com.bytedance.adsdk.EW.NP.lc.EW;

import com.bytedance.adsdk.EW.NP.NP.EW.Jjt;
import java.util.Deque;
/* loaded from: classes.dex */
public class oIF extends bTk {
    private boolean EW(String str, int i, Deque<com.bytedance.adsdk.EW.NP.NP.EW> deque) {
        if ('-' == EW(i, str)) {
            if (deque.peek() == null || com.bytedance.adsdk.EW.NP.Zd.lc.EW(deque.peek().EW())) {
                if (com.bytedance.adsdk.EW.NP.oA.EW.lc(EW(i + 1, str))) {
                    return true;
                }
                throw new IllegalArgumentException("Unrecognized - symbol, not a negative number or operator, problem range:" + str.substring(0, i));
            }
            return false;
        }
        return com.bytedance.adsdk.EW.NP.oA.EW.lc(EW(i, str));
    }

    @Override // com.bytedance.adsdk.EW.NP.lc.EW.bTk
    public int EW(String str, int i, Deque<com.bytedance.adsdk.EW.NP.NP.EW> deque, com.bytedance.adsdk.EW.NP.lc.EW ew) {
        char EW;
        if (!EW(str, i, deque)) {
            return ew.EW(str, i, deque);
        }
        int i2 = EW(i, str) == '-' ? i + 1 : i;
        boolean z = false;
        while (true) {
            EW = EW(i2, str);
            if (com.bytedance.adsdk.EW.NP.oA.EW.lc(EW) || (!z && EW == '.')) {
                i2++;
                if (EW == '.') {
                    z = true;
                }
            }
        }
        if (EW != '.') {
            deque.push(new Jjt(str.substring(i, i2)));
            return i2;
        }
        throw new IllegalArgumentException("Illegal negative number format, problem interval:" + str.substring(i, i2));
    }
}
