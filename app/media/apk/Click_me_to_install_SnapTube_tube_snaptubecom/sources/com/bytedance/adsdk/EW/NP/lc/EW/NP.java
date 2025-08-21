package com.bytedance.adsdk.EW.NP.lc.EW;

import com.bytedance.adsdk.EW.NP.NP.EW.fg;
import java.util.Deque;
/* loaded from: classes.dex */
public class NP extends bTk {
    @Override // com.bytedance.adsdk.EW.NP.lc.EW.bTk
    public int EW(String str, int i, Deque<com.bytedance.adsdk.EW.NP.NP.EW> deque, com.bytedance.adsdk.EW.NP.lc.EW ew) {
        if ('\'' != EW(i, str)) {
            return ew.EW(str, i, deque);
        }
        int i2 = i + 1;
        int length = str.length();
        int i3 = i2;
        while (i3 < length && EW(i3, str) != '\'') {
            i3++;
        }
        if (EW(i3, str) == '\'') {
            deque.push(new fg(str.substring(i2, i3)));
            return i3 + 1;
        }
        throw new com.bytedance.adsdk.EW.EW.EW("String expression not surrounded by '", str.substring(i));
    }
}
