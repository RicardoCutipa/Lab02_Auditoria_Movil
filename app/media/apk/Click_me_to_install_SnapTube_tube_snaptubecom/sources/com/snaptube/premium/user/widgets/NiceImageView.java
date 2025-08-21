package com.snaptube.premium.user.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.snaptube.premium.R$styleable;
import o.jk1;
/* loaded from: classes4.dex */
public class NiceImageView extends AppCompatImageView {
    public Context a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public Xfermode n;

    /* renamed from: o  reason: collision with root package name */
    public int f471o;
    public int p;
    public float q;
    public float[] r;
    public float[] s;
    public RectF t;
    public RectF u;
    public Paint v;
    public Path w;
    public Path x;

    public NiceImageView(Context context) {
        this(context, null);
    }

    public final void c() {
        if (this.b) {
            return;
        }
        int i = 0;
        if (this.h <= 0) {
            float[] fArr = this.r;
            int i2 = this.i;
            float f = i2;
            fArr[1] = f;
            fArr[0] = f;
            int i3 = this.j;
            float f2 = i3;
            fArr[3] = f2;
            fArr[2] = f2;
            int i4 = this.l;
            float f3 = i4;
            fArr[5] = f3;
            fArr[4] = f3;
            int i5 = this.k;
            float f4 = i5;
            fArr[7] = f4;
            fArr[6] = f4;
            float[] fArr2 = this.s;
            int i6 = this.d;
            float f5 = i2 - (i6 / 2.0f);
            fArr2[1] = f5;
            fArr2[0] = f5;
            float f6 = i3 - (i6 / 2.0f);
            fArr2[3] = f6;
            fArr2[2] = f6;
            float f7 = i4 - (i6 / 2.0f);
            fArr2[5] = f7;
            fArr2[4] = f7;
            float f8 = i5 - (i6 / 2.0f);
            fArr2[7] = f8;
            fArr2[6] = f8;
            return;
        }
        while (true) {
            float[] fArr3 = this.r;
            if (i < fArr3.length) {
                int i7 = this.h;
                fArr3[i] = i7;
                this.s[i] = i7 - (this.d / 2.0f);
                i++;
            } else {
                return;
            }
        }
    }

    public final void d(boolean z) {
        if (z) {
            this.h = 0;
        }
        c();
        j();
        invalidate();
    }

    public final void e() {
        if (!this.b) {
            this.f = 0;
        }
    }

    public final void f(Canvas canvas) {
        if (this.b) {
            int i = this.d;
            if (i > 0) {
                g(canvas, i, this.e, this.q - (i / 2.0f));
            }
            int i2 = this.f;
            if (i2 > 0) {
                g(canvas, i2, this.g, (this.q - this.d) - (i2 / 2.0f));
                return;
            }
            return;
        }
        int i3 = this.d;
        if (i3 > 0) {
            h(canvas, i3, this.e, this.u, this.r);
        }
    }

    public final void g(Canvas canvas, int i, int i2, float f) {
        i(i, i2);
        this.w.addCircle(this.f471o / 2.0f, this.p / 2.0f, f, Path.Direction.CCW);
        canvas.drawPath(this.w, this.v);
    }

    public final void h(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        i(i, i2);
        this.w.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.w, this.v);
    }

    public final void i(int i, int i2) {
        this.w.reset();
        this.v.setStrokeWidth(i);
        this.v.setColor(i2);
        this.v.setStyle(Paint.Style.STROKE);
    }

    public final void j() {
        if (!this.b) {
            RectF rectF = this.u;
            int i = this.d;
            rectF.set(i / 2.0f, i / 2.0f, this.f471o - (i / 2.0f), this.p - (i / 2.0f));
        }
    }

    public final void k() {
        if (this.b) {
            float min = Math.min(this.f471o, this.p) / 2.0f;
            this.q = min;
            RectF rectF = this.t;
            int i = this.f471o;
            int i2 = this.p;
            rectF.set((i / 2.0f) - min, (i2 / 2.0f) - min, (i / 2.0f) + min, (i2 / 2.0f) + min);
            return;
        }
        this.t.set(0.0f, 0.0f, this.f471o, this.p);
        if (this.c) {
            this.t = this.u;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.saveLayer(this.t, null, 31);
        if (!this.c) {
            int i = this.f471o;
            int i2 = this.d;
            int i3 = this.f;
            int i4 = this.p;
            canvas.scale((((i - (i2 * 2)) - (i3 * 2)) * 1.0f) / i, (((i4 - (i2 * 2)) - (i3 * 2)) * 1.0f) / i4, i / 2.0f, i4 / 2.0f);
        }
        super.onDraw(canvas);
        this.v.reset();
        this.w.reset();
        if (this.b) {
            this.w.addCircle(this.f471o / 2.0f, this.p / 2.0f, this.q, Path.Direction.CCW);
        } else {
            this.w.addRoundRect(this.t, this.s, Path.Direction.CCW);
        }
        this.v.setAntiAlias(true);
        this.v.setStyle(Paint.Style.FILL);
        this.v.setXfermode(this.n);
        if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.w, this.v);
        } else {
            this.x.addRect(this.t, Path.Direction.CCW);
            this.x.op(this.w, Path.Op.DIFFERENCE);
            canvas.drawPath(this.x, this.v);
        }
        this.v.setXfermode(null);
        int i5 = this.m;
        if (i5 != 0) {
            this.v.setColor(i5);
            canvas.drawPath(this.w, this.v);
        }
        canvas.restore();
        f(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f471o = i;
        this.p = i2;
        j();
        k();
    }

    public void setBorderColor(@ColorInt int i) {
        this.e = i;
        invalidate();
    }

    public void setBorderWidth(int i) {
        this.d = jk1.b(this.a, i);
        d(false);
    }

    public void setCornerBottomLeftRadius(int i) {
        this.k = jk1.b(this.a, i);
        d(true);
    }

    public void setCornerBottomRightRadius(int i) {
        this.l = jk1.b(this.a, i);
        d(true);
    }

    public void setCornerRadius(int i) {
        this.h = jk1.b(this.a, i);
        d(false);
    }

    public void setCornerTopLeftRadius(int i) {
        this.i = jk1.b(this.a, i);
        d(true);
    }

    public void setCornerTopRightRadius(int i) {
        this.j = jk1.b(this.a, i);
        d(true);
    }

    public void setInnerBorderColor(@ColorInt int i) {
        this.g = i;
        invalidate();
    }

    public void setInnerBorderWidth(int i) {
        this.f = jk1.b(this.a, i);
        e();
        invalidate();
    }

    public void setMaskColor(@ColorInt int i) {
        this.m = i;
        invalidate();
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = -1;
        this.g = -1;
        this.a = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.NiceImageView, 0, 0);
        for (int i2 = 0; i2 < obtainStyledAttributes.getIndexCount(); i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 10) {
                this.c = obtainStyledAttributes.getBoolean(index, this.c);
            } else if (index == 9) {
                this.b = obtainStyledAttributes.getBoolean(index, this.b);
            } else if (index == 1) {
                this.d = obtainStyledAttributes.getDimensionPixelSize(index, this.d);
            } else if (index == 0) {
                this.e = obtainStyledAttributes.getColor(index, this.e);
            } else if (index == 8) {
                this.f = obtainStyledAttributes.getDimensionPixelSize(index, this.f);
            } else if (index == 7) {
                this.g = obtainStyledAttributes.getColor(index, this.g);
            } else if (index == 4) {
                this.h = obtainStyledAttributes.getDimensionPixelSize(index, this.h);
            } else if (index == 5) {
                this.i = obtainStyledAttributes.getDimensionPixelSize(index, this.i);
            } else if (index == 6) {
                this.j = obtainStyledAttributes.getDimensionPixelSize(index, this.j);
            } else if (index == 2) {
                this.k = obtainStyledAttributes.getDimensionPixelSize(index, this.k);
            } else if (index == 3) {
                this.l = obtainStyledAttributes.getDimensionPixelSize(index, this.l);
            } else if (index == 11) {
                this.m = obtainStyledAttributes.getColor(index, this.m);
            }
        }
        obtainStyledAttributes.recycle();
        this.r = new float[8];
        this.s = new float[8];
        this.u = new RectF();
        this.t = new RectF();
        this.v = new Paint();
        this.w = new Path();
        if (Build.VERSION.SDK_INT <= 27) {
            this.n = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        } else {
            this.n = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            this.x = new Path();
        }
        c();
        e();
    }
}
