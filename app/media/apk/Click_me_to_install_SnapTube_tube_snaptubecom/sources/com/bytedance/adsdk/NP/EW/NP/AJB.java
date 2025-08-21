package com.bytedance.adsdk.NP.EW.NP;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
/* loaded from: classes.dex */
public class AJB extends oIF<PointF> {
    private final PointF Zd;
    private final PathMeasure bTk;
    private final float[] oA;
    private seu oIF;

    public AJB(List<? extends com.bytedance.adsdk.NP.oIF.EW<PointF>> list) {
        super(list);
        this.Zd = new PointF();
        this.oA = new float[2];
        this.bTk = new PathMeasure();
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW
    /* renamed from: NP */
    public PointF EW(com.bytedance.adsdk.NP.oIF.EW<PointF> ew, float f) {
        seu seuVar = (seu) ew;
        Path NP = seuVar.NP();
        if (NP == null) {
            return ew.EW;
        }
        if (this.lc == null) {
            if (this.oIF != seuVar) {
                this.bTk.setPath(NP, false);
                this.oIF = seuVar;
            }
            PathMeasure pathMeasure = this.bTk;
            pathMeasure.getPosTan(f * pathMeasure.getLength(), this.oA, null);
            PointF pointF = this.Zd;
            float[] fArr = this.oA;
            pointF.set(fArr[0], fArr[1]);
            return this.Zd;
        }
        seuVar.oIF.floatValue();
        Zd();
        dZO();
        throw null;
    }
}
