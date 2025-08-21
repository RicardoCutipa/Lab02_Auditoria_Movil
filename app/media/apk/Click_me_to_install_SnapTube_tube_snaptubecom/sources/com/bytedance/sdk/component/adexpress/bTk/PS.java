package com.bytedance.sdk.component.adexpress.bTk;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
/* loaded from: classes.dex */
public class PS extends View {
    private Context EW;
    private Paint NP;
    private float Zd;
    private int bTk;
    private RectF lc;
    private ValueAnimator oA;
    private boolean oIF;

    public PS(Context context) {
        super(context);
        this.bTk = 1500;
        this.EW = context;
        Paint paint = new Paint();
        this.NP = paint;
        paint.setAntiAlias(true);
        this.NP.setStyle(Paint.Style.STROKE);
        this.NP.setStrokeWidth(10.0f);
        this.NP.setColor(Color.parseColor("#80FFFFFF"));
        this.lc = new RectF();
    }

    public void NP() {
        ValueAnimator valueAnimator = this.oA;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void lc() {
        this.oIF = true;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.oIF) {
            return;
        }
        canvas.drawArc(this.lc, 270.0f, this.Zd, false, this.NP);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.lc.set(5.0f, 5.0f, i - 5, i2 - 5);
    }

    public void setDuration(int i) {
        this.bTk = i;
    }

    public void EW() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.oA = ofFloat;
        ofFloat.setDuration(this.bTk);
        this.oA.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.bTk.PS.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PS.this.Zd = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                PS.this.requestLayout();
            }
        });
        this.oA.start();
    }
}
