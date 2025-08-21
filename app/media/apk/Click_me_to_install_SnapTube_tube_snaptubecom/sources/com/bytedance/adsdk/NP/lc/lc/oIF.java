package com.bytedance.adsdk.NP.lc.lc;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.adsdk.NP.lc.NP.Mw;
import com.bytedance.adsdk.NP.oA.AJB;
import java.util.Collections;
/* loaded from: classes.dex */
public class oIF extends EW {
    private final NP dZO;
    private final com.bytedance.adsdk.NP.EW.EW.Zd oIF;

    public oIF(com.bytedance.adsdk.NP.seu seuVar, oA oAVar, NP np, com.bytedance.adsdk.NP.oIF oif) {
        super(seuVar, oAVar);
        this.dZO = np;
        com.bytedance.adsdk.NP.EW.EW.Zd zd = new com.bytedance.adsdk.NP.EW.EW.Zd(seuVar, this, new Mw("__container", oAVar.Wd(), false), oif);
        this.oIF = zd;
        zd.EW(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW
    public com.bytedance.adsdk.NP.lc.NP.EW AJB() {
        com.bytedance.adsdk.NP.lc.NP.EW AJB = super.AJB();
        if (AJB != null) {
            return AJB;
        }
        return this.dZO.AJB();
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW, com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(RectF rectF, Matrix matrix, boolean z) {
        super.EW(rectF, matrix, z);
        this.oIF.EW(rectF, this.EW, z);
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW
    public void NP(Canvas canvas, Matrix matrix, int i) {
        super.NP(canvas, matrix, i);
        this.oIF.EW(canvas, matrix, i);
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW
    public AJB YB() {
        AJB YB = super.YB();
        if (YB != null) {
            return YB;
        }
        return this.dZO.YB();
    }
}
