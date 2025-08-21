package com.scwang.smartrefresh.layout.footer;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.scwang.smartrefresh.layout.R$styleable;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import o.ef6;
import o.if6;
import o.iv0;
import o.me7;
import o.tj7;
/* loaded from: classes3.dex */
public class BallPulseFooter extends InternalAbstract implements ef6 {
    public boolean d;
    public boolean e;
    public Paint f;
    public int g;
    public int h;
    public float i;
    public long j;
    public boolean k;
    public TimeInterpolator l;

    public BallPulseFooter(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public int b(if6 if6Var, boolean z) {
        this.k = false;
        this.j = 0L;
        this.f.setColor(this.g);
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f;
        int width = getWidth();
        int height = getHeight();
        float f2 = this.i;
        float min = (Math.min(width, height) - (f2 * 2.0f)) / 6.0f;
        float f3 = min * 2.0f;
        float f4 = (width / 2.0f) - (f2 + f3);
        float f5 = height / 2.0f;
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (i < 3) {
            int i2 = i + 1;
            long j = (currentTimeMillis - this.j) - (i2 * 120);
            if (j > 0) {
                f = ((float) (j % 750)) / 750.0f;
            } else {
                f = 0.0f;
            }
            float interpolation = this.l.getInterpolation(f);
            canvas.save();
            float f6 = i;
            canvas.translate((f3 * f6) + f4 + (this.i * f6), f5);
            if (interpolation < 0.5d) {
                float f7 = 1.0f - ((interpolation * 2.0f) * 0.7f);
                canvas.scale(f7, f7);
            } else {
                float f8 = ((interpolation * 2.0f) * 0.7f) - 0.4f;
                canvas.scale(f8, f8);
            }
            canvas.drawCircle(0.0f, 0.0f, min, this.f);
            canvas.restore();
            i = i2;
        }
        super.dispatchDraw(canvas);
        if (this.k) {
            invalidate();
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public void h(if6 if6Var, int i, int i2) {
        if (this.k) {
            return;
        }
        invalidate();
        this.k = true;
        this.j = System.currentTimeMillis();
        this.f.setColor(this.h);
    }

    public BallPulseFooter j(int i) {
        this.h = i;
        this.e = true;
        if (this.k) {
            this.f.setColor(i);
        }
        return this;
    }

    public BallPulseFooter k(int i) {
        this.g = i;
        this.d = true;
        if (!this.k) {
            this.f.setColor(i);
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (!this.e && iArr.length > 1) {
            j(iArr[0]);
            this.e = false;
        }
        if (!this.d) {
            if (iArr.length > 1) {
                k(iArr[1]);
            } else if (iArr.length > 0) {
                k(iv0.k(-1711276033, iArr[0]));
            }
            this.d = false;
        }
    }

    public BallPulseFooter(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.g = -1118482;
        this.h = -1615546;
        this.j = 0L;
        this.k = false;
        this.l = new AccelerateDecelerateInterpolator();
        setMinimumHeight(me7.d(60.0f));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BallPulseFooter);
        Paint paint = new Paint();
        this.f = paint;
        paint.setColor(-1);
        this.f.setStyle(Paint.Style.FILL);
        this.f.setAntiAlias(true);
        tj7 tj7Var = tj7.d;
        this.b = tj7Var;
        this.b = tj7.i[obtainStyledAttributes.getInt(R$styleable.BallPulseFooter_srlClassicsSpinnerStyle, tj7Var.a)];
        int i = R$styleable.BallPulseFooter_srlNormalColor;
        if (obtainStyledAttributes.hasValue(i)) {
            k(obtainStyledAttributes.getColor(i, 0));
        }
        int i2 = R$styleable.BallPulseFooter_srlAnimatingColor;
        if (obtainStyledAttributes.hasValue(i2)) {
            j(obtainStyledAttributes.getColor(i2, 0));
        }
        obtainStyledAttributes.recycle();
        this.i = me7.d(4.0f);
    }
}
