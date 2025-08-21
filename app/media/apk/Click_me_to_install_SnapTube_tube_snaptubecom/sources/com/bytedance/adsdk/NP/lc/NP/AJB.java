package com.bytedance.adsdk.NP.lc.NP;

import android.graphics.PointF;
/* loaded from: classes.dex */
public class AJB implements lc {
    private final boolean AJB;
    private final String EW;
    private final EW NP;
    private final boolean YB;
    private final com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> Zd;
    private final com.bytedance.adsdk.NP.lc.EW.NP bTk;
    private final com.bytedance.adsdk.NP.lc.EW.NP dZO;
    private final com.bytedance.adsdk.NP.lc.EW.NP lc;
    private final com.bytedance.adsdk.NP.lc.EW.NP oA;
    private final com.bytedance.adsdk.NP.lc.EW.NP oIF;
    private final com.bytedance.adsdk.NP.lc.EW.NP seu;

    /* loaded from: classes.dex */
    public enum EW {
        STAR(1),
        POLYGON(2);
        
        private final int lc;

        EW(int i) {
            this.lc = i;
        }

        public static EW EW(int i) {
            EW[] values;
            for (EW ew : values()) {
                if (ew.lc == i) {
                    return ew;
                }
            }
            return null;
        }
    }

    public AJB(String str, EW ew, com.bytedance.adsdk.NP.lc.EW.NP np, com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> dmsVar, com.bytedance.adsdk.NP.lc.EW.NP np2, com.bytedance.adsdk.NP.lc.EW.NP np3, com.bytedance.adsdk.NP.lc.EW.NP np4, com.bytedance.adsdk.NP.lc.EW.NP np5, com.bytedance.adsdk.NP.lc.EW.NP np6, boolean z, boolean z2) {
        this.EW = str;
        this.NP = ew;
        this.lc = np;
        this.Zd = dmsVar;
        this.oA = np2;
        this.bTk = np3;
        this.oIF = np4;
        this.dZO = np5;
        this.seu = np6;
        this.AJB = z;
        this.YB = z2;
    }

    public boolean AJB() {
        return this.AJB;
    }

    public String EW() {
        return this.EW;
    }

    public EW NP() {
        return this.NP;
    }

    public boolean YB() {
        return this.YB;
    }

    public com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> Zd() {
        return this.Zd;
    }

    public com.bytedance.adsdk.NP.lc.EW.NP bTk() {
        return this.bTk;
    }

    public com.bytedance.adsdk.NP.lc.EW.NP dZO() {
        return this.dZO;
    }

    public com.bytedance.adsdk.NP.lc.EW.NP lc() {
        return this.lc;
    }

    public com.bytedance.adsdk.NP.lc.EW.NP oA() {
        return this.oA;
    }

    public com.bytedance.adsdk.NP.lc.EW.NP oIF() {
        return this.oIF;
    }

    public com.bytedance.adsdk.NP.lc.EW.NP seu() {
        return this.seu;
    }

    @Override // com.bytedance.adsdk.NP.lc.NP.lc
    public com.bytedance.adsdk.NP.EW.EW.lc EW(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.oIF oif, com.bytedance.adsdk.NP.lc.lc.EW ew) {
        return new com.bytedance.adsdk.NP.EW.EW.Wd(seuVar, ew, this);
    }
}
