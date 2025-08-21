package com.bytedance.adsdk.NP.lc.lc;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.bytedance.adsdk.NP.AJB;
/* loaded from: classes.dex */
public class Zd extends EW {
    private final Rect AJB;
    private com.bytedance.adsdk.NP.EW.NP.EW<ColorFilter, ColorFilter> YB;
    private final Paint dZO;
    protected final AJB oIF;
    private final Rect seu;
    private com.bytedance.adsdk.NP.EW.NP.EW<Bitmap, Bitmap> ypP;

    public Zd(com.bytedance.adsdk.NP.seu seuVar, oA oAVar) {
        super(seuVar, oAVar);
        this.dZO = new com.bytedance.adsdk.NP.EW.EW(3);
        this.seu = new Rect();
        this.AJB = new Rect();
        this.oIF = seuVar.bTk(oAVar.oIF());
    }

    private Bitmap ypP() {
        Bitmap oIF;
        com.bytedance.adsdk.NP.EW.NP.EW<Bitmap, Bitmap> ew = this.ypP;
        if (ew != null && (oIF = ew.oIF()) != null) {
            return oIF;
        }
        Bitmap oA = this.NP.oA(this.lc.oIF());
        if (oA != null) {
            return oA;
        }
        AJB ajb = this.oIF;
        if (ajb != null) {
            return ajb.AJB();
        }
        return null;
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW, com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(RectF rectF, Matrix matrix, boolean z) {
        super.EW(rectF, matrix, z);
        if (this.oIF != null) {
            float EW = com.bytedance.adsdk.NP.bTk.bTk.EW();
            rectF.set(0.0f, 0.0f, this.oIF.EW() * EW, this.oIF.NP() * EW);
            this.EW.mapRect(rectF);
        }
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW
    public void NP(Canvas canvas, Matrix matrix, int i) {
        super.NP(canvas, matrix, i);
        Bitmap ypP = ypP();
        if (ypP != null && !ypP.isRecycled() && this.oIF != null) {
            float EW = com.bytedance.adsdk.NP.bTk.bTk.EW();
            this.dZO.setAlpha(i);
            com.bytedance.adsdk.NP.EW.NP.EW<ColorFilter, ColorFilter> ew = this.YB;
            if (ew != null) {
                this.dZO.setColorFilter(ew.oIF());
            }
            canvas.save();
            canvas.concat(matrix);
            this.seu.set(0, 0, ypP.getWidth(), ypP.getHeight());
            if (this.NP.Zd()) {
                this.AJB.set(0, 0, (int) (this.oIF.EW() * EW), (int) (this.oIF.NP() * EW));
            } else {
                this.AJB.set(0, 0, (int) (ypP.getWidth() * EW), (int) (ypP.getHeight() * EW));
            }
            canvas.drawBitmap(ypP, this.seu, this.AJB, this.dZO);
            canvas.restore();
        }
    }
}
