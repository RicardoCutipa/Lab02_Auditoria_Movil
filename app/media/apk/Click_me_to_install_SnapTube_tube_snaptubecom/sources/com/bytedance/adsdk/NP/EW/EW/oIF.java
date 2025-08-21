package com.bytedance.adsdk.NP.EW.EW;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.NP.EW.NP.EW;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class oIF implements YB, oA, EW.InterfaceC0083EW {
    private com.bytedance.adsdk.NP.EW.NP.EW<ColorFilter, ColorFilter> AJB;
    float EW;
    private final Path NP;
    private final com.bytedance.adsdk.NP.seu YB;
    private final com.bytedance.adsdk.NP.lc.lc.EW Zd;
    private final boolean bTk;
    private final com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> dZO;
    private com.bytedance.adsdk.NP.EW.NP.lc dms;
    private final Paint lc;
    private final String oA;
    private final List<dms> oIF;
    private final com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> seu;
    private com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> ypP;

    public oIF(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.lc.lc.EW ew, com.bytedance.adsdk.NP.lc.NP.Jjt jjt) {
        Path path = new Path();
        this.NP = path;
        this.lc = new com.bytedance.adsdk.NP.EW.EW(1);
        this.oIF = new ArrayList();
        this.Zd = ew;
        this.oA = jjt.EW();
        this.bTk = jjt.oA();
        this.YB = seuVar;
        if (ew.AJB() != null) {
            com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW = ew.AJB().EW().EW();
            this.ypP = EW;
            EW.EW(this);
            ew.EW(this.ypP);
        }
        if (ew.YB() != null) {
            this.dms = new com.bytedance.adsdk.NP.EW.NP.lc(this, ew, ew.YB());
        }
        if (jjt.NP() != null && jjt.lc() != null) {
            path.setFillType(jjt.Zd());
            com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> EW2 = jjt.NP().EW();
            this.dZO = EW2;
            EW2.EW(this);
            ew.EW(EW2);
            com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> EW3 = jjt.lc().EW();
            this.seu = EW3;
            EW3.EW(this);
            ew.EW(EW3);
            return;
        }
        this.dZO = null;
        this.seu = null;
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
    public void EW() {
        this.YB.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.lc
    public void EW(List<lc> list, List<lc> list2) {
        for (int i = 0; i < list2.size(); i++) {
            lc lcVar = list2.get(i);
            if (lcVar instanceof dms) {
                this.oIF.add((dms) lcVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(Canvas canvas, Matrix matrix, int i) {
        if (this.bTk) {
            return;
        }
        com.bytedance.adsdk.NP.oA.EW("FillContent#draw");
        this.lc.setColor((com.bytedance.adsdk.NP.bTk.oA.EW((int) ((((i / 255.0f) * this.seu.oIF().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((com.bytedance.adsdk.NP.EW.NP.NP) this.dZO).seu() & ViewCompat.MEASURED_SIZE_MASK));
        com.bytedance.adsdk.NP.EW.NP.EW<ColorFilter, ColorFilter> ew = this.AJB;
        if (ew != null) {
            this.lc.setColorFilter(ew.oIF());
        }
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> ew2 = this.ypP;
        if (ew2 != null) {
            float floatValue = ew2.oIF().floatValue();
            if (floatValue == 0.0f) {
                this.lc.setMaskFilter(null);
            } else if (floatValue != this.EW) {
                this.lc.setMaskFilter(this.Zd.NP(floatValue));
            }
            this.EW = floatValue;
        }
        com.bytedance.adsdk.NP.EW.NP.lc lcVar = this.dms;
        if (lcVar != null) {
            lcVar.EW(this.lc);
        }
        this.NP.reset();
        for (int i2 = 0; i2 < this.oIF.size(); i2++) {
            this.NP.addPath(this.oIF.get(i2).Zd(), matrix);
        }
        canvas.drawPath(this.NP, this.lc);
        com.bytedance.adsdk.NP.oA.NP("FillContent#draw");
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(RectF rectF, Matrix matrix, boolean z) {
        this.NP.reset();
        for (int i = 0; i < this.oIF.size(); i++) {
            this.NP.addPath(this.oIF.get(i).Zd(), matrix);
        }
        this.NP.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }
}
