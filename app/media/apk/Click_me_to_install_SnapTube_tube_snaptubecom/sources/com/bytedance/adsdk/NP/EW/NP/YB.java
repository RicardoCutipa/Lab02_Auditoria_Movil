package com.bytedance.adsdk.NP.EW.NP;

import android.graphics.PointF;
import java.util.List;
/* loaded from: classes.dex */
public class YB extends oIF<PointF> {
    private final PointF Zd;

    public YB(List<com.bytedance.adsdk.NP.oIF.EW<PointF>> list) {
        super(list);
        this.Zd = new PointF();
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW
    /* renamed from: NP */
    public PointF EW(com.bytedance.adsdk.NP.oIF.EW<PointF> ew, float f) {
        return EW(ew, f, f, f);
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW
    /* renamed from: NP */
    public PointF EW(com.bytedance.adsdk.NP.oIF.EW<PointF> ew, float f, float f2, float f3) {
        PointF pointF;
        PointF pointF2 = ew.EW;
        if (pointF2 != null && (pointF = ew.NP) != null) {
            PointF pointF3 = pointF2;
            PointF pointF4 = pointF;
            if (this.lc == null) {
                PointF pointF5 = this.Zd;
                float f4 = pointF3.x;
                float f5 = pointF3.y;
                pointF5.set(f4 + (f2 * (pointF4.x - f4)), f5 + (f3 * (pointF4.y - f5)));
                return this.Zd;
            }
            ew.oIF.floatValue();
            Zd();
            dZO();
            throw null;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
