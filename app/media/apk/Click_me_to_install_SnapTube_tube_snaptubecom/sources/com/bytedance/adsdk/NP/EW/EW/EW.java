package com.bytedance.adsdk.NP.EW.EW;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.bytedance.adsdk.NP.EW.NP.EW;
import com.bytedance.adsdk.NP.lc.NP.du;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public abstract class EW implements YB, oA, EW.InterfaceC0083EW {
    private final float[] AJB;
    protected final com.bytedance.adsdk.NP.lc.lc.EW EW;
    private com.bytedance.adsdk.NP.EW.NP.EW<ColorFilter, ColorFilter> Jjt;
    private com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> Mw;
    final Paint NP;
    private com.bytedance.adsdk.NP.EW.NP.lc PS;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, Float> Wd;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, Float> YB;
    private final com.bytedance.adsdk.NP.seu dZO;
    private final List<com.bytedance.adsdk.NP.EW.NP.EW<?, Float>> dms;
    float lc;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, Integer> ypP;
    private final PathMeasure Zd = new PathMeasure();
    private final Path oA = new Path();
    private final Path bTk = new Path();
    private final RectF oIF = new RectF();
    private final List<C0082EW> seu = new ArrayList();

    /* renamed from: com.bytedance.adsdk.NP.EW.EW.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0082EW {
        private final List<dms> EW;
        private final phC NP;

        private C0082EW(phC phc) {
            this.EW = new ArrayList();
            this.NP = phc;
        }
    }

    public EW(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.lc.lc.EW ew, Paint.Cap cap, Paint.Join join, float f, com.bytedance.adsdk.NP.lc.EW.Zd zd, com.bytedance.adsdk.NP.lc.EW.NP np, List<com.bytedance.adsdk.NP.lc.EW.NP> list, com.bytedance.adsdk.NP.lc.EW.NP np2) {
        com.bytedance.adsdk.NP.EW.EW ew2 = new com.bytedance.adsdk.NP.EW.EW(1);
        this.NP = ew2;
        this.lc = 0.0f;
        this.dZO = seuVar;
        this.EW = ew;
        ew2.setStyle(Paint.Style.STROKE);
        ew2.setStrokeCap(cap);
        ew2.setStrokeJoin(join);
        ew2.setStrokeMiter(f);
        this.ypP = zd.EW();
        this.YB = np.EW();
        if (np2 == null) {
            this.Wd = null;
        } else {
            this.Wd = np2.EW();
        }
        this.dms = new ArrayList(list.size());
        this.AJB = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.dms.add(list.get(i).EW());
        }
        ew.EW(this.ypP);
        ew.EW(this.YB);
        for (int i2 = 0; i2 < this.dms.size(); i2++) {
            ew.EW(this.dms.get(i2));
        }
        com.bytedance.adsdk.NP.EW.NP.EW<?, Float> ew3 = this.Wd;
        if (ew3 != null) {
            ew.EW(ew3);
        }
        this.ypP.EW(this);
        this.YB.EW(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.dms.get(i3).EW(this);
        }
        com.bytedance.adsdk.NP.EW.NP.EW<?, Float> ew4 = this.Wd;
        if (ew4 != null) {
            ew4.EW(this);
        }
        if (ew.AJB() != null) {
            com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW = ew.AJB().EW().EW();
            this.Mw = EW;
            EW.EW(this);
            ew.EW(this.Mw);
        }
        if (ew.YB() != null) {
            this.PS = new com.bytedance.adsdk.NP.EW.NP.lc(this, ew, ew.YB());
        }
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
    public void EW() {
        this.dZO.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.lc
    public void EW(List<lc> list, List<lc> list2) {
        phC phc = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            lc lcVar = list.get(size);
            if (lcVar instanceof phC) {
                phC phc2 = (phC) lcVar;
                if (phc2.NP() == du.EW.INDIVIDUALLY) {
                    phc = phc2;
                }
            }
        }
        if (phc != null) {
            phc.EW(this);
        }
        C0082EW c0082ew = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            lc lcVar2 = list2.get(size2);
            if (lcVar2 instanceof phC) {
                phC phc3 = (phC) lcVar2;
                if (phc3.NP() == du.EW.INDIVIDUALLY) {
                    if (c0082ew != null) {
                        this.seu.add(c0082ew);
                    }
                    c0082ew = new C0082EW(phc3);
                    phc3.EW(this);
                }
            }
            if (lcVar2 instanceof dms) {
                if (c0082ew == null) {
                    c0082ew = new C0082EW(phc);
                }
                c0082ew.EW.add((dms) lcVar2);
            }
        }
        if (c0082ew != null) {
            this.seu.add(c0082ew);
        }
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(Canvas canvas, Matrix matrix, int i) {
        com.bytedance.adsdk.NP.oA.EW("StrokeContent#draw");
        if (com.bytedance.adsdk.NP.bTk.bTk.NP(matrix)) {
            com.bytedance.adsdk.NP.oA.NP("StrokeContent#draw");
            return;
        }
        this.NP.setAlpha(com.bytedance.adsdk.NP.bTk.oA.EW((int) ((((i / 255.0f) * ((com.bytedance.adsdk.NP.EW.NP.bTk) this.ypP).seu()) / 100.0f) * 255.0f), 0, 255));
        this.NP.setStrokeWidth(((com.bytedance.adsdk.NP.EW.NP.Zd) this.YB).seu() * com.bytedance.adsdk.NP.bTk.bTk.EW(matrix));
        if (this.NP.getStrokeWidth() <= 0.0f) {
            com.bytedance.adsdk.NP.oA.NP("StrokeContent#draw");
            return;
        }
        EW(matrix);
        com.bytedance.adsdk.NP.EW.NP.EW<ColorFilter, ColorFilter> ew = this.Jjt;
        if (ew != null) {
            this.NP.setColorFilter(ew.oIF());
        }
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> ew2 = this.Mw;
        if (ew2 != null) {
            float floatValue = ew2.oIF().floatValue();
            if (floatValue == 0.0f) {
                this.NP.setMaskFilter(null);
            } else if (floatValue != this.lc) {
                this.NP.setMaskFilter(this.EW.NP(floatValue));
            }
            this.lc = floatValue;
        }
        com.bytedance.adsdk.NP.EW.NP.lc lcVar = this.PS;
        if (lcVar != null) {
            lcVar.EW(this.NP);
        }
        for (int i2 = 0; i2 < this.seu.size(); i2++) {
            C0082EW c0082ew = this.seu.get(i2);
            if (c0082ew.NP != null) {
                EW(canvas, c0082ew, matrix);
            } else {
                com.bytedance.adsdk.NP.oA.EW("StrokeContent#buildPath");
                this.oA.reset();
                for (int size = c0082ew.EW.size() - 1; size >= 0; size--) {
                    this.oA.addPath(((dms) c0082ew.EW.get(size)).Zd(), matrix);
                }
                com.bytedance.adsdk.NP.oA.NP("StrokeContent#buildPath");
                com.bytedance.adsdk.NP.oA.EW("StrokeContent#drawPath");
                canvas.drawPath(this.oA, this.NP);
                com.bytedance.adsdk.NP.oA.NP("StrokeContent#drawPath");
            }
        }
        com.bytedance.adsdk.NP.oA.NP("StrokeContent#draw");
    }

    private void EW(Canvas canvas, C0082EW c0082ew, Matrix matrix) {
        float f;
        float f2;
        com.bytedance.adsdk.NP.oA.EW("StrokeContent#applyTrimPath");
        if (c0082ew.NP == null) {
            com.bytedance.adsdk.NP.oA.NP("StrokeContent#applyTrimPath");
            return;
        }
        this.oA.reset();
        for (int size = c0082ew.EW.size() - 1; size >= 0; size--) {
            this.oA.addPath(((dms) c0082ew.EW.get(size)).Zd(), matrix);
        }
        float floatValue = c0082ew.NP.lc().oIF().floatValue() / 100.0f;
        float floatValue2 = c0082ew.NP.Zd().oIF().floatValue() / 100.0f;
        float floatValue3 = c0082ew.NP.oA().oIF().floatValue() / 360.0f;
        if (floatValue < 0.01f && floatValue2 > 0.99f) {
            canvas.drawPath(this.oA, this.NP);
            com.bytedance.adsdk.NP.oA.NP("StrokeContent#applyTrimPath");
            return;
        }
        this.Zd.setPath(this.oA, false);
        float length = this.Zd.getLength();
        while (this.Zd.nextContour()) {
            length += this.Zd.getLength();
        }
        float f3 = floatValue3 * length;
        float f4 = (floatValue * length) + f3;
        float min = Math.min((floatValue2 * length) + f3, (f4 + length) - 1.0f);
        float f5 = 0.0f;
        for (int size2 = c0082ew.EW.size() - 1; size2 >= 0; size2--) {
            this.bTk.set(((dms) c0082ew.EW.get(size2)).Zd());
            this.bTk.transform(matrix);
            this.Zd.setPath(this.bTk, false);
            float length2 = this.Zd.getLength();
            if (min > length) {
                float f6 = min - length;
                if (f6 < f5 + length2 && f5 < f6) {
                    f = f4 > length ? (f4 - length) / length2 : 0.0f;
                    f2 = Math.min(f6 / length2, 1.0f);
                    com.bytedance.adsdk.NP.bTk.bTk.EW(this.bTk, f, f2, 0.0f);
                    canvas.drawPath(this.bTk, this.NP);
                    f5 += length2;
                }
            }
            float f7 = f5 + length2;
            if (f7 >= f4 && f5 <= min) {
                if (f7 <= min && f4 < f5) {
                    canvas.drawPath(this.bTk, this.NP);
                } else {
                    f = f4 < f5 ? 0.0f : (f4 - f5) / length2;
                    f2 = min > f7 ? 1.0f : (min - f5) / length2;
                    com.bytedance.adsdk.NP.bTk.bTk.EW(this.bTk, f, f2, 0.0f);
                    canvas.drawPath(this.bTk, this.NP);
                }
            }
            f5 += length2;
        }
        com.bytedance.adsdk.NP.oA.NP("StrokeContent#applyTrimPath");
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(RectF rectF, Matrix matrix, boolean z) {
        com.bytedance.adsdk.NP.oA.EW("StrokeContent#getBounds");
        this.oA.reset();
        for (int i = 0; i < this.seu.size(); i++) {
            C0082EW c0082ew = this.seu.get(i);
            for (int i2 = 0; i2 < c0082ew.EW.size(); i2++) {
                this.oA.addPath(((dms) c0082ew.EW.get(i2)).Zd(), matrix);
            }
        }
        this.oA.computeBounds(this.oIF, false);
        float seu = ((com.bytedance.adsdk.NP.EW.NP.Zd) this.YB).seu();
        RectF rectF2 = this.oIF;
        float f = seu / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.oIF);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.bytedance.adsdk.NP.oA.NP("StrokeContent#getBounds");
    }

    private void EW(Matrix matrix) {
        com.bytedance.adsdk.NP.oA.EW("StrokeContent#applyDashPattern");
        if (this.dms.isEmpty()) {
            com.bytedance.adsdk.NP.oA.NP("StrokeContent#applyDashPattern");
            return;
        }
        float EW = com.bytedance.adsdk.NP.bTk.bTk.EW(matrix);
        for (int i = 0; i < this.dms.size(); i++) {
            this.AJB[i] = this.dms.get(i).oIF().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.AJB;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.AJB;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.AJB;
            fArr3[i] = fArr3[i] * EW;
        }
        com.bytedance.adsdk.NP.EW.NP.EW<?, Float> ew = this.Wd;
        this.NP.setPathEffect(new DashPathEffect(this.AJB, ew == null ? 0.0f : EW * ew.oIF().floatValue()));
        com.bytedance.adsdk.NP.oA.NP("StrokeContent#applyDashPattern");
    }
}
