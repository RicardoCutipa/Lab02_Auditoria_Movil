package com.bytedance.adsdk.NP.lc.lc;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.NP.EW.NP.EW;
import com.bytedance.adsdk.NP.EW.NP.Mw;
import com.bytedance.adsdk.NP.lc.NP.Wd;
import com.bytedance.adsdk.NP.lc.NP.dZO;
import com.bytedance.adsdk.NP.lc.lc.oA;
import com.bytedance.adsdk.NP.oA.AJB;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
/* loaded from: classes.dex */
public abstract class EW implements com.bytedance.adsdk.NP.EW.EW.oA, EW.InterfaceC0083EW {
    private float DF;
    final Matrix EW;
    private final RectF Jjt;
    private Paint KW;
    private boolean MsH;
    private final RectF Mw;
    final com.bytedance.adsdk.NP.seu NP;
    private final RectF PS;
    private boolean PVN;
    private com.bytedance.adsdk.NP.EW.NP.Zd Ps;
    private final RectF UtC;
    private final Paint Wd;
    private final List<com.bytedance.adsdk.NP.EW.NP.EW<?, ?>> XiW;
    private final Paint YB;
    final Mw Zd;
    BlurMaskFilter bTk;
    private final Paint dms;
    private final RectF du;
    private EW fH;
    private final String fg;
    final oA lc;
    private final Matrix nY;
    float oA;
    private com.bytedance.adsdk.NP.EW.NP.dZO phC;
    private EW rHn;
    private List<EW> rkJ;
    private final Paint ypP;
    private final Path oIF = new Path();
    private final Matrix dZO = new Matrix();
    private final Matrix seu = new Matrix();
    private final Paint AJB = new com.bytedance.adsdk.NP.EW.EW(1);

    /* renamed from: com.bytedance.adsdk.NP.lc.lc.EW$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] EW;
        static final /* synthetic */ int[] NP;

        static {
            int[] iArr = new int[dZO.EW.values().length];
            NP = iArr;
            try {
                iArr[dZO.EW.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                NP[dZO.EW.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                NP[dZO.EW.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                NP[dZO.EW.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[oA.EW.values().length];
            EW = iArr2;
            try {
                iArr2[oA.EW.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                EW[oA.EW.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                EW[oA.EW.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                EW[oA.EW.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                EW[oA.EW.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                EW[oA.EW.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                EW[oA.EW.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public EW(com.bytedance.adsdk.NP.seu seuVar, oA oAVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.YB = new com.bytedance.adsdk.NP.EW.EW(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.ypP = new com.bytedance.adsdk.NP.EW.EW(1, mode2);
        com.bytedance.adsdk.NP.EW.EW ew = new com.bytedance.adsdk.NP.EW.EW(1);
        this.dms = ew;
        this.Wd = new com.bytedance.adsdk.NP.EW.EW(PorterDuff.Mode.CLEAR);
        this.Jjt = new RectF();
        this.Mw = new RectF();
        this.PS = new RectF();
        this.UtC = new RectF();
        this.du = new RectF();
        this.EW = new Matrix();
        this.XiW = new ArrayList();
        this.PVN = true;
        this.oA = 0.0f;
        this.nY = new Matrix();
        this.DF = 1.0f;
        this.NP = seuVar;
        this.lc = oAVar;
        this.fg = oAVar.bTk() + "#draw";
        if (oAVar.ypP() == oA.NP.INVERT) {
            ew.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            ew.setXfermode(new PorterDuffXfermode(mode));
        }
        Mw AJB = oAVar.Jjt().AJB();
        this.Zd = AJB;
        AJB.EW((EW.InterfaceC0083EW) this);
        if (oAVar.AJB() != null && !oAVar.AJB().isEmpty()) {
            com.bytedance.adsdk.NP.EW.NP.dZO dzo = new com.bytedance.adsdk.NP.EW.NP.dZO(oAVar.AJB());
            this.phC = dzo;
            for (com.bytedance.adsdk.NP.EW.NP.EW<Wd, Path> ew2 : dzo.NP()) {
                ew2.EW(this);
            }
            for (com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> ew3 : this.phC.lc()) {
                EW(ew3);
                ew3.EW(this);
            }
        }
        ypP();
    }

    private void Jjt() {
        if (this.rkJ != null) {
            return;
        }
        if (this.fH == null) {
            this.rkJ = Collections.emptyList();
            return;
        }
        this.rkJ = new ArrayList();
        for (EW ew = this.fH; ew != null; ew = ew.fH) {
            this.rkJ.add(ew);
        }
    }

    private boolean Wd() {
        if (this.phC.NP().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.phC.EW().size(); i++) {
            if (this.phC.EW().get(i).EW() != dZO.EW.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void dms() {
        this.NP.invalidateSelf();
    }

    private void ypP() {
        boolean z = true;
        if (!this.lc.Zd().isEmpty()) {
            com.bytedance.adsdk.NP.EW.NP.Zd zd = new com.bytedance.adsdk.NP.EW.NP.Zd(this.lc.Zd());
            this.Ps = zd;
            zd.EW();
            this.Ps.EW(new EW.InterfaceC0083EW() { // from class: com.bytedance.adsdk.NP.lc.lc.EW.1
                @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
                public void EW() {
                    boolean z2;
                    EW ew = EW.this;
                    if (ew.Ps.seu() == 1.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ew.NP(z2);
                }
            });
            if (this.Ps.oIF().floatValue() != 1.0f) {
                z = false;
            }
            NP(z);
            EW(this.Ps);
            return;
        }
        NP(true);
    }

    public com.bytedance.adsdk.NP.lc.NP.EW AJB() {
        return this.lc.rHn();
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.lc
    public void EW(List<com.bytedance.adsdk.NP.EW.EW.lc> list, List<com.bytedance.adsdk.NP.EW.EW.lc> list2) {
    }

    public oA NP() {
        return this.lc;
    }

    public AJB YB() {
        return this.lc.fH();
    }

    public Matrix Zd() {
        return this.nY;
    }

    public float bTk() {
        return this.DF;
    }

    public boolean dZO() {
        return this.PVN;
    }

    public String oA() {
        oA oAVar = this.lc;
        if (oAVar != null) {
            return oAVar.oIF();
        }
        return null;
    }

    public boolean oIF() {
        com.bytedance.adsdk.NP.EW.NP.dZO dzo = this.phC;
        if (dzo != null && !dzo.NP().isEmpty()) {
            return true;
        }
        return false;
    }

    public String seu() {
        return this.lc.bTk();
    }

    private void Zd(Canvas canvas, Matrix matrix, com.bytedance.adsdk.NP.EW.NP.EW<Wd, Path> ew, com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> ew2) {
        com.bytedance.adsdk.NP.bTk.bTk.EW(canvas, this.Jjt, this.YB);
        this.oIF.set(ew.oIF());
        this.oIF.transform(matrix);
        this.AJB.setAlpha((int) (ew2.oIF().intValue() * 2.55f));
        canvas.drawPath(this.oIF, this.AJB);
        canvas.restore();
    }

    public void NP(EW ew) {
        this.fH = ew;
    }

    public boolean lc() {
        return this.rHn != null;
    }

    public static EW EW(NP np, oA oAVar, com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.oIF oif, Context context) {
        switch (AnonymousClass2.EW[oAVar.YB().ordinal()]) {
            case 1:
                return new oIF(seuVar, oAVar, np, oif);
            case 2:
                return new NP(seuVar, oAVar, oif.NP(oAVar.oIF()), oif, context);
            case 3:
                return new dZO(seuVar, oAVar);
            case 4:
                if (EW(seuVar, oAVar)) {
                    return new lc(seuVar, oAVar, context);
                }
                return new Zd(seuVar, oAVar);
            case 5:
                return new bTk(seuVar, oAVar);
            case 6:
                return new seu(seuVar, oAVar);
            default:
                Objects.toString(oAVar.YB());
                return null;
        }
    }

    private void NP(RectF rectF, Matrix matrix) {
        if (lc() && this.lc.ypP() != oA.NP.INVERT) {
            this.UtC.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.rHn.EW(this.UtC, matrix, true);
            if (rectF.intersect(this.UtC)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void lc(float f) {
        this.NP.fH().lc().EW(this.lc.bTk(), f);
    }

    private void oA(Canvas canvas, Matrix matrix, com.bytedance.adsdk.NP.EW.NP.EW<Wd, Path> ew, com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> ew2) {
        com.bytedance.adsdk.NP.bTk.bTk.EW(canvas, this.Jjt, this.YB);
        canvas.drawRect(this.Jjt, this.AJB);
        this.ypP.setAlpha((int) (ew2.oIF().intValue() * 2.55f));
        this.oIF.set(ew.oIF());
        this.oIF.transform(matrix);
        canvas.drawPath(this.oIF, this.ypP);
        canvas.restore();
    }

    private void lc(Canvas canvas, Matrix matrix, com.bytedance.adsdk.NP.EW.NP.EW<Wd, Path> ew, com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> ew2) {
        com.bytedance.adsdk.NP.bTk.bTk.EW(canvas, this.Jjt, this.ypP);
        canvas.drawRect(this.Jjt, this.AJB);
        this.ypP.setAlpha((int) (ew2.oIF().intValue() * 2.55f));
        this.oIF.set(ew.oIF());
        this.oIF.transform(matrix);
        canvas.drawPath(this.oIF, this.ypP);
        canvas.restore();
    }

    public void NP(Canvas canvas, Matrix matrix, int i) {
        EW(i);
    }

    private void NP(Canvas canvas, Matrix matrix, com.bytedance.adsdk.NP.EW.NP.EW<Wd, Path> ew, com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> ew2) {
        com.bytedance.adsdk.NP.bTk.bTk.EW(canvas, this.Jjt, this.AJB);
        canvas.drawRect(this.Jjt, this.AJB);
        this.oIF.set(ew.oIF());
        this.oIF.transform(matrix);
        this.AJB.setAlpha((int) (ew2.oIF().intValue() * 2.55f));
        canvas.drawPath(this.oIF, this.ypP);
        canvas.restore();
    }

    private static boolean EW(com.bytedance.adsdk.NP.seu seuVar, oA oAVar) {
        com.bytedance.adsdk.NP.AJB bTk;
        if (seuVar == null || oAVar == null || (bTk = seuVar.bTk(oAVar.oIF())) == null) {
            return false;
        }
        return "text:".equals(bTk.seu());
    }

    public void EW(boolean z) {
        if (z && this.KW == null) {
            this.KW = new com.bytedance.adsdk.NP.EW.EW();
        }
        this.MsH = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(boolean z) {
        if (z != this.PVN) {
            this.PVN = z;
            dms();
        }
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
    public void EW() {
        dms();
    }

    public void EW(EW ew) {
        this.rHn = ew;
    }

    public void EW(com.bytedance.adsdk.NP.EW.NP.EW<?, ?> ew) {
        if (ew == null) {
            return;
        }
        this.XiW.add(ew);
    }

    public BlurMaskFilter NP(float f) {
        if (this.oA == f) {
            return this.bTk;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.bTk = blurMaskFilter;
        this.oA = f;
        return blurMaskFilter;
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(RectF rectF, Matrix matrix, boolean z) {
        this.Jjt.set(0.0f, 0.0f, 0.0f, 0.0f);
        Jjt();
        this.EW.set(matrix);
        if (z) {
            List<EW> list = this.rkJ;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.EW.preConcat(this.rkJ.get(size).Zd.Zd());
                }
            } else {
                EW ew = this.fH;
                if (ew != null) {
                    this.EW.preConcat(ew.Zd.Zd());
                }
            }
        }
        this.EW.preConcat(this.Zd.Zd());
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        Integer oIF;
        com.bytedance.adsdk.NP.oA.EW(this.fg);
        if (this.PVN && !this.lc.Ps()) {
            Jjt();
            com.bytedance.adsdk.NP.oA.EW("Layer#parentMatrix");
            this.nY.set(matrix);
            this.dZO.reset();
            this.dZO.set(matrix);
            for (int size = this.rkJ.size() - 1; size >= 0; size--) {
                this.dZO.preConcat(this.rkJ.get(size).Zd.Zd());
            }
            com.bytedance.adsdk.NP.oA.NP("Layer#parentMatrix");
            com.bytedance.adsdk.NP.EW.NP.EW<?, Integer> EW = this.Zd.EW();
            int intValue = (int) ((((i / 255.0f) * ((EW == null || (oIF = EW.oIF()) == null) ? 100 : oIF.intValue())) / 100.0f) * 255.0f);
            if (!lc() && !oIF()) {
                this.dZO.preConcat(this.Zd.Zd());
                com.bytedance.adsdk.NP.oA.EW("Layer#drawLayer");
                NP(canvas, this.dZO, intValue);
                com.bytedance.adsdk.NP.oA.NP("Layer#drawLayer");
                lc(com.bytedance.adsdk.NP.oA.NP(this.fg));
                return;
            }
            com.bytedance.adsdk.NP.oA.EW("Layer#computeBounds");
            EW(this.Jjt, this.dZO, false);
            NP(this.Jjt, matrix);
            this.dZO.preConcat(this.Zd.Zd());
            EW(this.Jjt, this.dZO);
            this.Mw.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            canvas.getMatrix(this.seu);
            if (!this.seu.isIdentity()) {
                Matrix matrix2 = this.seu;
                matrix2.invert(matrix2);
                this.seu.mapRect(this.Mw);
            }
            if (!this.Jjt.intersect(this.Mw)) {
                this.Jjt.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            com.bytedance.adsdk.NP.oA.NP("Layer#computeBounds");
            if (this.Jjt.width() >= 1.0f && this.Jjt.height() >= 1.0f) {
                com.bytedance.adsdk.NP.oA.EW("Layer#saveLayer");
                this.AJB.setAlpha(255);
                com.bytedance.adsdk.NP.bTk.bTk.EW(canvas, this.Jjt, this.AJB);
                com.bytedance.adsdk.NP.oA.NP("Layer#saveLayer");
                EW(canvas);
                com.bytedance.adsdk.NP.oA.EW("Layer#drawLayer");
                NP(canvas, this.dZO, intValue);
                com.bytedance.adsdk.NP.oA.NP("Layer#drawLayer");
                if (oIF()) {
                    EW(canvas, this.dZO);
                }
                if (lc()) {
                    com.bytedance.adsdk.NP.oA.EW("Layer#drawMatte");
                    com.bytedance.adsdk.NP.oA.EW("Layer#saveLayer");
                    com.bytedance.adsdk.NP.bTk.bTk.EW(canvas, this.Jjt, this.dms, 19);
                    com.bytedance.adsdk.NP.oA.NP("Layer#saveLayer");
                    EW(canvas);
                    this.rHn.EW(canvas, matrix, intValue);
                    com.bytedance.adsdk.NP.oA.EW("Layer#restoreLayer");
                    canvas.restore();
                    com.bytedance.adsdk.NP.oA.NP("Layer#restoreLayer");
                    com.bytedance.adsdk.NP.oA.NP("Layer#drawMatte");
                }
                com.bytedance.adsdk.NP.oA.EW("Layer#restoreLayer");
                canvas.restore();
                com.bytedance.adsdk.NP.oA.NP("Layer#restoreLayer");
            }
            if (this.MsH && (paint = this.KW) != null) {
                paint.setStyle(Paint.Style.STROKE);
                this.KW.setColor(-251901);
                this.KW.setStrokeWidth(4.0f);
                canvas.drawRect(this.Jjt, this.KW);
                this.KW.setStyle(Paint.Style.FILL);
                this.KW.setColor(1357638635);
                canvas.drawRect(this.Jjt, this.KW);
            }
            lc(com.bytedance.adsdk.NP.oA.NP(this.fg));
            return;
        }
        com.bytedance.adsdk.NP.oA.NP(this.fg);
    }

    private void EW(Canvas canvas) {
        com.bytedance.adsdk.NP.oA.EW("Layer#clearLayer");
        RectF rectF = this.Jjt;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.Wd);
        com.bytedance.adsdk.NP.oA.NP("Layer#clearLayer");
    }

    private void EW(RectF rectF, Matrix matrix) {
        this.PS.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (oIF()) {
            int size = this.phC.EW().size();
            for (int i = 0; i < size; i++) {
                com.bytedance.adsdk.NP.lc.NP.dZO dzo = this.phC.EW().get(i);
                Path oIF = this.phC.NP().get(i).oIF();
                if (oIF != null) {
                    this.oIF.set(oIF);
                    this.oIF.transform(matrix);
                    int i2 = AnonymousClass2.NP[dzo.EW().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        return;
                    }
                    if ((i2 == 3 || i2 == 4) && dzo.Zd()) {
                        return;
                    }
                    this.oIF.computeBounds(this.du, false);
                    if (i == 0) {
                        this.PS.set(this.du);
                    } else {
                        RectF rectF2 = this.PS;
                        rectF2.set(Math.min(rectF2.left, this.du.left), Math.min(this.PS.top, this.du.top), Math.max(this.PS.right, this.du.right), Math.max(this.PS.bottom, this.du.bottom));
                    }
                }
            }
            if (rectF.intersect(this.PS)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public void EW(int i) {
        this.DF = ((this.Zd.EW() != null ? this.Zd.EW().oIF().intValue() : 100) / 100.0f) * (i / 255.0f);
    }

    private void EW(Canvas canvas, Matrix matrix) {
        com.bytedance.adsdk.NP.oA.EW("Layer#saveLayer");
        com.bytedance.adsdk.NP.bTk.bTk.EW(canvas, this.Jjt, this.YB, 19);
        if (Build.VERSION.SDK_INT < 28) {
            EW(canvas);
        }
        com.bytedance.adsdk.NP.oA.NP("Layer#saveLayer");
        for (int i = 0; i < this.phC.EW().size(); i++) {
            com.bytedance.adsdk.NP.lc.NP.dZO dzo = this.phC.EW().get(i);
            com.bytedance.adsdk.NP.EW.NP.EW<Wd, Path> ew = this.phC.NP().get(i);
            com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> ew2 = this.phC.lc().get(i);
            int i2 = AnonymousClass2.NP[dzo.EW().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.AJB.setColor(ViewCompat.MEASURED_STATE_MASK);
                        this.AJB.setAlpha(255);
                        canvas.drawRect(this.Jjt, this.AJB);
                    }
                    if (dzo.Zd()) {
                        lc(canvas, matrix, ew, ew2);
                    } else {
                        EW(canvas, matrix, ew);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (dzo.Zd()) {
                            NP(canvas, matrix, ew, ew2);
                        } else {
                            EW(canvas, matrix, ew, ew2);
                        }
                    }
                } else if (dzo.Zd()) {
                    oA(canvas, matrix, ew, ew2);
                } else {
                    Zd(canvas, matrix, ew, ew2);
                }
            } else if (Wd()) {
                this.AJB.setAlpha(255);
                canvas.drawRect(this.Jjt, this.AJB);
            }
        }
        com.bytedance.adsdk.NP.oA.EW("Layer#restoreLayer");
        canvas.restore();
        com.bytedance.adsdk.NP.oA.NP("Layer#restoreLayer");
    }

    private void EW(Canvas canvas, Matrix matrix, com.bytedance.adsdk.NP.EW.NP.EW<Wd, Path> ew, com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> ew2) {
        this.oIF.set(ew.oIF());
        this.oIF.transform(matrix);
        this.AJB.setAlpha((int) (ew2.oIF().intValue() * 2.55f));
        canvas.drawPath(this.oIF, this.AJB);
    }

    private void EW(Canvas canvas, Matrix matrix, com.bytedance.adsdk.NP.EW.NP.EW<Wd, Path> ew) {
        this.oIF.set(ew.oIF());
        this.oIF.transform(matrix);
        canvas.drawPath(this.oIF, this.ypP);
    }

    public void EW(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.Zd.EW(f);
        if (this.phC != null) {
            for (int i = 0; i < this.phC.NP().size(); i++) {
                this.phC.NP().get(i).EW(f);
            }
        }
        com.bytedance.adsdk.NP.EW.NP.Zd zd = this.Ps;
        if (zd != null) {
            zd.EW(f);
        }
        EW ew = this.rHn;
        if (ew != null) {
            ew.EW(f);
        }
        for (int i2 = 0; i2 < this.XiW.size(); i2++) {
            this.XiW.get(i2).EW(f);
        }
    }
}
