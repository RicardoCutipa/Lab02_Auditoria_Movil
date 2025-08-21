package com.bytedance.sdk.component.seu.EW;
/* loaded from: classes.dex */
public class EW {
    private static volatile EW NP;
    private volatile NP EW;

    private EW() {
    }

    public static EW EW() {
        if (NP == null) {
            synchronized (EW.class) {
                try {
                    if (NP == null) {
                        NP = new EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    public NP NP() {
        return this.EW;
    }

    public void EW(NP np) {
        this.EW = np;
    }
}
