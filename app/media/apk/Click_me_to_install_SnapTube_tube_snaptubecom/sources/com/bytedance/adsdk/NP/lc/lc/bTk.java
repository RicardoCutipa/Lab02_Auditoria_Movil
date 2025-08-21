package com.bytedance.adsdk.NP.lc.lc;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
/* loaded from: classes.dex */
public class bTk extends EW {
    public bTk(com.bytedance.adsdk.NP.seu seuVar, oA oAVar) {
        super(seuVar, oAVar);
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW, com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(RectF rectF, Matrix matrix, boolean z) {
        super.EW(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW
    public void NP(Canvas canvas, Matrix matrix, int i) {
        super.NP(canvas, matrix, i);
    }
}
