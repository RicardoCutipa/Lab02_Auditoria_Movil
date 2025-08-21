package com.bytedance.sdk.component.bTk.NP.EW.lc;

import com.bytedance.sdk.component.bTk.NP.EW.dZO;
import com.bytedance.sdk.component.bTk.NP.EW.oA;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public class NP {
    public static void EW(AtomicLong atomicLong, int i) {
        oA Mw = dZO.oIF().Mw();
        if (Mw != null && Mw.oIF() && atomicLong != null) {
            atomicLong.getAndAdd(i);
        }
    }
}
