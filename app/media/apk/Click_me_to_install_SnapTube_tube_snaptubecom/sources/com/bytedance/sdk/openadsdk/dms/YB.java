package com.bytedance.sdk.openadsdk.dms;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
/* loaded from: classes.dex */
public class YB extends View {
    private final Paint EW;
    private float NP;
    private float lc;

    public YB(Context context) {
        super(context);
        setBackgroundColor(Color.parseColor("#8A8A8A"));
        Paint paint = new Paint();
        this.EW = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.lc;
        if (f > 0.0f) {
            float f2 = this.NP;
            canvas.drawLine(0.0f, f2, f, f2, this.EW);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i2;
        this.NP = (1.0f * f) / 2.0f;
        this.EW.setStrokeWidth(f);
    }

    public void setProgress(float f) {
        this.lc = getWidth() * f;
        invalidate();
    }
}
