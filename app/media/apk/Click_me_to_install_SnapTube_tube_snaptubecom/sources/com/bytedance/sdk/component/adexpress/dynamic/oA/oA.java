package com.bytedance.sdk.component.adexpress.dynamic.oA;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.NP.dms;
import com.bytedance.sdk.component.adexpress.dynamic.oA.NP;
import com.mbridge.msdk.MBridgeConstans;
import java.util.List;
/* loaded from: classes.dex */
public class oA {
    public com.bytedance.sdk.component.adexpress.dynamic.Zd.NP EW;
    protected NP NP;
    private EW Zd;
    private com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO lc;

    /* loaded from: classes.dex */
    public static class EW {
        float EW;
        float NP;
        float lc;
    }

    public oA(double d, int i, double d2, String str, dms dmsVar) {
        this.NP = new NP(d, i, d2, str, dmsVar);
    }

    public void EW(EW ew) {
        this.Zd = ew;
    }

    public void EW() {
        this.NP.EW();
    }

    public void EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo, float f, float f2) {
        if (dzo != null) {
            this.lc = dzo;
        }
        com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo2 = this.lc;
        float dZO = dzo2.dZO();
        float seu = dzo2.seu();
        float f3 = TextUtils.equals(dzo2.AJB().oA().PVN(), "fixed") ? seu : 65536.0f;
        this.NP.EW();
        this.NP.lc(dzo2, dZO, f3);
        NP.lc EW2 = this.NP.EW(dzo2);
        com.bytedance.sdk.component.adexpress.dynamic.Zd.NP np = new com.bytedance.sdk.component.adexpress.dynamic.Zd.NP();
        np.EW = f;
        np.NP = f2;
        if (EW2 != null) {
            dZO = EW2.EW;
        }
        np.lc = dZO;
        if (EW2 != null) {
            seu = EW2.NP;
        }
        np.Zd = seu;
        np.oA = "root";
        np.seu = 1280.0f;
        np.bTk = dzo2;
        dzo2.lc(f);
        np.bTk.Zd(np.NP);
        np.bTk.oA(np.lc);
        np.bTk.bTk(np.Zd);
        com.bytedance.sdk.component.adexpress.dynamic.Zd.NP EW3 = EW(np, 0.0f);
        this.EW = EW3;
        EW(EW3);
    }

    public void EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.NP np) {
        if (np == null) {
            return;
        }
        np.bTk.AJB().NP();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.Zd.NP>> list = np.oIF;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<com.bytedance.sdk.component.adexpress.dynamic.Zd.NP> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                for (com.bytedance.sdk.component.adexpress.dynamic.Zd.NP np2 : list2) {
                    EW(np2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.adexpress.dynamic.Zd.NP EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.NP r37, float r38) {
        /*
            Method dump skipped, instructions count: 1014
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.oA.oA.EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.NP, float):com.bytedance.sdk.component.adexpress.dynamic.Zd.NP");
    }

    private com.bytedance.sdk.component.adexpress.dynamic.Zd.seu EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk btk, NP.lc lcVar, NP.lc lcVar2) {
        float Dz = btk.Dz();
        float ds = btk.ds();
        float oKG = btk.oKG();
        float Fs = btk.Fs();
        boolean OfG = btk.OfG();
        boolean AVU = btk.AVU();
        boolean sq = btk.sq();
        boolean QK = btk.QK();
        if (!OfG) {
            if (AVU) {
                float f = this.Zd.EW;
                Dz = ((f != 0.0f ? Math.min(f, lcVar.EW) : lcVar.EW) - oKG) - lcVar2.EW;
            } else {
                Dz = 0.0f;
            }
        }
        if (!sq) {
            if (QK) {
                float f2 = this.Zd.NP;
                if (f2 == 0.0f) {
                    f2 = lcVar.NP;
                }
                ds = (f2 - Fs) - lcVar2.NP;
            } else {
                ds = 0.0f;
            }
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.Zd.seu(Dz, ds);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.Zd.seu EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.NP np, com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk btk, float f, float f2) {
        float f3;
        float f4;
        float f5 = np.EW;
        float f6 = np.NP;
        float Dz = btk.Dz();
        float ds = btk.ds();
        float oKG = btk.oKG();
        float Fs = btk.Fs();
        boolean OfG = btk.OfG();
        boolean AVU = btk.AVU();
        boolean sq = btk.sq();
        boolean QK = btk.QK();
        String eUA = btk.eUA();
        float f7 = np.lc;
        float f8 = np.Zd;
        if (TextUtils.equals(eUA, MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
            if (OfG) {
                f5 = np.EW + Dz;
            } else if (AVU) {
                f5 = ((np.EW + f7) - oKG) - f;
            }
            if (sq) {
                f4 = np.NP;
                f6 = f4 + ds;
            } else if (QK) {
                f3 = np.NP;
                f6 = ((f3 + f8) - Fs) - f2;
            }
        } else if (TextUtils.equals(eUA, "1")) {
            f5 = np.EW + ((f7 - f) / 2.0f);
            if (sq) {
                f4 = np.NP;
                f6 = f4 + ds;
            } else if (QK) {
                f3 = np.NP;
                f6 = ((f3 + f8) - Fs) - f2;
            }
        } else if (TextUtils.equals(eUA, MBridgeConstans.API_REUQEST_CATEGORY_APP)) {
            f6 = np.NP + ((f8 - f2) / 2.0f);
            if (OfG) {
                f5 = np.EW + Dz;
            } else if (AVU) {
                f5 = ((np.EW + f7) - oKG) - f;
            }
        } else if (TextUtils.equals(eUA, "3")) {
            f5 = np.EW + ((f7 - f) / 2.0f);
            f6 = np.NP + ((f8 - f2) / 2.0f);
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.Zd.seu(f5, f6);
    }
}
