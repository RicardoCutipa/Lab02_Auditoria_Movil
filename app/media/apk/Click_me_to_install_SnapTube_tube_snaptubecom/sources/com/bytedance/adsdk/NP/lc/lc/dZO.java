package com.bytedance.adsdk.NP.lc.lc;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
/* loaded from: classes.dex */
public class dZO extends EW {
    private final Path AJB;
    private final oA YB;
    private final Paint dZO;
    private final RectF oIF;
    private final float[] seu;
    private com.bytedance.adsdk.NP.EW.NP.EW<ColorFilter, ColorFilter> ypP;

    public dZO(com.bytedance.adsdk.NP.seu seuVar, oA oAVar) {
        super(seuVar, oAVar);
        this.oIF = new RectF();
        com.bytedance.adsdk.NP.EW.EW ew = new com.bytedance.adsdk.NP.EW.EW();
        this.dZO = ew;
        this.seu = new float[8];
        this.AJB = new Path();
        this.YB = oAVar;
        ew.setAlpha(0);
        ew.setStyle(Paint.Style.FILL);
        ew.setColor(oAVar.Mw());
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW, com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(RectF rectF, Matrix matrix, boolean z) {
        super.EW(rectF, matrix, z);
        this.oIF.set(0.0f, 0.0f, this.YB.UtC(), this.YB.PS());
        this.EW.mapRect(this.oIF);
        rectF.set(this.oIF);
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW
    public void NP(Canvas canvas, Matrix matrix, int i) {
        int intValue;
        super.NP(canvas, matrix, i);
        int alpha = Color.alpha(this.YB.Mw());
        if (alpha == 0) {
            return;
        }
        if (this.Zd.EW() == null) {
            intValue = 100;
        } else {
            intValue = this.Zd.EW().oIF().intValue();
        }
        int i2 = (int) ((i / 255.0f) * (((alpha / 255.0f) * intValue) / 100.0f) * 255.0f);
        this.dZO.setAlpha(i2);
        com.bytedance.adsdk.NP.EW.NP.EW<ColorFilter, ColorFilter> ew = this.ypP;
        if (ew != null) {
            this.dZO.setColorFilter(ew.oIF());
        }
        if (i2 > 0) {
            float[] fArr = this.seu;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.YB.UtC();
            float[] fArr2 = this.seu;
            fArr2[3] = 0.0f;
            fArr2[4] = this.YB.UtC();
            this.seu[5] = this.YB.PS();
            float[] fArr3 = this.seu;
            fArr3[6] = 0.0f;
            fArr3[7] = this.YB.PS();
            matrix.mapPoints(this.seu);
            this.AJB.reset();
            Path path = this.AJB;
            float[] fArr4 = this.seu;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.AJB;
            float[] fArr5 = this.seu;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.AJB;
            float[] fArr6 = this.seu;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.AJB;
            float[] fArr7 = this.seu;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.AJB;
            float[] fArr8 = this.seu;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.AJB.close();
            canvas.drawPath(this.AJB, this.dZO);
        }
    }
}
