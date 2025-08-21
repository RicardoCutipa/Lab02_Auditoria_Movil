package com.bytedance.adsdk.NP.lc.lc;

import com.bytedance.adsdk.NP.lc.EW.AJB;
import com.bytedance.adsdk.NP.lc.EW.YB;
import com.bytedance.adsdk.NP.lc.EW.ypP;
import java.util.List;
import java.util.Locale;
/* loaded from: classes.dex */
public class oA {
    private final int AJB;
    private final List<com.bytedance.adsdk.NP.lc.NP.lc> EW;
    private final float Jjt;
    private final float Mw;
    private final com.bytedance.adsdk.NP.oIF NP;
    private final AJB PS;
    private final boolean Ps;
    private final YB UtC;
    private final float Wd;
    private final int YB;
    private final long Zd;
    private final long bTk;
    private final List<com.bytedance.adsdk.NP.lc.NP.dZO> dZO;
    private final float dms;
    private final com.bytedance.adsdk.NP.lc.EW.NP du;
    private final com.bytedance.adsdk.NP.oA.AJB fH;
    private final List<com.bytedance.adsdk.NP.oIF.EW<Float>> fg;
    private final String lc;
    private final EW oA;
    private final String oIF;
    private final NP phC;
    private final com.bytedance.adsdk.NP.lc.NP.EW rHn;
    private final ypP seu;
    private final int ypP;

    /* loaded from: classes.dex */
    public enum EW {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* loaded from: classes.dex */
    public enum NP {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public oA(List<com.bytedance.adsdk.NP.lc.NP.lc> list, com.bytedance.adsdk.NP.oIF oif, String str, long j, EW ew, long j2, String str2, List<com.bytedance.adsdk.NP.lc.NP.dZO> list2, ypP ypp, int i, int i2, int i3, float f, float f2, float f3, float f4, AJB ajb, YB yb, List<com.bytedance.adsdk.NP.oIF.EW<Float>> list3, NP np, com.bytedance.adsdk.NP.lc.EW.NP np2, boolean z, com.bytedance.adsdk.NP.lc.NP.EW ew2, com.bytedance.adsdk.NP.oA.AJB ajb2) {
        this.EW = list;
        this.NP = oif;
        this.lc = str;
        this.Zd = j;
        this.oA = ew;
        this.bTk = j2;
        this.oIF = str2;
        this.dZO = list2;
        this.seu = ypp;
        this.AJB = i;
        this.YB = i2;
        this.ypP = i3;
        this.dms = f;
        this.Wd = f2;
        this.Jjt = f3;
        this.Mw = f4;
        this.PS = ajb;
        this.UtC = yb;
        this.fg = list3;
        this.phC = np;
        this.du = np2;
        this.Ps = z;
        this.rHn = ew2;
        this.fH = ajb2;
    }

    public List<com.bytedance.adsdk.NP.lc.NP.dZO> AJB() {
        return this.dZO;
    }

    public com.bytedance.adsdk.NP.oIF EW() {
        return this.NP;
    }

    public ypP Jjt() {
        return this.seu;
    }

    public int Mw() {
        return this.ypP;
    }

    public float NP() {
        return this.dms;
    }

    public int PS() {
        return this.YB;
    }

    public boolean Ps() {
        return this.Ps;
    }

    public int UtC() {
        return this.AJB;
    }

    public List<com.bytedance.adsdk.NP.lc.NP.lc> Wd() {
        return this.EW;
    }

    public EW YB() {
        return this.oA;
    }

    public List<com.bytedance.adsdk.NP.oIF.EW<Float>> Zd() {
        return this.fg;
    }

    public String bTk() {
        return this.lc;
    }

    public float dZO() {
        return this.Jjt;
    }

    public long dms() {
        return this.bTk;
    }

    public AJB du() {
        return this.PS;
    }

    public com.bytedance.adsdk.NP.oA.AJB fH() {
        return this.fH;
    }

    public YB fg() {
        return this.UtC;
    }

    public float lc() {
        return this.Wd / this.NP.PS();
    }

    public long oA() {
        return this.Zd;
    }

    public String oIF() {
        return this.oIF;
    }

    public com.bytedance.adsdk.NP.lc.EW.NP phC() {
        return this.du;
    }

    public com.bytedance.adsdk.NP.lc.NP.EW rHn() {
        return this.rHn;
    }

    public float seu() {
        return this.Mw;
    }

    public String toString() {
        return EW("");
    }

    public NP ypP() {
        return this.phC;
    }

    public String EW(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(bTk());
        sb.append("\n");
        oA EW2 = this.NP.EW(dms());
        if (EW2 != null) {
            sb.append("\t\tParents: ");
            sb.append(EW2.bTk());
            oA EW3 = this.NP.EW(EW2.dms());
            while (EW3 != null) {
                sb.append("->");
                sb.append(EW3.bTk());
                EW3 = this.NP.EW(EW3.dms());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!AJB().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(AJB().size());
            sb.append("\n");
        }
        if (UtC() != 0 && PS() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(UtC()), Integer.valueOf(PS()), Integer.valueOf(Mw())));
        }
        if (!this.EW.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (com.bytedance.adsdk.NP.lc.NP.lc lcVar : this.EW) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(lcVar);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
