package com.ethanhua.skeleton.shimmerlayout;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.ethanhua.skeleton.R$color;
import com.ethanhua.skeleton.R$styleable;
/* loaded from: classes2.dex */
public class ShimmerLayout extends FrameLayout {
    public int a;
    public Rect b;
    public Paint c;
    public ValueAnimator d;
    public Bitmap e;
    public Bitmap f;
    public Canvas g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public float n;

    /* renamed from: o  reason: collision with root package name */
    public float f123o;
    public ViewTreeObserver.OnPreDrawListener p;
    public boolean q;

    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ShimmerLayout.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ShimmerLayout.this.o();
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ShimmerLayout.this.a = this.a + ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (ShimmerLayout.this.a + this.b >= 0) {
                ShimmerLayout.this.invalidate();
            }
        }
    }

    public ShimmerLayout(Context context) {
        this(context, null);
    }

    private float[] getGradientColorDistribution() {
        float[] fArr = {0.0f, 0.5f - (r1 / 2.0f), (r1 / 2.0f) + 0.5f, 1.0f};
        float f = this.f123o;
        return fArr;
    }

    private Bitmap getMaskBitmap() {
        if (this.f == null) {
            this.f = e(this.b.width(), getHeight());
        }
        return this.f;
    }

    private Animator getShimmerAnimation() {
        int i;
        ValueAnimator ofInt;
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        if (this.b == null) {
            this.b = c();
        }
        int width = getWidth();
        if (getWidth() > this.b.width()) {
            i = -width;
        } else {
            i = -this.b.width();
        }
        int width2 = this.b.width();
        int i2 = width - i;
        if (this.h) {
            ofInt = ValueAnimator.ofInt(i2, 0);
        } else {
            ofInt = ValueAnimator.ofInt(0, i2);
        }
        this.d = ofInt;
        ofInt.setDuration(this.k);
        this.d.setRepeatCount(-1);
        this.d.addUpdateListener(new b(i, width2));
        return this.d;
    }

    public final Rect c() {
        return new Rect(0, 0, d(), getHeight());
    }

    public final int d() {
        return (int) ((((getWidth() / 2) * this.n) / Math.cos(Math.toRadians(Math.abs(this.m)))) + (getHeight() * Math.tan(Math.toRadians(Math.abs(this.m)))));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.i && getWidth() > 0 && getHeight() > 0) {
            g(canvas);
        } else {
            super.dispatchDraw(canvas);
        }
    }

    public final Bitmap e(int i, int i2) {
        try {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }

    public final void f() {
        float f;
        if (this.c != null) {
            return;
        }
        int k = k(this.l);
        float width = (getWidth() / 2) * this.n;
        if (this.m >= 0) {
            f = getHeight();
        } else {
            f = 0.0f;
        }
        int i = this.l;
        int[] iArr = {k, i, i, k};
        float[] gradientColorDistribution = getGradientColorDistribution();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        ComposeShader composeShader = new ComposeShader(new LinearGradient(0.0f, f, ((float) Math.cos(Math.toRadians(this.m))) * width, f + (((float) Math.sin(Math.toRadians(this.m))) * width), iArr, gradientColorDistribution, tileMode), new BitmapShader(this.e, tileMode, tileMode), PorterDuff.Mode.DST_IN);
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
        this.c.setDither(true);
        this.c.setFilterBitmap(true);
        this.c.setShader(composeShader);
    }

    public final void g(Canvas canvas) {
        super.dispatchDraw(canvas);
        Bitmap maskBitmap = getMaskBitmap();
        this.e = maskBitmap;
        if (maskBitmap == null) {
            return;
        }
        if (this.g == null) {
            this.g = new Canvas(this.e);
        }
        this.g.drawColor(0, PorterDuff.Mode.CLEAR);
        this.g.save();
        this.g.translate(-this.a, 0.0f);
        super.dispatchDraw(this.g);
        this.g.restore();
        h(canvas);
        this.e = null;
    }

    public final void h(Canvas canvas) {
        f();
        canvas.save();
        canvas.translate(this.a, 0.0f);
        Rect rect = this.b;
        canvas.drawRect(rect.left, 0.0f, rect.width(), this.b.height(), this.c);
        canvas.restore();
    }

    public final void i() {
    }

    public final int j(int i) {
        int color;
        if (Build.VERSION.SDK_INT >= 23) {
            color = getContext().getColor(i);
            return color;
        }
        return getResources().getColor(i);
    }

    public final int k(int i) {
        return Color.argb(0, Color.red(i), Color.green(i), Color.blue(i));
    }

    public final void l() {
        this.g = null;
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            bitmap.recycle();
            this.f = null;
        }
    }

    public final void m() {
        if (this.i) {
            n();
            o();
        }
    }

    public final void n() {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.d.removeAllUpdateListeners();
        }
        this.d = null;
        this.c = null;
        this.i = false;
        l();
    }

    public void o() {
        if (this.q || this.i) {
            return;
        }
        if (getWidth() == 0) {
            this.p = new a();
            getViewTreeObserver().addOnPreDrawListener(this.p);
            return;
        }
        getShimmerAnimation().start();
        this.i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.q = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.q = true;
        n();
        super.onDetachedFromWindow();
    }

    public void p() {
        if (this.p != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.p);
        }
        n();
    }

    public void setAnimationReversed(boolean z) {
        this.h = z;
        m();
    }

    public void setGradientCenterColorWidth(float f) {
        if (f > 0.0f && 1.0f > f) {
            this.f123o = f;
            m();
            return;
        }
        throw new IllegalArgumentException(String.format("gradientCenterColorWidth value must be higher than %d and less than %d", (byte) 0, (byte) 1));
    }

    public void setMaskWidth(float f) {
        if (f > 0.0f && 1.0f >= f) {
            this.n = f;
            m();
            return;
        }
        throw new IllegalArgumentException(String.format("maskWidth value must be higher than %d and less or equal to %d", (byte) 0, (byte) 1));
    }

    public void setShimmerAngle(int i) {
        if (i >= -45 && 45 >= i) {
            this.m = i;
            m();
            return;
        }
        throw new IllegalArgumentException(String.format("shimmerAngle value must be between %d and %d", (byte) -45, (byte) 45));
    }

    public void setShimmerAnimationDuration(int i) {
        this.k = i;
        m();
    }

    public void setShimmerColor(int i) {
        this.l = i;
        m();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            if (this.j) {
                o();
                return;
            }
            return;
        }
        p();
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setWillNotDraw(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.ShimmerLayout, 0, 0);
        try {
            this.m = obtainStyledAttributes.getInteger(R$styleable.ShimmerLayout_shimmer_angle, 20);
            this.k = obtainStyledAttributes.getInteger(R$styleable.ShimmerLayout_shimmer_animation_duration, 1500);
            this.l = obtainStyledAttributes.getColor(R$styleable.ShimmerLayout_shimmer_color, j(R$color.shimmer_color));
            this.j = obtainStyledAttributes.getBoolean(R$styleable.ShimmerLayout_shimmer_auto_start, false);
            this.n = obtainStyledAttributes.getFloat(R$styleable.ShimmerLayout_shimmer_mask_width, 0.5f);
            this.f123o = obtainStyledAttributes.getFloat(R$styleable.ShimmerLayout_shimmer_gradient_center_color_width, 0.1f);
            this.h = obtainStyledAttributes.getBoolean(R$styleable.ShimmerLayout_shimmer_reverse_animation, false);
            obtainStyledAttributes.recycle();
            setMaskWidth(this.n);
            setGradientCenterColorWidth(this.f123o);
            setShimmerAngle(this.m);
            i();
            if (this.j && getVisibility() == 0) {
                o();
            }
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
