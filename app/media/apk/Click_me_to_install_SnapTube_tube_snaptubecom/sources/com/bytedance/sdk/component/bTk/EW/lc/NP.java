package com.bytedance.sdk.component.bTk.EW.lc;

import com.bytedance.sdk.component.bTk.EW.dZO;
import com.bytedance.sdk.component.bTk.EW.oA;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public class NP {
    public static void EW(AtomicLong atomicLong, int i) {
        oA PS = dZO.oIF().PS();
        if (PS != null && PS.oIF() && atomicLong != null) {
            atomicLong.getAndAdd(i);
        }
    }
}
