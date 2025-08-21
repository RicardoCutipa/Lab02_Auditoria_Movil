package com.snaptube.downloader.star;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.snaptube.premium.R$styleable;
import o.mn5;
/* loaded from: classes3.dex */
public class CBRatingBar extends View {
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public int k;
    public int l;
    public float m;
    public float n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f373o;
    public int p;
    public int q;
    public boolean r;
    public int s;
    public int t;
    public Path u;
    public String v;
    public int w;
    public int x;

    public CBRatingBar(Context context) {
        this(context, null);
    }

    public final void a(PointF pointF) {
        float f = pointF.x;
        int i = this.e;
        int i2 = this.f;
        int i3 = this.g;
        if (f <= (i * i2) + ((i2 - 1) * i3) && pointF.y <= i) {
            int i4 = ((int) (f / (i + i3))) + 1;
            if (f > ((i + i3) * i4) - i3) {
                i4 = 0;
            }
            if (i4 > 0) {
                this.s = i4;
                if (this.x == 1) {
                    this.s = (i2 - i4) + 1;
                }
                k((this.m / i2) * this.s);
            }
        }
    }

    public final void b(Canvas canvas, Paint paint) {
        int i = 0;
        for (int i2 = 0; i2 < this.f; i2++) {
            canvas.drawPath(d(i), paint);
            i += this.e + this.g;
        }
    }

    public final Bitmap c(float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        int i = this.t;
        int i2 = this.e;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
        b(new Canvas(createBitmap), this.b);
        Bitmap createBitmap2 = Bitmap.createBitmap(this.t, this.e, config);
        Canvas canvas = new Canvas(createBitmap2);
        canvas.save();
        int i3 = this.x;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        f4 = 0.0f;
                        f5 = 0.0f;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    } else {
                        int i4 = this.e;
                        f2 = this.t;
                        f3 = i4;
                        f5 = i4 - f;
                        f4 = 0.0f;
                    }
                    canvas.clipRect(f4, f5, f2, f3);
                    canvas.drawRect(f4, f5, f2, f3, this.c);
                    canvas.restore();
                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, this.d);
                    return createBitmap2;
                }
                f3 = f;
                f2 = this.t;
            } else {
                int i5 = this.t;
                f4 = i5 - f;
                f2 = i5;
                f3 = this.e;
                f5 = 0.0f;
                canvas.clipRect(f4, f5, f2, f3);
                canvas.drawRect(f4, f5, f2, f3, this.c);
                canvas.restore();
                canvas.drawBitmap(createBitmap, 0.0f, 0.0f, this.d);
                return createBitmap2;
            }
        } else {
            f2 = f;
            f3 = this.e;
        }
        f4 = 0.0f;
        f5 = 0.0f;
        canvas.clipRect(f4, f5, f2, f3);
        canvas.drawRect(f4, f5, f2, f3, this.c);
        canvas.restore();
        canvas.drawBitmap(createBitmap, 0.0f, 0.0f, this.d);
        return createBitmap2;
    }

    public final Path d(int i) {
        Path path = new Path();
        Matrix matrix = new Matrix();
        matrix.setTranslate(i, 0.0f);
        path.addPath(this.u, matrix);
        return path;
    }

    public final void e(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CBRatingBar);
        this.e = obtainStyledAttributes.getDimensionPixelOffset(11, 20);
        this.f = obtainStyledAttributes.getInteger(1, 1);
        this.g = obtainStyledAttributes.getDimensionPixelOffset(12, 0);
        this.h = obtainStyledAttributes.getDimensionPixelOffset(15, 1);
        this.i = obtainStyledAttributes.getBoolean(10, true);
        this.j = obtainStyledAttributes.getColor(14, -65536);
        this.k = obtainStyledAttributes.getColor(5, -1);
        this.l = obtainStyledAttributes.getColor(2, -65536);
        this.m = obtainStyledAttributes.getFloat(6, 100.0f);
        this.n = obtainStyledAttributes.getFloat(9, 0.0f);
        this.f373o = obtainStyledAttributes.getBoolean(16, false);
        this.p = obtainStyledAttributes.getColor(13, -256);
        this.q = obtainStyledAttributes.getColor(4, -65536);
        this.r = obtainStyledAttributes.getBoolean(0, false);
        this.v = obtainStyledAttributes.getString(7);
        this.w = obtainStyledAttributes.getResourceId(8, -1);
        this.x = obtainStyledAttributes.getInteger(3, 0);
        float max = Math.max(this.n, 0.0f);
        this.n = max;
        this.n = Math.min(max, this.m);
        obtainStyledAttributes.recycle();
    }

    public final void f() {
        if (this.w != -1) {
            this.v = getResources().getString(this.w);
        }
        String str = this.v;
        if (str != null && !"".equals(str.trim().replace(" ", ""))) {
            this.u = mn5.d(this.v);
        }
        Path path = this.u;
        int i = this.e;
        j(path, i, i);
    }

    public final int g(int i) {
        float f;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            f = size;
        } else {
            float f2 = this.e;
            if (mode == Integer.MIN_VALUE) {
                f = Math.min(f2, size);
            } else {
                f = f2;
            }
        }
        return (int) f;
    }

    public int getCoverDir() {
        return this.x;
    }

    public int getEndColor() {
        return this.q;
    }

    public Path getPath() {
        return this.u;
    }

    public String getPathData() {
        return this.v;
    }

    public int getPathDataId() {
        return this.w;
    }

    public int getStarCount() {
        return this.f;
    }

    public int getStarCoverColor() {
        return this.l;
    }

    public int getStarFillColor() {
        return this.k;
    }

    public float getStarMaxProgress() {
        return this.m;
    }

    public float getStarProgress() {
        return this.n;
    }

    public int getStarSize() {
        return this.e;
    }

    public int getStarSpace() {
        return this.g;
    }

    public int getStarStrokeColor() {
        return this.j;
    }

    public int getStarStrokeWidth() {
        return this.h;
    }

    public int getStartColor() {
        return this.p;
    }

    public int getTouchCount() {
        return this.s;
    }

    public final int h(int i) {
        float f;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            f = size;
        } else {
            int i2 = this.e;
            int i3 = this.f;
            float f2 = (i2 * i3) + ((i3 - 1) * this.g);
            if (mode == Integer.MIN_VALUE) {
                f = Math.min(f2, size);
            } else {
                f = f2;
            }
        }
        int i4 = (int) f;
        this.t = i4;
        return i4;
    }

    public final void i(boolean z) {
        if (z) {
            requestLayout();
        }
        invalidate();
    }

    public void j(Path path, float f, float f2) {
        RectF rectF = new RectF(0.0f, 0.0f, f, f2);
        RectF rectF2 = new RectF();
        path.computeBounds(rectF2, true);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.FILL);
        path.transform(matrix);
    }

    public CBRatingBar k(float f) {
        this.n = Math.min(Math.max(0.0f, f), this.m);
        i(false);
        return this;
    }

    public final void l() {
        float f;
        float f2;
        float f3;
        float f4;
        this.c.reset();
        this.c.setAntiAlias(true);
        this.c.setStyle(Paint.Style.FILL);
        if (!this.f373o) {
            this.c.setColor(this.l);
            return;
        }
        int i = this.x;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        f2 = 0.0f;
                    } else {
                        f3 = this.e;
                        f2 = 0.0f;
                        f = 0.0f;
                    }
                } else {
                    f4 = this.e;
                    f2 = 0.0f;
                    f3 = 0.0f;
                    f = 0.0f;
                    this.c.setShader(new LinearGradient(f2, f3, f, f4, this.p, this.q, Shader.TileMode.CLAMP));
                }
            } else {
                f2 = this.t;
            }
            f3 = 0.0f;
            f = 0.0f;
        } else {
            f = this.t;
            f2 = 0.0f;
            f3 = 0.0f;
        }
        f4 = 0.0f;
        this.c.setShader(new LinearGradient(f2, f3, f, f4, this.p, this.q, Shader.TileMode.CLAMP));
    }

    public final void m() {
        this.b.setStyle(Paint.Style.FILL_AND_STROKE);
        this.b.setColor(this.k);
    }

    public final void n() {
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(this.h);
        this.a.setColor(this.j);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.n;
        float f2 = this.m;
        float f3 = (float) (((this.t * f) * 1.0d) / f2);
        int i = this.x;
        if (i == 2 || i == 3) {
            f3 = (float) (((this.e * f) * 1.0d) / f2);
        }
        canvas.drawBitmap(c(f3), 0.0f, 0.0f, (Paint) null);
        if (this.i) {
            b(canvas, this.a);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(h(i), g(i2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        if (this.r && ((i = this.x) == 0 || i == 1)) {
            a(new PointF(motionEvent.getX(), motionEvent.getY()));
        }
        return super.onTouchEvent(motionEvent);
    }

    public CBRatingBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CBRatingBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.s = -1;
        this.u = new Path();
        e(context, attributeSet);
        f();
        int i2 = this.e;
        int i3 = this.f;
        this.t = (i2 * i3) + ((i3 - 1) * this.g);
        n();
        m();
        l();
        this.d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
    }
}
