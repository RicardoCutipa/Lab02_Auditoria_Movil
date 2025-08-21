package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
/* loaded from: classes.dex */
public class Jjt extends com.bytedance.sdk.openadsdk.core.oA.dZO {
    private Paint EW;
    private RectF NP;
    private int lc;

    public Jjt(Context context) {
        this(context, null);
    }

    private void EW() {
        setTextColor(-1);
        Paint paint = new Paint();
        this.EW = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.EW.setColor(Color.parseColor("#99333333"));
        this.EW.setAntiAlias(true);
        this.EW.setStrokeWidth(0.0f);
        this.NP = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.NP;
        float f = rectF.bottom;
        canvas.drawRoundRect(rectF, f / 2.0f, f / 2.0f, this.EW);
        canvas.translate((this.NP.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), 0.0f);
        super.onDraw(canvas);
    }

    @Override // com.bytedance.sdk.openadsdk.core.oA.dZO, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth > 0 && measuredHeight > 0) {
            int measureText = (int) getPaint().measureText("00");
            this.lc = measureText;
            if (measuredWidth < measureText) {
                measuredWidth = measureText;
            }
            int i3 = measuredWidth + ((measuredHeight / 2) * 2);
            setMeasuredDimension(i3, measuredHeight);
            this.NP.set(0.0f, 0.0f, i3, measuredHeight);
            return;
        }
        this.NP.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public Jjt(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Jjt(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.lc = 0;
        EW();
    }
}
