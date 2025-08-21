package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class Wd extends com.bytedance.sdk.openadsdk.core.oA.Zd {
    private Paint EW;
    private RectF NP;

    public Wd(Context context) {
        super(context);
        EW();
    }

    private void EW() {
        Paint paint = new Paint();
        this.EW = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.EW.setColor(Color.parseColor("#99333333"));
        this.EW.setAntiAlias(true);
        this.EW.setStrokeWidth(0.0f);
        this.NP = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.NP;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, rectF.bottom / 2.0f, this.EW);
        super.onDraw(canvas);
    }

    @Override // com.bytedance.sdk.openadsdk.core.oA.Zd, android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.NP.right != getMeasuredWidth() || this.NP.bottom != getMeasuredHeight()) {
            this.NP.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
    }
}
