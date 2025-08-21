package com.bytedance.adsdk.NP.EW.EW;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.adsdk.NP.EW.NP.EW;
import com.bytedance.adsdk.NP.lc.NP.du;
import java.util.List;
/* loaded from: classes.dex */
public class Jjt implements YB, dms, EW.InterfaceC0083EW {
    private boolean YB;
    private final boolean Zd;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, PointF> bTk;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, Float> dZO;
    private final String lc;
    private final com.bytedance.adsdk.NP.seu oA;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, PointF> oIF;
    private final Path EW = new Path();
    private final RectF NP = new RectF();
    private final NP seu = new NP();
    private com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> AJB = null;

    public Jjt(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.lc.lc.EW ew, com.bytedance.adsdk.NP.lc.NP.YB yb) {
        this.lc = yb.EW();
        this.Zd = yb.oA();
        this.oA = seuVar;
        com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> EW = yb.Zd().EW();
        this.bTk = EW;
        com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> EW2 = yb.lc().EW();
        this.oIF = EW2;
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW3 = yb.NP().EW();
        this.dZO = EW3;
        ew.EW(EW);
        ew.EW(EW2);
        ew.EW(EW3);
        EW.EW(this);
        EW2.EW(this);
        EW3.EW(this);
    }

    private void NP() {
        this.YB = false;
        this.oA.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
    public void EW() {
        NP();
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.dms
    public Path Zd() {
        float seu;
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> ew;
        if (this.YB) {
            return this.EW;
        }
        this.EW.reset();
        if (this.Zd) {
            this.YB = true;
            return this.EW;
        }
        PointF oIF = this.oIF.oIF();
        float f = oIF.x / 2.0f;
        float f2 = oIF.y / 2.0f;
        com.bytedance.adsdk.NP.EW.NP.EW<?, Float> ew2 = this.dZO;
        if (ew2 == null) {
            seu = 0.0f;
        } else {
            seu = ((com.bytedance.adsdk.NP.EW.NP.Zd) ew2).seu();
        }
        if (seu == 0.0f && (ew = this.AJB) != null) {
            seu = Math.min(ew.oIF().floatValue(), Math.min(f, f2));
        }
        float min = Math.min(f, f2);
        if (seu > min) {
            seu = min;
        }
        PointF oIF2 = this.bTk.oIF();
        this.EW.moveTo(oIF2.x + f, (oIF2.y - f2) + seu);
        this.EW.lineTo(oIF2.x + f, (oIF2.y + f2) - seu);
        int i = (seu > 0.0f ? 1 : (seu == 0.0f ? 0 : -1));
        if (i > 0) {
            RectF rectF = this.NP;
            float f3 = oIF2.x;
            float f4 = seu * 2.0f;
            float f5 = oIF2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.EW.arcTo(this.NP, 0.0f, 90.0f, false);
        }
        this.EW.lineTo((oIF2.x - f) + seu, oIF2.y + f2);
        if (i > 0) {
            RectF rectF2 = this.NP;
            float f6 = oIF2.x;
            float f7 = oIF2.y;
            float f8 = seu * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.EW.arcTo(this.NP, 90.0f, 90.0f, false);
        }
        this.EW.lineTo(oIF2.x - f, (oIF2.y - f2) + seu);
        if (i > 0) {
            RectF rectF3 = this.NP;
            float f9 = oIF2.x;
            float f10 = oIF2.y;
            float f11 = seu * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.EW.arcTo(this.NP, 180.0f, 90.0f, false);
        }
        this.EW.lineTo((oIF2.x + f) - seu, oIF2.y - f2);
        if (i > 0) {
            RectF rectF4 = this.NP;
            float f12 = oIF2.x;
            float f13 = seu * 2.0f;
            float f14 = oIF2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.EW.arcTo(this.NP, 270.0f, 90.0f, false);
        }
        this.EW.close();
        this.seu.EW(this.EW);
        this.YB = true;
        return this.EW;
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.lc
    public void EW(List<lc> list, List<lc> list2) {
        for (int i = 0; i < list.size(); i++) {
            lc lcVar = list.get(i);
            if (lcVar instanceof phC) {
                phC phc = (phC) lcVar;
                if (phc.NP() == du.EW.SIMULTANEOUSLY) {
                    this.seu.EW(phc);
                    phc.EW(this);
                }
            }
            if (lcVar instanceof PS) {
                this.AJB = ((PS) lcVar).NP();
            }
        }
    }
}
