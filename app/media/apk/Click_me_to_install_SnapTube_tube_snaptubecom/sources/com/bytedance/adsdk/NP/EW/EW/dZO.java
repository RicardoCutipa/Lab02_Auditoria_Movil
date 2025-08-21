package com.bytedance.adsdk.NP.EW.EW;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.bytedance.adsdk.NP.EW.NP.EW;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class dZO implements YB, oA, EW.InterfaceC0083EW {
    private final List<dms> AJB;
    float EW;
    private final com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> Jjt;
    private com.bytedance.adsdk.NP.EW.NP.EW<ColorFilter, ColorFilter> Mw;
    private final String NP;
    private com.bytedance.adsdk.NP.EW.NP.PS PS;
    private final com.bytedance.adsdk.NP.seu UtC;
    private final com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> Wd;
    private final com.bytedance.adsdk.NP.lc.NP.oIF YB;
    private final com.bytedance.adsdk.NP.lc.lc.EW Zd;
    private final Paint dZO;
    private final com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> dms;
    private final int du;
    private com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> fg;
    private final boolean lc;
    private final Path oIF;
    private com.bytedance.adsdk.NP.EW.NP.lc phC;
    private final RectF seu;
    private final com.bytedance.adsdk.NP.EW.NP.EW<com.bytedance.adsdk.NP.lc.NP.Zd, com.bytedance.adsdk.NP.lc.NP.Zd> ypP;
    private final LongSparseArray<LinearGradient> oA = new LongSparseArray<>();
    private final LongSparseArray<RadialGradient> bTk = new LongSparseArray<>();

    public dZO(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.oIF oif, com.bytedance.adsdk.NP.lc.lc.EW ew, com.bytedance.adsdk.NP.lc.NP.oA oAVar) {
        Path path = new Path();
        this.oIF = path;
        this.dZO = new com.bytedance.adsdk.NP.EW.EW(1);
        this.seu = new RectF();
        this.AJB = new ArrayList();
        this.EW = 0.0f;
        this.Zd = ew;
        this.NP = oAVar.EW();
        this.lc = oAVar.dZO();
        this.UtC = seuVar;
        this.YB = oAVar.NP();
        path.setFillType(oAVar.lc());
        this.du = (int) (oif.oA() / 32.0f);
        com.bytedance.adsdk.NP.EW.NP.EW<com.bytedance.adsdk.NP.lc.NP.Zd, com.bytedance.adsdk.NP.lc.NP.Zd> EW = oAVar.Zd().EW();
        this.ypP = EW;
        EW.EW(this);
        ew.EW(EW);
        com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> EW2 = oAVar.oA().EW();
        this.dms = EW2;
        EW2.EW(this);
        ew.EW(EW2);
        com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> EW3 = oAVar.bTk().EW();
        this.Wd = EW3;
        EW3.EW(this);
        ew.EW(EW3);
        com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> EW4 = oAVar.oIF().EW();
        this.Jjt = EW4;
        EW4.EW(this);
        ew.EW(EW4);
        if (ew.AJB() != null) {
            com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW5 = ew.AJB().EW().EW();
            this.fg = EW5;
            EW5.EW(this);
            ew.EW(this.fg);
        }
        if (ew.YB() != null) {
            this.phC = new com.bytedance.adsdk.NP.EW.NP.lc(this, ew, ew.YB());
        }
    }

    private LinearGradient NP() {
        long Zd = Zd();
        LinearGradient linearGradient = this.oA.get(Zd);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF oIF = this.Wd.oIF();
        PointF oIF2 = this.Jjt.oIF();
        com.bytedance.adsdk.NP.lc.NP.Zd oIF3 = this.ypP.oIF();
        LinearGradient linearGradient2 = new LinearGradient(oIF.x, oIF.y, oIF2.x, oIF2.y, EW(oIF3.NP()), oIF3.EW(), Shader.TileMode.CLAMP);
        this.oA.put(Zd, linearGradient2);
        return linearGradient2;
    }

    private int Zd() {
        int i;
        int round = Math.round(this.Wd.dZO() * this.du);
        int round2 = Math.round(this.Jjt.dZO() * this.du);
        int round3 = Math.round(this.ypP.dZO() * this.du);
        if (round != 0) {
            i = round * 527;
        } else {
            i = 17;
        }
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        if (round3 != 0) {
            return i * 31 * round3;
        }
        return i;
    }

    private RadialGradient lc() {
        float f;
        long Zd = Zd();
        RadialGradient radialGradient = this.bTk.get(Zd);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF oIF = this.Wd.oIF();
        PointF oIF2 = this.Jjt.oIF();
        com.bytedance.adsdk.NP.lc.NP.Zd oIF3 = this.ypP.oIF();
        int[] EW = EW(oIF3.NP());
        float[] EW2 = oIF3.EW();
        float f2 = oIF.x;
        float f3 = oIF.y;
        float hypot = (float) Math.hypot(oIF2.x - f2, oIF2.y - f3);
        if (hypot <= 0.0f) {
            f = 0.001f;
        } else {
            f = hypot;
        }
        RadialGradient radialGradient2 = new RadialGradient(f2, f3, f, EW, EW2, Shader.TileMode.CLAMP);
        this.bTk.put(Zd, radialGradient2);
        return radialGradient2;
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
    public void EW() {
        this.UtC.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.lc
    public void EW(List<lc> list, List<lc> list2) {
        for (int i = 0; i < list2.size(); i++) {
            lc lcVar = list2.get(i);
            if (lcVar instanceof dms) {
                this.AJB.add((dms) lcVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(Canvas canvas, Matrix matrix, int i) {
        Shader lc;
        if (this.lc) {
            return;
        }
        com.bytedance.adsdk.NP.oA.EW("GradientFillContent#draw");
        this.oIF.reset();
        for (int i2 = 0; i2 < this.AJB.size(); i2++) {
            this.oIF.addPath(this.AJB.get(i2).Zd(), matrix);
        }
        this.oIF.computeBounds(this.seu, false);
        if (this.YB == com.bytedance.adsdk.NP.lc.NP.oIF.LINEAR) {
            lc = NP();
        } else {
            lc = lc();
        }
        lc.setLocalMatrix(matrix);
        this.dZO.setShader(lc);
        com.bytedance.adsdk.NP.EW.NP.EW<ColorFilter, ColorFilter> ew = this.Mw;
        if (ew != null) {
            this.dZO.setColorFilter(ew.oIF());
        }
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> ew2 = this.fg;
        if (ew2 != null) {
            float floatValue = ew2.oIF().floatValue();
            if (floatValue == 0.0f) {
                this.dZO.setMaskFilter(null);
            } else if (floatValue != this.EW) {
                this.dZO.setMaskFilter(new BlurMaskFilter(floatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.EW = floatValue;
        }
        com.bytedance.adsdk.NP.EW.NP.lc lcVar = this.phC;
        if (lcVar != null) {
            lcVar.EW(this.dZO);
        }
        this.dZO.setAlpha(com.bytedance.adsdk.NP.bTk.oA.EW((int) ((((i / 255.0f) * this.dms.oIF().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.oIF, this.dZO);
        com.bytedance.adsdk.NP.oA.NP("GradientFillContent#draw");
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(RectF rectF, Matrix matrix, boolean z) {
        this.oIF.reset();
        for (int i = 0; i < this.AJB.size(); i++) {
            this.oIF.addPath(this.AJB.get(i).Zd(), matrix);
        }
        this.oIF.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    private int[] EW(int[] iArr) {
        if (this.PS == null) {
            return iArr;
        }
        throw null;
    }
}
