package com.bytedance.sdk.component.bTk.EW.bTk;

import com.bytedance.sdk.component.bTk.EW.dZO;
/* loaded from: classes.dex */
public class EW {
    private static volatile NP EW;

    public static NP EW() {
        if (EW == null) {
            synchronized (NP.class) {
                try {
                    if (EW == null) {
                        EW = new lc(dZO.oIF().bTk(), new bTk(dZO.oIF().bTk()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }
}
