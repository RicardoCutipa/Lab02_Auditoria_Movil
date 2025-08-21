package com.bytedance.adsdk.NP.EW.EW;

import android.graphics.PointF;
import com.bytedance.adsdk.NP.EW.NP.EW;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class PS implements du, EW.InterfaceC0083EW {
    private final com.bytedance.adsdk.NP.seu EW;
    private final String NP;
    private com.bytedance.adsdk.NP.lc.NP.Wd Zd;
    private final com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> lc;

    public PS(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.lc.lc.EW ew, com.bytedance.adsdk.NP.lc.NP.dms dmsVar) {
        this.EW = seuVar;
        this.NP = dmsVar.EW();
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW = dmsVar.NP().EW();
        this.lc = EW;
        ew.EW(EW);
        EW.EW(this);
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.lc
    public void EW(List<lc> list, List<lc> list2) {
    }

    public com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> NP() {
        return this.lc;
    }

    private com.bytedance.adsdk.NP.lc.NP.Wd NP(com.bytedance.adsdk.NP.lc.NP.Wd wd) {
        List<com.bytedance.adsdk.NP.lc.EW> lc = wd.lc();
        boolean NP = wd.NP();
        int size = lc.size() - 1;
        int i = 0;
        while (size >= 0) {
            com.bytedance.adsdk.NP.lc.EW ew = lc.get(size);
            com.bytedance.adsdk.NP.lc.EW ew2 = lc.get(EW(size - 1, lc.size()));
            PointF lc2 = (size != 0 || NP) ? ew2.lc() : wd.EW();
            i = (((size != 0 || NP) ? ew2.NP() : lc2).equals(lc2) && ew.EW().equals(lc2) && !(!wd.NP() && size == 0 && size == lc.size() - 1)) ? i + 2 : i + 1;
            size--;
        }
        com.bytedance.adsdk.NP.lc.NP.Wd wd2 = this.Zd;
        if (wd2 == null || wd2.lc().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new com.bytedance.adsdk.NP.lc.EW());
            }
            this.Zd = new com.bytedance.adsdk.NP.lc.NP.Wd(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.Zd.EW(NP);
        return this.Zd;
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
    public void EW() {
        this.EW.invalidateSelf();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009c, code lost:
        if (r7 == (r0.size() - 1)) goto L23;
     */
    @Override // com.bytedance.adsdk.NP.EW.EW.du
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.adsdk.NP.lc.NP.Wd EW(com.bytedance.adsdk.NP.lc.NP.Wd r19) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.NP.EW.EW.PS.EW(com.bytedance.adsdk.NP.lc.NP.Wd):com.bytedance.adsdk.NP.lc.NP.Wd");
    }

    private static int NP(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    private static int EW(int i, int i2) {
        return i - (NP(i, i2) * i2);
    }
}
