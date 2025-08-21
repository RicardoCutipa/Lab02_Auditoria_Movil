package com.bytedance.adsdk.NP.EW.EW;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.NP.EW.NP.EW;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class Zd implements dms, oA, EW.InterfaceC0083EW {
    private List<dms> AJB;
    private final Paint EW;
    private final RectF NP;
    private com.bytedance.adsdk.NP.EW.NP.Mw YB;
    private final Path Zd;
    private final String bTk;
    private final List<lc> dZO;
    private final Matrix lc;
    private final RectF oA;
    private final boolean oIF;
    private final com.bytedance.adsdk.NP.seu seu;

    public Zd(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.lc.lc.EW ew, com.bytedance.adsdk.NP.lc.NP.Mw mw, com.bytedance.adsdk.NP.oIF oif) {
        this(seuVar, ew, mw.EW(), mw.lc(), EW(seuVar, oif, ew, mw.NP()), EW(mw.NP()));
    }

    private static List<lc> EW(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.oIF oif, com.bytedance.adsdk.NP.lc.lc.EW ew, List<com.bytedance.adsdk.NP.lc.NP.lc> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            lc EW = list.get(i).EW(seuVar, oif, ew);
            if (EW != null) {
                arrayList.add(EW);
            }
        }
        return arrayList;
    }

    private boolean oA() {
        int i = 0;
        for (int i2 = 0; i2 < this.dZO.size(); i2++) {
            if ((this.dZO.get(i2) instanceof oA) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public List<dms> NP() {
        if (this.AJB == null) {
            this.AJB = new ArrayList();
            for (int i = 0; i < this.dZO.size(); i++) {
                lc lcVar = this.dZO.get(i);
                if (lcVar instanceof dms) {
                    this.AJB.add((dms) lcVar);
                }
            }
        }
        return this.AJB;
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.dms
    public Path Zd() {
        this.lc.reset();
        com.bytedance.adsdk.NP.EW.NP.Mw mw = this.YB;
        if (mw != null) {
            this.lc.set(mw.Zd());
        }
        this.Zd.reset();
        if (this.oIF) {
            return this.Zd;
        }
        for (int size = this.dZO.size() - 1; size >= 0; size--) {
            lc lcVar = this.dZO.get(size);
            if (lcVar instanceof dms) {
                this.Zd.addPath(((dms) lcVar).Zd(), this.lc);
            }
        }
        return this.Zd;
    }

    public Matrix lc() {
        com.bytedance.adsdk.NP.EW.NP.Mw mw = this.YB;
        if (mw != null) {
            return mw.Zd();
        }
        this.lc.reset();
        return this.lc;
    }

    public Zd(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.lc.lc.EW ew, String str, boolean z, List<lc> list, com.bytedance.adsdk.NP.lc.EW.ypP ypp) {
        this.EW = new com.bytedance.adsdk.NP.EW.EW();
        this.NP = new RectF();
        this.lc = new Matrix();
        this.Zd = new Path();
        this.oA = new RectF();
        this.bTk = str;
        this.seu = seuVar;
        this.oIF = z;
        this.dZO = list;
        if (ypp != null) {
            com.bytedance.adsdk.NP.EW.NP.Mw AJB = ypp.AJB();
            this.YB = AJB;
            AJB.EW(ew);
            this.YB.EW(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            lc lcVar = list.get(size);
            if (lcVar instanceof AJB) {
                arrayList.add((AJB) lcVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((AJB) arrayList.get(size2)).EW(list.listIterator(list.size()));
        }
    }

    public static com.bytedance.adsdk.NP.lc.EW.ypP EW(List<com.bytedance.adsdk.NP.lc.NP.lc> list) {
        for (int i = 0; i < list.size(); i++) {
            com.bytedance.adsdk.NP.lc.NP.lc lcVar = list.get(i);
            if (lcVar instanceof com.bytedance.adsdk.NP.lc.EW.ypP) {
                return (com.bytedance.adsdk.NP.lc.EW.ypP) lcVar;
            }
        }
        return null;
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
    public void EW() {
        this.seu.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.lc
    public void EW(List<lc> list, List<lc> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.dZO.size());
        arrayList.addAll(list);
        for (int size = this.dZO.size() - 1; size >= 0; size--) {
            lc lcVar = this.dZO.get(size);
            lcVar.EW(arrayList, this.dZO.subList(0, size));
            arrayList.add(lcVar);
        }
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(Canvas canvas, Matrix matrix, int i) {
        if (this.oIF) {
            return;
        }
        this.lc.set(matrix);
        com.bytedance.adsdk.NP.EW.NP.Mw mw = this.YB;
        if (mw != null) {
            this.lc.preConcat(mw.Zd());
            i = (int) (((((this.YB.EW() == null ? 100 : this.YB.EW().oIF().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = this.seu.oIF() && oA() && i != 255;
        if (z) {
            this.NP.set(0.0f, 0.0f, 0.0f, 0.0f);
            EW(this.NP, this.lc, true);
            this.EW.setAlpha(i);
            com.bytedance.adsdk.NP.bTk.bTk.EW(canvas, this.NP, this.EW);
        }
        if (z) {
            i = 255;
        }
        for (int size = this.dZO.size() - 1; size >= 0; size--) {
            lc lcVar = this.dZO.get(size);
            if (lcVar instanceof oA) {
                ((oA) lcVar).EW(canvas, this.lc, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(RectF rectF, Matrix matrix, boolean z) {
        this.lc.set(matrix);
        com.bytedance.adsdk.NP.EW.NP.Mw mw = this.YB;
        if (mw != null) {
            this.lc.preConcat(mw.Zd());
        }
        this.oA.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.dZO.size() - 1; size >= 0; size--) {
            lc lcVar = this.dZO.get(size);
            if (lcVar instanceof oA) {
                ((oA) lcVar).EW(this.oA, this.lc, z);
                rectF.union(this.oA);
            }
        }
    }
}
