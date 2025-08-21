package com.bytedance.adsdk.NP.EW.NP;

import android.graphics.PointF;
import java.util.Collections;
/* loaded from: classes.dex */
public class Wd extends EW<PointF, PointF> {
    protected com.bytedance.adsdk.NP.oIF.NP<Float> Zd;
    private final PointF bTk;
    private final EW<Float, Float> dZO;
    protected com.bytedance.adsdk.NP.oIF.NP<Float> oA;
    private final PointF oIF;
    private final EW<Float, Float> seu;

    public Wd(EW<Float, Float> ew, EW<Float, Float> ew2) {
        super(Collections.emptyList());
        this.bTk = new PointF();
        this.oIF = new PointF();
        this.dZO = ew;
        this.seu = ew2;
        EW(dZO());
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW
    /* renamed from: NP */
    public PointF EW(com.bytedance.adsdk.NP.oIF.EW<PointF> ew, float f) {
        if (this.Zd != null && this.dZO.lc() != null) {
            this.dZO.oA();
            throw null;
        } else if (this.oA != null && this.seu.lc() != null) {
            this.seu.oA();
            throw null;
        } else {
            this.oIF.set(this.bTk.x, 0.0f);
            PointF pointF = this.oIF;
            pointF.set(pointF.x, this.bTk.y);
            return this.oIF;
        }
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW
    /* renamed from: seu */
    public PointF oIF() {
        return EW(null, 0.0f);
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW
    public void EW(float f) {
        this.dZO.EW(f);
        this.seu.EW(f);
        this.bTk.set(this.dZO.oIF().floatValue(), this.seu.oIF().floatValue());
        for (int i = 0; i < this.EW.size(); i++) {
            this.EW.get(i).EW();
        }
    }
}
