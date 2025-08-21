package com.bytedance.adsdk.NP.EW.EW;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.NP.EW.NP.EW;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
/* loaded from: classes.dex */
public class Mw implements AJB, YB, dms, oA, EW.InterfaceC0083EW {
    private Zd AJB;
    private final Matrix EW = new Matrix();
    private final Path NP = new Path();
    private final com.bytedance.adsdk.NP.lc.lc.EW Zd;
    private final boolean bTk;
    private final com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> dZO;
    private final com.bytedance.adsdk.NP.seu lc;
    private final String oA;
    private final com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> oIF;
    private final com.bytedance.adsdk.NP.EW.NP.Mw seu;

    public Mw(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.lc.lc.EW ew, com.bytedance.adsdk.NP.lc.NP.ypP ypp) {
        this.lc = seuVar;
        this.Zd = ew;
        this.oA = ypp.EW();
        this.bTk = ypp.oA();
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW = ypp.NP().EW();
        this.oIF = EW;
        ew.EW(EW);
        EW.EW(this);
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW2 = ypp.lc().EW();
        this.dZO = EW2;
        ew.EW(EW2);
        EW2.EW(this);
        com.bytedance.adsdk.NP.EW.NP.Mw AJB = ypp.Zd().AJB();
        this.seu = AJB;
        AJB.EW(ew);
        AJB.EW(this);
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.AJB
    public void EW(ListIterator<lc> listIterator) {
        if (this.AJB != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.AJB = new Zd(this.lc, this.Zd, "Repeater", this.bTk, arrayList, null);
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.dms
    public Path Zd() {
        Path Zd = this.AJB.Zd();
        this.NP.reset();
        float floatValue = this.oIF.oIF().floatValue();
        float floatValue2 = this.dZO.oIF().floatValue();
        for (int i = ((int) floatValue) - 1; i >= 0; i--) {
            this.EW.set(this.seu.NP(i + floatValue2));
            this.NP.addPath(Zd, this.EW);
        }
        return this.NP;
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.lc
    public void EW(List<lc> list, List<lc> list2) {
        this.AJB.EW(list, list2);
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(Canvas canvas, Matrix matrix, int i) {
        float floatValue = this.oIF.oIF().floatValue();
        float floatValue2 = this.dZO.oIF().floatValue();
        float floatValue3 = this.seu.NP().oIF().floatValue() / 100.0f;
        float floatValue4 = this.seu.lc().oIF().floatValue() / 100.0f;
        for (int i2 = ((int) floatValue) - 1; i2 >= 0; i2--) {
            this.EW.set(matrix);
            float f = i2;
            this.EW.preConcat(this.seu.NP(f + floatValue2));
            this.AJB.EW(canvas, this.EW, (int) (i * com.bytedance.adsdk.NP.bTk.oA.EW(floatValue3, floatValue4, f / floatValue)));
        }
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(RectF rectF, Matrix matrix, boolean z) {
        this.AJB.EW(rectF, matrix, z);
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
    public void EW() {
        this.lc.invalidateSelf();
    }
}
