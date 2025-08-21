package com.bytedance.adsdk.NP.EW.EW;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
/* loaded from: classes.dex */
public class fg extends EW {
    private final com.bytedance.adsdk.NP.lc.lc.EW Zd;
    private final boolean bTk;
    private com.bytedance.adsdk.NP.EW.NP.EW<ColorFilter, ColorFilter> dZO;
    private final String oA;
    private final com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> oIF;

    public fg(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.lc.lc.EW ew, com.bytedance.adsdk.NP.lc.NP.UtC utC) {
        super(seuVar, ew, utC.oIF().EW(), utC.dZO().EW(), utC.seu(), utC.lc(), utC.Zd(), utC.oA(), utC.bTk());
        this.Zd = ew;
        this.oA = utC.EW();
        this.bTk = utC.AJB();
        com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> EW = utC.NP().EW();
        this.oIF = EW;
        EW.EW(this);
        ew.EW(EW);
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.EW, com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(Canvas canvas, Matrix matrix, int i) {
        if (this.bTk) {
            return;
        }
        this.NP.setColor(((com.bytedance.adsdk.NP.EW.NP.NP) this.oIF).seu());
        com.bytedance.adsdk.NP.EW.NP.EW<ColorFilter, ColorFilter> ew = this.dZO;
        if (ew != null) {
            this.NP.setColorFilter(ew.oIF());
        }
        super.EW(canvas, matrix, i);
    }
}
