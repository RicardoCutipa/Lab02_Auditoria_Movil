package com.scwang.smartrefresh.layout.header;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;
import com.scwang.smartrefresh.layout.R$styleable;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import o.ff6;
import o.if6;
import o.me7;
import o.tj7;
/* loaded from: classes3.dex */
public class BezierRadarHeader extends InternalAbstract implements ff6 {
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Path j;
    public Paint k;
    public int l;
    public int m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f361o;
    public float p;
    public float q;
    public float r;
    public float s;
    public int t;
    public float u;
    public float v;
    public float w;
    public Animator x;
    public RectF y;

    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public byte a;

        public b(byte b) {
            this.a = b;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            byte b = this.a;
            if (b == 0) {
                BezierRadarHeader.this.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (1 == b) {
                BezierRadarHeader bezierRadarHeader = BezierRadarHeader.this;
                if (bezierRadarHeader.h) {
                    valueAnimator.cancel();
                    return;
                }
                bezierRadarHeader.m = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
            } else if (2 == b) {
                BezierRadarHeader.this.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (3 == b) {
                BezierRadarHeader.this.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (4 == b) {
                BezierRadarHeader.this.t = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            }
            BezierRadarHeader.this.invalidate();
        }
    }

    public BezierRadarHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public int b(if6 if6Var, boolean z) {
        Animator animator = this.x;
        if (animator != null) {
            animator.removeAllListeners();
            this.x.end();
            this.x = null;
        }
        int width = getWidth();
        int i = this.f361o;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u, (float) Math.sqrt((width * width) + (i * i)));
        ofFloat.setDuration(400L);
        ofFloat.addUpdateListener(new b((byte) 3));
        ofFloat.start();
        return 400;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public void c(if6 if6Var, int i, int i2) {
        this.l = i - 1;
        this.h = false;
        me7 me7Var = new me7(me7.c);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(me7Var);
        ofFloat.addUpdateListener(new b((byte) 2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(me7Var);
        ofFloat2.addUpdateListener(new b((byte) 0));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 360);
        ofInt.setDuration(720L);
        ofInt.setRepeatCount(-1);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addUpdateListener(new b((byte) 4));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat, ofFloat2, ofInt);
        animatorSet.start();
        int i3 = this.m;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(i3, 0, -((int) (i3 * 0.8f)), 0, -((int) (i3 * 0.4f)), 0);
        ofInt2.addUpdateListener(new b((byte) 1));
        ofInt2.setInterpolator(new me7(me7.c));
        ofInt2.setDuration(800L);
        ofInt2.start();
        this.x = animatorSet;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public void d(float f, int i, int i2) {
        this.n = i;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i;
        int width = getWidth();
        if (isInEditMode()) {
            i = getHeight();
        } else {
            i = this.f361o;
        }
        m(canvas, width);
        j(canvas, width, i);
        k(canvas, width, i);
        l(canvas, width, i);
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public boolean e() {
        return this.i;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.wf5
    public void g(if6 if6Var, RefreshState refreshState, RefreshState refreshState2) {
        int i = a.a[refreshState2.ordinal()];
        if (i == 1 || i == 2) {
            this.p = 1.0f;
            this.w = 0.0f;
            this.s = 0.0f;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    public void i(boolean z, float f, int i, int i2, int i3) {
        this.f361o = i;
        if (z || this.h) {
            this.h = true;
            this.l = Math.min(i2, i);
            this.m = (int) (Math.max(0, i - i2) * 1.9f);
            this.q = f;
            invalidate();
        }
    }

    public void j(Canvas canvas, int i, int i2) {
        float f;
        float f2;
        float f3 = 0.0f;
        if (this.p > 0.0f) {
            this.k.setColor(this.d);
            float j = me7.j(i2);
            float f4 = i;
            float f5 = 7.0f;
            float f6 = (f4 * 1.0f) / 7.0f;
            float f7 = this.q;
            float f8 = f6 * f7;
            if (f7 > 1.0f) {
                f = ((f7 - 1.0f) * f6) / f7;
            } else {
                f = 0.0f;
            }
            float f9 = f8 - f;
            float f10 = i2;
            if (f7 > 1.0f) {
                f3 = (((f7 - 1.0f) * f10) / 2.0f) / f7;
            }
            float f11 = f10 - f3;
            int i3 = 0;
            while (i3 < 7) {
                this.k.setAlpha((int) (this.p * (1.0f - ((Math.abs(f2) / f5) * 2.0f)) * 255.0f * (1.0d - (1.0d / Math.pow((j / 800.0d) + 1.0d, 15.0d)))));
                float f12 = this.r * (1.0f - (1.0f / ((j / 10.0f) + 1.0f)));
                canvas.drawCircle(((f4 / 2.0f) - (f12 / 2.0f)) + (f9 * ((i3 + 1.0f) - 4.0f)), f11 / 2.0f, f12, this.k);
                i3++;
                f5 = 7.0f;
            }
            this.k.setAlpha(255);
        }
    }

    public void k(Canvas canvas, int i, int i2) {
        if (this.x != null || isInEditMode()) {
            float f = this.u;
            float f2 = this.w;
            float f3 = f * f2;
            float f4 = this.v * f2;
            this.k.setColor(this.d);
            Paint paint = this.k;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            float f5 = i / 2.0f;
            float f6 = i2 / 2.0f;
            canvas.drawCircle(f5, f6, f3, this.k);
            Paint paint2 = this.k;
            Paint.Style style2 = Paint.Style.STROKE;
            paint2.setStyle(style2);
            float f7 = f3 + f4;
            canvas.drawCircle(f5, f6, f7, this.k);
            this.k.setColor((this.e & ViewCompat.MEASURED_SIZE_MASK) | 1426063360);
            this.k.setStyle(style);
            this.y.set(f5 - f3, f6 - f3, f5 + f3, f3 + f6);
            canvas.drawArc(this.y, 270.0f, this.t, true, this.k);
            this.k.setStyle(style2);
            this.y.set(f5 - f7, f6 - f7, f5 + f7, f6 + f7);
            canvas.drawArc(this.y, 270.0f, this.t, false, this.k);
            this.k.setStyle(style);
        }
    }

    public void l(Canvas canvas, int i, int i2) {
        if (this.s > 0.0f) {
            this.k.setColor(this.d);
            canvas.drawCircle(i / 2.0f, i2 / 2.0f, this.s, this.k);
        }
    }

    public void m(Canvas canvas, int i) {
        float f;
        int i2;
        this.j.reset();
        this.j.lineTo(0.0f, this.l);
        Path path = this.j;
        int i3 = this.n;
        if (i3 >= 0) {
            f = i3;
        } else {
            f = i / 2.0f;
        }
        float f2 = i;
        path.quadTo(f, this.m + i2, f2, this.l);
        this.j.lineTo(f2, 0.0f);
        this.k.setColor(this.e);
        canvas.drawPath(this.j, this.k);
    }

    public BezierRadarHeader n(int i) {
        this.d = i;
        this.g = true;
        return this;
    }

    public BezierRadarHeader o(int i) {
        this.e = i;
        this.f = true;
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.x;
        if (animator != null) {
            animator.removeAllListeners();
            this.x.end();
            this.x = null;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, o.gf6
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0 && !this.f) {
            o(iArr[0]);
            this.f = false;
        }
        if (iArr.length > 1 && !this.g) {
            n(iArr[1]);
            this.g = false;
        }
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.i = false;
        this.n = -1;
        this.f361o = 0;
        this.t = 0;
        this.u = 0.0f;
        this.v = 0.0f;
        this.w = 0.0f;
        this.y = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.b = tj7.f;
        this.j = new Path();
        Paint paint = new Paint();
        this.k = paint;
        paint.setAntiAlias(true);
        this.r = me7.d(7.0f);
        this.u = me7.d(20.0f);
        this.v = me7.d(7.0f);
        this.k.setStrokeWidth(me7.d(3.0f));
        setMinimumHeight(me7.d(100.0f));
        if (isInEditMode()) {
            this.l = 1000;
            this.w = 1.0f;
            this.t = 270;
        } else {
            this.w = 0.0f;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BezierRadarHeader);
        this.i = obtainStyledAttributes.getBoolean(R$styleable.BezierRadarHeader_srlEnableHorizontalDrag, this.i);
        int i = R$styleable.BezierRadarHeader_srlAccentColor;
        n(obtainStyledAttributes.getColor(i, -1));
        int i2 = R$styleable.BezierRadarHeader_srlPrimaryColor;
        o(obtainStyledAttributes.getColor(i2, -14540254));
        this.g = obtainStyledAttributes.hasValue(i);
        this.f = obtainStyledAttributes.hasValue(i2);
        obtainStyledAttributes.recycle();
    }
}
