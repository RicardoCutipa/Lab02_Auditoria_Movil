package com.snaptube.premium.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatImageView;
import com.wandoujia.base.R$bool;
import o.ev8;
/* loaded from: classes4.dex */
public class PointImageView extends AppCompatImageView {
    public boolean a;
    public Paint b;
    public int c;
    public boolean d;

    public PointImageView(Context context) {
        this(context, null);
    }

    private void init() {
        this.c = c(3);
        Paint paint = new Paint();
        this.b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.b.setColor(-65536);
        this.b.setAntiAlias(true);
        this.d = getContext().getResources().getBoolean(R$bool.is_right_to_left);
    }

    public final int c(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ev8.e(this, false);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.a) {
            return;
        }
        if (this.d) {
            int i = this.c;
            canvas.drawCircle(this.c / 2.0f, getPaddingTop() + (i / 2.0f), i, this.b);
            return;
        }
        int i2 = this.c;
        canvas.drawCircle((getWidth() - getPaddingRight()) - (this.c / 2.0f), getPaddingTop() + (i2 / 2.0f), i2, this.b);
    }

    public void setColor(int i) {
        this.b.setColor(i);
    }

    public void setHaveMessage(boolean z) {
        this.a = z;
        invalidate();
    }

    public void setRadius(int i) {
        this.c = i;
    }

    public PointImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = false;
        this.c = 0;
        this.d = false;
        init();
    }
}
