package com.bytedance.adsdk.NP.lc.NP;

import com.bytedance.adsdk.NP.EW.EW.phC;
/* loaded from: classes.dex */
public class du implements lc {
    private final String EW;
    private final EW NP;
    private final com.bytedance.adsdk.NP.lc.EW.NP Zd;
    private final boolean bTk;
    private final com.bytedance.adsdk.NP.lc.EW.NP lc;
    private final com.bytedance.adsdk.NP.lc.EW.NP oA;

    /* loaded from: classes.dex */
    public enum EW {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static EW EW(int i) {
            if (i != 1) {
                if (i == 2) {
                    return INDIVIDUALLY;
                }
                throw new IllegalArgumentException("Unknown trim path type ".concat(String.valueOf(i)));
            }
            return SIMULTANEOUSLY;
        }
    }

    public du(String str, EW ew, com.bytedance.adsdk.NP.lc.EW.NP np, com.bytedance.adsdk.NP.lc.EW.NP np2, com.bytedance.adsdk.NP.lc.EW.NP np3, boolean z) {
        this.EW = str;
        this.NP = ew;
        this.lc = np;
        this.Zd = np2;
        this.oA = np3;
        this.bTk = z;
    }

    public String EW() {
        return this.EW;
    }

    public EW NP() {
        return this.NP;
    }

    public com.bytedance.adsdk.NP.lc.EW.NP Zd() {
        return this.lc;
    }

    public boolean bTk() {
        return this.bTk;
    }

    public com.bytedance.adsdk.NP.lc.EW.NP lc() {
        return this.Zd;
    }

    public com.bytedance.adsdk.NP.lc.EW.NP oA() {
        return this.oA;
    }

    public String toString() {
        return "Trim Path: {start: " + this.lc + ", end: " + this.Zd + ", offset: " + this.oA + "}";
    }

    @Override // com.bytedance.adsdk.NP.lc.NP.lc
    public com.bytedance.adsdk.NP.EW.EW.lc EW(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.oIF oif, com.bytedance.adsdk.NP.lc.lc.EW ew) {
        return new phC(ew, this);
    }
}
