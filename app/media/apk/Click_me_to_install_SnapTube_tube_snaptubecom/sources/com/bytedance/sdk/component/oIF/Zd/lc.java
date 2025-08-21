package com.bytedance.sdk.component.oIF.Zd;
/* loaded from: classes.dex */
public class lc {
    private EW EW;
    private NP NP;

    /* loaded from: classes.dex */
    public enum EW {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    /* loaded from: classes.dex */
    public interface NP {
    }

    /* renamed from: com.bytedance.sdk.component.oIF.Zd.lc$lc  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0123lc {
        private static final lc EW = new lc();
    }

    public static void EW(EW ew) {
        synchronized (lc.class) {
            C0123lc.EW.EW = ew;
        }
    }

    private lc() {
        this.EW = EW.OFF;
        this.NP = new com.bytedance.sdk.component.oIF.Zd.NP();
    }
}
