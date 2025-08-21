package com.bytedance.sdk.openadsdk.Wd.lc;
/* loaded from: classes.dex */
class Zd implements NP {
    private static volatile Zd EW;

    private Zd() {
    }

    @Override // com.bytedance.sdk.openadsdk.Wd.lc.NP
    public void EW(com.bytedance.sdk.openadsdk.Wd.NP np) {
    }

    @Override // com.bytedance.sdk.openadsdk.Wd.lc.NP
    public void EW(com.bytedance.sdk.openadsdk.Wd.NP np, boolean z) {
    }

    public static Zd EW() {
        if (EW == null) {
            synchronized (Zd.class) {
                try {
                    if (EW == null) {
                        EW = new Zd();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }
}
