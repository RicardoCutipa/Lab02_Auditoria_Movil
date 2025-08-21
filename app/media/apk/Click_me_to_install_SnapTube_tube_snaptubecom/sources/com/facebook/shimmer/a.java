package com.facebook.shimmer;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
/* loaded from: classes2.dex */
public final class a extends Drawable {
    public final ValueAnimator.AnimatorUpdateListener a = new C0203a();
    public final Paint b;
    public final Rect c;
    public final Matrix d;
    public ValueAnimator e;
    public Shimmer f;

    /* renamed from: com.facebook.shimmer.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0203a implements ValueAnimator.AnimatorUpdateListener {
        public C0203a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.invalidateSelf();
        }
    }

    public a() {
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Rect();
        this.d = new Matrix();
        paint.setAntiAlias(true);
    }

    public boolean a() {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            return true;
        }
        return false;
    }

    public void b() {
        Shimmer shimmer;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null && !valueAnimator.isStarted() && (shimmer = this.f) != null && shimmer.p && getCallback() != null) {
            this.e.start();
        }
    }

    public final float c(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    public void d(Shimmer shimmer) {
        PorterDuff.Mode mode;
        this.f = shimmer;
        if (shimmer != null) {
            Paint paint = this.b;
            if (this.f.q) {
                mode = PorterDuff.Mode.DST_IN;
            } else {
                mode = PorterDuff.Mode.SRC_IN;
            }
            paint.setXfermode(new PorterDuffXfermode(mode));
        }
        g();
        h();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        float c;
        float c2;
        if (this.f != null && this.b.getShader() != null) {
            float tan = (float) Math.tan(Math.toRadians(this.f.n));
            float height = this.c.height() + (this.c.width() * tan);
            float width = this.c.width() + (tan * this.c.height());
            ValueAnimator valueAnimator = this.e;
            float f2 = 0.0f;
            if (valueAnimator != null) {
                f = valueAnimator.getAnimatedFraction();
            } else {
                f = 0.0f;
            }
            int i = this.f.d;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        c2 = c(-width, width, f);
                    } else {
                        c = c(height, -height, f);
                    }
                } else {
                    c2 = c(width, -width, f);
                }
                f2 = c2;
                c = 0.0f;
            } else {
                c = c(-height, height, f);
            }
            this.d.reset();
            this.d.setRotate(this.f.n, this.c.width() / 2.0f, this.c.height() / 2.0f);
            this.d.postTranslate(f2, c);
            this.b.getShader().setLocalMatrix(this.d);
            canvas.drawRect(this.c, this.b);
        }
    }

    public void e() {
        if (this.e != null && !a() && getCallback() != null) {
            this.e.start();
        }
    }

    public void f() {
        if (this.e != null && a()) {
            this.e.cancel();
        }
    }

    public final void g() {
        Shimmer shimmer;
        Shader radialGradient;
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (width != 0 && height != 0 && (shimmer = this.f) != null) {
            int d = shimmer.d(width);
            int a = this.f.a(height);
            Shimmer shimmer2 = this.f;
            boolean z = true;
            if (shimmer2.g != 1) {
                int i = shimmer2.d;
                if (i != 1 && i != 3) {
                    z = false;
                }
                if (z) {
                    d = 0;
                }
                if (!z) {
                    a = 0;
                }
                float f = a;
                Shimmer shimmer3 = this.f;
                radialGradient = new LinearGradient(0.0f, 0.0f, d, f, shimmer3.b, shimmer3.a, Shader.TileMode.CLAMP);
            } else {
                float f2 = a / 2.0f;
                float max = (float) (Math.max(d, a) / Math.sqrt(2.0d));
                Shimmer shimmer4 = this.f;
                radialGradient = new RadialGradient(d / 2.0f, f2, max, shimmer4.b, shimmer4.a, Shader.TileMode.CLAMP);
            }
            this.b.setShader(radialGradient);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Shimmer shimmer = this.f;
        if (shimmer != null && (shimmer.f124o || shimmer.q)) {
            return -3;
        }
        return -1;
    }

    public final void h() {
        boolean z;
        if (this.f == null) {
            return;
        }
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            z = valueAnimator.isStarted();
            this.e.cancel();
            this.e.removeAllUpdateListeners();
        } else {
            z = false;
        }
        Shimmer shimmer = this.f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, ((float) (shimmer.u / shimmer.t)) + 1.0f);
        this.e = ofFloat;
        ofFloat.setRepeatMode(this.f.s);
        this.e.setRepeatCount(this.f.r);
        ValueAnimator valueAnimator2 = this.e;
        Shimmer shimmer2 = this.f;
        valueAnimator2.setDuration(shimmer2.t + shimmer2.u);
        this.e.addUpdateListener(this.a);
        if (z) {
            this.e.start();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.c.set(0, 0, rect.width(), rect.height());
        g();
        b();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
