package com.bytedance.adsdk.NP.EW.EW;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
/* loaded from: classes.dex */
public class seu extends EW {
    private final int AJB;
    private com.bytedance.adsdk.NP.EW.NP.PS Wd;
    private final com.bytedance.adsdk.NP.EW.NP.EW<com.bytedance.adsdk.NP.lc.NP.Zd, com.bytedance.adsdk.NP.lc.NP.Zd> YB;
    private final String Zd;
    private final LongSparseArray<LinearGradient> bTk;
    private final RectF dZO;
    private final com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> dms;
    private final boolean oA;
    private final LongSparseArray<RadialGradient> oIF;
    private final com.bytedance.adsdk.NP.lc.NP.oIF seu;
    private final com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> ypP;

    public seu(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.lc.lc.EW ew, com.bytedance.adsdk.NP.lc.NP.bTk btk) {
        super(seuVar, ew, btk.dZO().EW(), btk.seu().EW(), btk.ypP(), btk.Zd(), btk.oIF(), btk.AJB(), btk.YB());
        this.bTk = new LongSparseArray<>();
        this.oIF = new LongSparseArray<>();
        this.dZO = new RectF();
        this.Zd = btk.EW();
        this.seu = btk.NP();
        this.oA = btk.dms();
        this.AJB = (int) (seuVar.fH().oA() / 32.0f);
        com.bytedance.adsdk.NP.EW.NP.EW<com.bytedance.adsdk.NP.lc.NP.Zd, com.bytedance.adsdk.NP.lc.NP.Zd> EW = btk.lc().EW();
        this.YB = EW;
        EW.EW(this);
        ew.EW(EW);
        com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> EW2 = btk.oA().EW();
        this.ypP = EW2;
        EW2.EW(this);
        ew.EW(EW2);
        com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> EW3 = btk.bTk().EW();
        this.dms = EW3;
        EW3.EW(this);
        ew.EW(EW3);
    }

    private LinearGradient NP() {
        long Zd = Zd();
        LinearGradient linearGradient = this.bTk.get(Zd);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF oIF = this.ypP.oIF();
        PointF oIF2 = this.dms.oIF();
        com.bytedance.adsdk.NP.lc.NP.Zd oIF3 = this.YB.oIF();
        LinearGradient linearGradient2 = new LinearGradient(oIF.x, oIF.y, oIF2.x, oIF2.y, EW(oIF3.NP()), oIF3.EW(), Shader.TileMode.CLAMP);
        this.bTk.put(Zd, linearGradient2);
        return linearGradient2;
    }

    private int Zd() {
        int i;
        int round = Math.round(this.ypP.dZO() * this.AJB);
        int round2 = Math.round(this.dms.dZO() * this.AJB);
        int round3 = Math.round(this.YB.dZO() * this.AJB);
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
        float f2;
        long Zd = Zd();
        RadialGradient radialGradient = this.oIF.get(Zd);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF oIF = this.ypP.oIF();
        PointF oIF2 = this.dms.oIF();
        com.bytedance.adsdk.NP.lc.NP.Zd oIF3 = this.YB.oIF();
        int[] EW = EW(oIF3.NP());
        float[] EW2 = oIF3.EW();
        RadialGradient radialGradient2 = new RadialGradient(oIF.x, oIF.y, (float) Math.hypot(oIF2.x - f, oIF2.y - f2), EW, EW2, Shader.TileMode.CLAMP);
        this.oIF.put(Zd, radialGradient2);
        return radialGradient2;
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.EW, com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(Canvas canvas, Matrix matrix, int i) {
        Shader lc;
        if (this.oA) {
            return;
        }
        EW(this.dZO, matrix, false);
        if (this.seu == com.bytedance.adsdk.NP.lc.NP.oIF.LINEAR) {
            lc = NP();
        } else {
            lc = lc();
        }
        lc.setLocalMatrix(matrix);
        this.NP.setShader(lc);
        super.EW(canvas, matrix, i);
    }

    private int[] EW(int[] iArr) {
        if (this.Wd == null) {
            return iArr;
        }
        throw null;
    }
}
