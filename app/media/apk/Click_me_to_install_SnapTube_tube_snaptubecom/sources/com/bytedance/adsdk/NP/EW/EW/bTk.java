package com.bytedance.adsdk.NP.EW.EW;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.NP.EW.NP.EW;
import com.bytedance.adsdk.NP.lc.NP.du;
import java.util.List;
/* loaded from: classes.dex */
public class bTk implements YB, dms, EW.InterfaceC0083EW {
    private final String NP;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, PointF> Zd;
    private final com.bytedance.adsdk.NP.lc.NP.NP bTk;
    private boolean dZO;
    private final com.bytedance.adsdk.NP.seu lc;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, PointF> oA;
    private final Path EW = new Path();
    private final NP oIF = new NP();

    public bTk(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.lc.lc.EW ew, com.bytedance.adsdk.NP.lc.NP.NP np) {
        this.NP = np.EW();
        this.lc = seuVar;
        com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> EW = np.lc().EW();
        this.Zd = EW;
        com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> EW2 = np.NP().EW();
        this.oA = EW2;
        this.bTk = np;
        ew.EW(EW);
        ew.EW(EW2);
        EW.EW(this);
        EW2.EW(this);
    }

    private void NP() {
        this.dZO = false;
        this.lc.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
    public void EW() {
        NP();
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.dms
    public Path Zd() {
        if (this.dZO) {
            return this.EW;
        }
        this.EW.reset();
        if (this.bTk.oA()) {
            this.dZO = true;
            return this.EW;
        }
        PointF oIF = this.Zd.oIF();
        float f = oIF.x / 2.0f;
        float f2 = oIF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.EW.reset();
        if (this.bTk.Zd()) {
            float f5 = -f2;
            this.EW.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.EW.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.EW.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.EW.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.EW.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.EW.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.EW.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.EW.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.EW.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.EW.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF oIF2 = this.oA.oIF();
        this.EW.offset(oIF2.x, oIF2.y);
        this.EW.close();
        this.oIF.EW(this.EW);
        this.dZO = true;
        return this.EW;
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.lc
    public void EW(List<lc> list, List<lc> list2) {
        for (int i = 0; i < list.size(); i++) {
            lc lcVar = list.get(i);
            if (lcVar instanceof phC) {
                phC phc = (phC) lcVar;
                if (phc.NP() == du.EW.SIMULTANEOUSLY) {
                    this.oIF.EW(phc);
                    phc.EW(this);
                }
            }
        }
    }
}
