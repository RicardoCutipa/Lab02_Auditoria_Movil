package com.bytedance.adsdk.NP.lc.NP;

import android.graphics.Paint;
import com.bytedance.adsdk.NP.EW.EW.fg;
import java.util.List;
/* loaded from: classes.dex */
public class UtC implements lc {
    private final boolean AJB;
    private final String EW;
    private final com.bytedance.adsdk.NP.lc.EW.NP NP;
    private final com.bytedance.adsdk.NP.lc.EW.EW Zd;
    private final com.bytedance.adsdk.NP.lc.EW.NP bTk;
    private final NP dZO;
    private final List<com.bytedance.adsdk.NP.lc.EW.NP> lc;
    private final com.bytedance.adsdk.NP.lc.EW.Zd oA;
    private final EW oIF;
    private final float seu;

    /* renamed from: com.bytedance.adsdk.NP.lc.NP.UtC$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] EW;
        static final /* synthetic */ int[] NP;

        static {
            int[] iArr = new int[NP.values().length];
            NP = iArr;
            try {
                iArr[NP.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                NP[NP.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                NP[NP.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[EW.values().length];
            EW = iArr2;
            try {
                iArr2[EW.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                EW[EW.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                EW[EW.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum EW {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap EW() {
            int i = AnonymousClass1.EW[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return Paint.Cap.SQUARE;
                }
                return Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* loaded from: classes.dex */
    public enum NP {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join EW() {
            int i = AnonymousClass1.NP[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return Paint.Join.ROUND;
                }
                return Paint.Join.MITER;
            }
            return Paint.Join.BEVEL;
        }
    }

    public UtC(String str, com.bytedance.adsdk.NP.lc.EW.NP np, List<com.bytedance.adsdk.NP.lc.EW.NP> list, com.bytedance.adsdk.NP.lc.EW.EW ew, com.bytedance.adsdk.NP.lc.EW.Zd zd, com.bytedance.adsdk.NP.lc.EW.NP np2, EW ew2, NP np3, float f, boolean z) {
        this.EW = str;
        this.NP = np;
        this.lc = list;
        this.Zd = ew;
        this.oA = zd;
        this.bTk = np2;
        this.oIF = ew2;
        this.dZO = np3;
        this.seu = f;
        this.AJB = z;
    }

    public boolean AJB() {
        return this.AJB;
    }

    @Override // com.bytedance.adsdk.NP.lc.NP.lc
    public com.bytedance.adsdk.NP.EW.EW.lc EW(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.oIF oif, com.bytedance.adsdk.NP.lc.lc.EW ew) {
        return new fg(seuVar, ew, this);
    }

    public com.bytedance.adsdk.NP.lc.EW.EW NP() {
        return this.Zd;
    }

    public com.bytedance.adsdk.NP.lc.EW.NP Zd() {
        return this.bTk;
    }

    public com.bytedance.adsdk.NP.lc.EW.NP bTk() {
        return this.NP;
    }

    public NP dZO() {
        return this.dZO;
    }

    public com.bytedance.adsdk.NP.lc.EW.Zd lc() {
        return this.oA;
    }

    public List<com.bytedance.adsdk.NP.lc.EW.NP> oA() {
        return this.lc;
    }

    public EW oIF() {
        return this.oIF;
    }

    public float seu() {
        return this.seu;
    }

    public String EW() {
        return this.EW;
    }
}
