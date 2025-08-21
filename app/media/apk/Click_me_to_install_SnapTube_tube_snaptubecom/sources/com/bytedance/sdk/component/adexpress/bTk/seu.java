package com.bytedance.sdk.component.adexpress.bTk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
/* loaded from: classes.dex */
public class seu extends View {
    private int EW;
    private int NP;
    private Paint Zd;
    private int bTk;
    private int dZO;
    private final RectF lc;
    private Paint oA;
    private Paint oIF;

    public seu(Context context) {
        super(context);
        this.lc = new RectF();
        EW();
    }

    private void EW() {
        Paint paint = new Paint();
        this.Zd = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.oIF = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.oA = paint3;
        paint3.setAntiAlias(true);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.lc;
        int i = this.bTk;
        canvas.drawRoundRect(rectF, i, i, this.oA);
        RectF rectF2 = this.lc;
        int i2 = this.bTk;
        canvas.drawRoundRect(rectF2, i2, i2, this.Zd);
        int i3 = this.EW;
        int i4 = this.NP;
        canvas.drawLine(i3 * 0.3f, i4 * 0.3f, i3 * 0.7f, i4 * 0.7f, this.oIF);
        int i5 = this.EW;
        int i6 = this.NP;
        canvas.drawLine(i5 * 0.7f, i6 * 0.3f, i5 * 0.3f, i6 * 0.7f, this.oIF);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.EW = i;
        this.NP = i2;
        RectF rectF = this.lc;
        int i5 = this.dZO;
        rectF.set(i5, i5, i - i5, i2 - i5);
    }

    public void setBgColor(int i) {
        this.oA.setStyle(Paint.Style.FILL);
        this.oA.setColor(i);
    }

    public void setDislikeColor(int i) {
        this.oIF.setColor(i);
    }

    public void setDislikeWidth(int i) {
        this.oIF.setStrokeWidth(i);
    }

    public void setRadius(int i) {
        this.bTk = i;
    }

    public void setStrokeColor(int i) {
        this.Zd.setStyle(Paint.Style.STROKE);
        this.Zd.setColor(i);
    }

    public void setStrokeWidth(int i) {
        this.Zd.setStrokeWidth(i);
        this.dZO = i;
    }
}
