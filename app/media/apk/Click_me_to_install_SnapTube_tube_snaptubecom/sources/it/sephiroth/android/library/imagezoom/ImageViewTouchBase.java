package it.sephiroth.android.library.imagezoom;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import o.pd2;
/* loaded from: classes5.dex */
public abstract class ImageViewTouchBase extends ImageView {
    public static boolean z = false;
    public Matrix a;
    public Matrix b;
    public Matrix c;
    public Runnable d;
    public boolean e;
    public float f;
    public float g;
    public boolean h;
    public boolean i;
    public final Matrix j;
    public final float[] k;
    public DisplayType l;
    public boolean m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public int f516o;
    public int p;
    public int q;
    public PointF r;
    public RectF s;
    public RectF t;
    public RectF u;
    public PointF v;
    public RectF w;
    public RectF x;
    public Animator y;

    /* loaded from: classes5.dex */
    public enum DisplayType {
        NONE,
        FIT_TO_SCREEN,
        FIT_IF_BIGGER,
        FIT_HEIGHT,
        FIT_WIDTH
    }

    /* loaded from: classes5.dex */
    public class a implements Runnable {
        public final /* synthetic */ Drawable a;
        public final /* synthetic */ Matrix b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;

        public a(Drawable drawable, Matrix matrix, float f, float f2) {
            this.a = drawable;
            this.b = matrix;
            this.c = f;
            this.d = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageViewTouchBase.this.setImageDrawable(this.a, this.b, this.c, this.d);
        }
    }

    /* loaded from: classes5.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public float a = 0.0f;
        public float b = 0.0f;
        public final /* synthetic */ ValueAnimator c;
        public final /* synthetic */ ValueAnimator d;

        public b(ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
            this.c = valueAnimator;
            this.d = valueAnimator2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) this.c.getAnimatedValue()).floatValue();
            float floatValue2 = ((Float) this.d.getAnimatedValue()).floatValue();
            ImageViewTouchBase.this.u(floatValue - this.a, floatValue2 - this.b);
            this.a = floatValue;
            this.b = floatValue2;
            ImageViewTouchBase.this.postInvalidateOnAnimation();
        }
    }

    /* loaded from: classes5.dex */
    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
            RectF g = imageViewTouchBase.g(imageViewTouchBase.b, true, true);
            float f = g.left;
            if (f != 0.0f || g.top != 0.0f) {
                ImageViewTouchBase.this.z(f, g.top);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* loaded from: classes5.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        public d(float f, float f2) {
            this.a = f;
            this.b = f2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ImageViewTouchBase.this.G(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.a, this.b);
            ImageViewTouchBase.this.postInvalidateOnAnimation();
        }
    }

    /* loaded from: classes5.dex */
    public interface e {
    }

    /* loaded from: classes5.dex */
    public interface f {
    }

    public ImageViewTouchBase(Context context) {
        this(context, null);
    }

    public void A(float f2, float f3, long j) {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, f2).setDuration(j);
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, f3).setDuration(j);
        C();
        AnimatorSet animatorSet = new AnimatorSet();
        this.y = animatorSet;
        animatorSet.playTogether(duration, duration2);
        this.y.setDuration(j);
        this.y.setInterpolator(new DecelerateInterpolator());
        this.y.start();
        duration2.addUpdateListener(new b(duration, duration2));
        this.y.addListener(new c());
    }

    public void B(Drawable drawable, Matrix matrix, float f2, float f3) {
        this.a.reset();
        super.setImageDrawable(drawable);
        if (f2 != -1.0f && f3 != -1.0f) {
            float min = Math.min(f2, f3);
            float max = Math.max(min, f3);
            this.g = min;
            this.f = max;
            this.i = true;
            this.h = true;
            if (getDisplayType() == DisplayType.FIT_TO_SCREEN || getDisplayType() == DisplayType.FIT_IF_BIGGER) {
                if (this.g >= 1.0f) {
                    this.i = false;
                    this.g = -1.0f;
                }
                if (this.f <= 1.0f) {
                    this.h = true;
                    this.f = -1.0f;
                }
            }
        } else {
            this.g = -1.0f;
            this.f = -1.0f;
            this.i = false;
            this.h = false;
        }
        if (matrix != null) {
            this.c = new Matrix(matrix);
        }
        if (z) {
            Log.v("ImageViewTouchBase", "mMinZoom: " + this.g + ", mMaxZoom: " + this.f);
        }
        this.n = true;
        D(drawable);
        requestLayout();
    }

    public void C() {
        Animator animator = this.y;
        if (animator != null) {
            animator.cancel();
            this.y = null;
        }
    }

    public void D(Drawable drawable) {
        if (drawable != null) {
            this.s.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        } else {
            this.s.setEmpty();
        }
    }

    public void E(RectF rectF, PointF pointF) {
    }

    public void F(float f2) {
        if (z) {
            Log.i("ImageViewTouchBase", "zoomTo: " + f2);
        }
        if (f2 > getMaxScale()) {
            f2 = getMaxScale();
        }
        if (f2 < getMinScale()) {
            f2 = getMinScale();
        }
        if (z) {
            Log.d("ImageViewTouchBase", "sanitized scale: " + f2);
        }
        PointF center = getCenter();
        G(f2, center.x, center.y);
    }

    public void G(float f2, float f3, float f4) {
        if (f2 > getMaxScale()) {
            f2 = getMaxScale();
        }
        v(f2 / getScale(), f3, f4);
        t(getScale());
        a(true, true);
    }

    public void H(float f2, float f3, float f4, long j) {
        if (f2 > getMaxScale()) {
            f2 = getMaxScale();
        }
        float scale = getScale();
        Matrix matrix = new Matrix(this.b);
        matrix.postScale(f2, f2, f3, f4);
        RectF g = g(matrix, true, true);
        float f5 = f4 + (g.top * f2);
        C();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(scale, f2);
        ofFloat.setDuration(j);
        ofFloat.setInterpolator(new DecelerateInterpolator(1.0f));
        ofFloat.addUpdateListener(new d(f3 + (g.left * f2), f5));
        ofFloat.start();
    }

    public void I(float f2, long j) {
        PointF center = getCenter();
        H(f2, center.x, center.y, j);
    }

    public void a(boolean z2, boolean z3) {
        if (getDrawable() == null) {
            return;
        }
        RectF g = g(this.b, z2, z3);
        float f2 = g.left;
        if (f2 != 0.0f || g.top != 0.0f) {
            w(f2, g.top);
        }
    }

    public float b() {
        if (getDrawable() == null) {
            return 1.0f;
        }
        float max = Math.max(this.s.width() / this.w.width(), this.s.height() / this.w.height()) * 4.0f;
        if (z) {
            Log.i("ImageViewTouchBase", "computeMaxZoom: " + max);
        }
        return max;
    }

    public float c() {
        if (z) {
            Log.i("ImageViewTouchBase", "computeMinZoom");
        }
        if (getDrawable() == null) {
            return 1.0f;
        }
        float min = Math.min(1.0f, 1.0f / k(this.a));
        if (z) {
            Log.i("ImageViewTouchBase", "computeMinZoom: " + min);
        }
        return min;
    }

    public void d(Drawable drawable) {
    }

    public void e(int i, int i2, int i3, int i4) {
    }

    public RectF f(Matrix matrix) {
        i(matrix).mapRect(this.t, this.s);
        return this.t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
        if (r7 < r8) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.RectF g(android.graphics.Matrix r7, boolean r8, boolean r9) {
        /*
            r6 = this;
            android.graphics.drawable.Drawable r0 = r6.getDrawable()
            r1 = 0
            if (r0 != 0) goto Ld
            android.graphics.RectF r7 = new android.graphics.RectF
            r7.<init>(r1, r1, r1, r1)
            return r7
        Ld:
            android.graphics.RectF r0 = r6.u
            r0.set(r1, r1, r1, r1)
            android.graphics.RectF r7 = r6.f(r7)
            float r0 = r7.height()
            float r2 = r7.width()
            r3 = 1073741824(0x40000000, float:2.0)
            if (r9 == 0) goto L55
            android.graphics.RectF r9 = r6.w
            float r9 = r9.height()
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r9 >= 0) goto L3d
            android.graphics.RectF r9 = r6.w
            float r9 = r9.height()
            float r9 = r9 - r0
            float r9 = r9 / r3
            float r0 = r7.top
            android.graphics.RectF r4 = r6.w
            float r4 = r4.top
            float r0 = r0 - r4
            float r9 = r9 - r0
            goto L56
        L3d:
            float r9 = r7.top
            android.graphics.RectF r0 = r6.w
            float r4 = r0.top
            int r5 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r5 <= 0) goto L4a
            float r9 = r9 - r4
            float r9 = -r9
            goto L56
        L4a:
            float r9 = r7.bottom
            float r0 = r0.bottom
            int r4 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r4 >= 0) goto L55
            float r9 = r0 - r9
            goto L56
        L55:
            r9 = 0
        L56:
            if (r8 == 0) goto L89
            android.graphics.RectF r8 = r6.w
            float r8 = r8.width()
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 >= 0) goto L73
            android.graphics.RectF r8 = r6.w
            float r8 = r8.width()
            float r8 = r8 - r2
            float r8 = r8 / r3
            float r7 = r7.left
            android.graphics.RectF r0 = r6.w
            float r0 = r0.left
            float r7 = r7 - r0
        L71:
            float r8 = r8 - r7
            goto L8a
        L73:
            float r8 = r7.left
            android.graphics.RectF r0 = r6.w
            float r2 = r0.left
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L80
            float r8 = r8 - r2
            float r8 = -r8
            goto L8a
        L80:
            float r7 = r7.right
            float r8 = r0.right
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 >= 0) goto L89
            goto L71
        L89:
            r8 = 0
        L8a:
            android.graphics.RectF r7 = r6.u
            r7.set(r8, r9, r1, r1)
            android.graphics.RectF r7 = r6.u
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: it.sephiroth.android.library.imagezoom.ImageViewTouchBase.g(android.graphics.Matrix, boolean, boolean):android.graphics.RectF");
    }

    public float getBaseScale() {
        return k(this.a);
    }

    public boolean getBitmapChanged() {
        return this.n;
    }

    public RectF getBitmapRect() {
        return f(this.b);
    }

    public PointF getCenter() {
        return this.r;
    }

    public Matrix getDisplayMatrix() {
        return new Matrix(this.b);
    }

    public DisplayType getDisplayType() {
        return this.l;
    }

    public Matrix getImageViewMatrix() {
        return i(this.b);
    }

    public float getMaxScale() {
        if (this.f == -1.0f) {
            this.f = b();
        }
        return this.f;
    }

    public float getMinScale() {
        if (z) {
            Log.i("ImageViewTouchBase", "getMinScale, mMinZoom: " + this.g);
        }
        if (this.g == -1.0f) {
            this.g = c();
        }
        if (z) {
            Log.v("ImageViewTouchBase", "mMinZoom: " + this.g);
        }
        return this.g;
    }

    @Override // android.view.View
    @SuppressLint({"Override"})
    public float getRotation() {
        return 0.0f;
    }

    public float getScale() {
        return k(this.b);
    }

    public float h(DisplayType displayType) {
        if (displayType == DisplayType.FIT_TO_SCREEN) {
            return 1.0f;
        }
        if (displayType == DisplayType.FIT_IF_BIGGER) {
            return Math.min(1.0f, 1.0f / k(this.a));
        }
        if (displayType == DisplayType.FIT_HEIGHT) {
            return getHeight() / (n(this.a) * this.s.height());
        }
        if (displayType == DisplayType.FIT_WIDTH) {
            return getWidth() / (m(this.a) * this.s.width());
        }
        return 1.0f / k(this.a);
    }

    public Matrix i(Matrix matrix) {
        this.j.set(this.a);
        this.j.postConcat(matrix);
        return this.j;
    }

    public void j(Drawable drawable, Matrix matrix, RectF rectF) {
        float width = this.s.width();
        float height = this.s.height();
        matrix.reset();
        float min = Math.min(rectF.width() / width, rectF.height() / height);
        matrix.postScale(min, min);
        matrix.postTranslate(rectF.left, rectF.top);
        matrix.postTranslate((rectF.width() - (width * min)) / 2.0f, (rectF.height() - (height * min)) / 2.0f);
        x(matrix);
    }

    public float k(Matrix matrix) {
        return l(matrix, 0);
    }

    public float l(Matrix matrix, int i) {
        matrix.getValues(this.k);
        return this.k[i];
    }

    public float m(Matrix matrix) {
        return l(matrix, 0);
    }

    public float n(Matrix matrix) {
        return l(matrix, 4);
    }

    public void o(Context context, AttributeSet attributeSet, int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.p = viewConfiguration.getScaledMinimumFlingVelocity();
        this.q = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f516o = getResources().getInteger(17694720);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        boolean z2;
        super.onConfigurationChanged(configuration);
        if (z) {
            Log.i("ImageViewTouchBase", "onConfigurationChanged. scale: " + getScale() + ", minScale: " + getMinScale() + ", mUserScaled: " + this.e);
        }
        if (this.e) {
            if (Math.abs(getScale() - getMinScale()) > 0.1f) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.e = z2;
        }
        if (z) {
            Log.v("ImageViewTouchBase", "mUserScaled: " + this.e);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (getScaleType() == ImageView.ScaleType.FIT_XY) {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        float f2;
        float f3;
        boolean z3;
        float h;
        float f4;
        boolean z4;
        float f5;
        if (z) {
            Log.e("ImageViewTouchBase", "onLayout: " + z2 + ", bitmapChanged: " + this.n + ", scaleChanged: " + this.m);
        }
        if (z2) {
            this.x.set(this.w);
            s(i, i2, i3, i4);
            f2 = this.w.width() - this.x.width();
            f3 = this.w.height() - this.x.height();
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        super.onLayout(z2, i, i2, i3, i4);
        Runnable runnable = this.d;
        if (runnable != null) {
            this.d = null;
            runnable.run();
        }
        Drawable drawable = getDrawable();
        if (drawable != null) {
            if (z2 || this.m || this.n) {
                if (this.n) {
                    this.e = false;
                    this.a.reset();
                    if (!this.i) {
                        this.g = -1.0f;
                    }
                    if (!this.h) {
                        this.f = -1.0f;
                    }
                }
                float h2 = h(getDisplayType());
                float k = k(this.a);
                float scale = getScale();
                float min = Math.min(1.0f, 1.0f / k);
                j(drawable, this.a, this.w);
                float k2 = k(this.a);
                if (z) {
                    Log.d("ImageViewTouchBase", "old matrix scale: " + k);
                    Log.d("ImageViewTouchBase", "new matrix scale: " + k2);
                    Log.d("ImageViewTouchBase", "old min scale: " + min);
                    Log.d("ImageViewTouchBase", "old scale: " + scale);
                }
                if (this.n || this.m) {
                    if (z) {
                        Log.d("ImageViewTouchBase", "display type: " + getDisplayType());
                        Log.d("ImageViewTouchBase", "newMatrix: " + this.c);
                    }
                    Matrix matrix = this.c;
                    if (matrix != null) {
                        this.b.set(matrix);
                        this.c = null;
                        h = getScale();
                    } else {
                        this.b.reset();
                        h = h(getDisplayType());
                    }
                    f4 = h;
                    setImageMatrix(getImageViewMatrix());
                    if (f4 != getScale()) {
                        if (z) {
                            Log.v("ImageViewTouchBase", "scale != getScale: " + f4 + " != " + getScale());
                        }
                        F(f4);
                    }
                } else if (z2) {
                    if (this.i) {
                        f5 = -1.0f;
                    } else {
                        f5 = -1.0f;
                        this.g = -1.0f;
                    }
                    if (!this.h) {
                        this.f = f5;
                    }
                    setImageMatrix(getImageViewMatrix());
                    w(-f2, -f3);
                    if (!this.e) {
                        float h3 = h(getDisplayType());
                        if (z) {
                            Log.v("ImageViewTouchBase", "!userScaled. scale=" + h3);
                        }
                        F(h3);
                        f4 = h3;
                    } else {
                        f4 = Math.abs(scale - min) > 0.1f ? (k / k2) * scale : 1.0f;
                        if (z) {
                            Log.v("ImageViewTouchBase", "userScaled. scale=" + f4);
                        }
                        F(f4);
                    }
                    if (z) {
                        Log.d("ImageViewTouchBase", "old min scale: " + h2);
                        Log.d("ImageViewTouchBase", "old scale: " + scale);
                        Log.d("ImageViewTouchBase", "new scale: " + f4);
                    }
                } else {
                    f4 = 1.0f;
                }
                if (f4 > getMaxScale() || f4 < getMinScale()) {
                    F(f4);
                }
                a(true, true);
                if (this.n) {
                    p(drawable);
                }
                if (z2 || this.n || this.m) {
                    r(i, i2, i3, i4);
                }
                if (this.m) {
                    z4 = false;
                    this.m = false;
                } else {
                    z4 = false;
                }
                if (this.n) {
                    this.n = z4;
                }
                if (z) {
                    Log.d("ImageViewTouchBase", "scale: " + getScale() + ", minScale: " + getMinScale() + ", maxScale: " + getMaxScale());
                    return;
                }
                return;
            }
            return;
        }
        if (this.n) {
            p(drawable);
        }
        if (z2 || this.n || this.m) {
            r(i, i2, i3, i4);
        }
        if (this.n) {
            z3 = false;
            this.n = false;
        } else {
            z3 = false;
        }
        if (this.m) {
            this.m = z3;
        }
    }

    public void p(Drawable drawable) {
        if (z) {
            Log.i("ImageViewTouchBase", "onDrawableChanged");
            Log.v("ImageViewTouchBase", "scale: " + getScale() + ", minScale: " + getMinScale());
        }
        d(drawable);
    }

    public void q() {
    }

    public void r(int i, int i2, int i3, int i4) {
        if (z) {
            Log.i("ImageViewTouchBase", "onLayoutChanged");
        }
        e(i, i2, i3, i4);
    }

    public void s(float f2, float f3, float f4, float f5) {
        this.w.set(f2, f3, f4, f5);
        this.r.x = this.w.centerX();
        this.r.y = this.w.centerY();
    }

    public void setDisplayType(DisplayType displayType) {
        if (displayType != this.l) {
            if (z) {
                Log.i("ImageViewTouchBase", "setDisplayType: " + displayType);
            }
            this.e = false;
            this.l = displayType;
            this.m = true;
            requestLayout();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageBitmap(bitmap, null, -1.0f, -1.0f);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        setImageDrawable(drawable, null, -1.0f, -1.0f);
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        boolean z2;
        Matrix imageMatrix = getImageMatrix();
        if ((matrix == null && !imageMatrix.isIdentity()) || (matrix != null && !imageMatrix.equals(matrix))) {
            z2 = true;
        } else {
            z2 = false;
        }
        super.setImageMatrix(matrix);
        if (z2) {
            q();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        setImageDrawable(getContext().getResources().getDrawable(i));
    }

    public void setMaxScale(float f2) {
        if (z) {
            Log.d("ImageViewTouchBase", "setMaxZoom: " + f2);
        }
        this.f = f2;
    }

    public void setMinScale(float f2) {
        if (z) {
            Log.d("ImageViewTouchBase", "setMinZoom: " + f2);
        }
        this.g = f2;
    }

    public void setOnDrawableChangedListener(e eVar) {
    }

    public void setOnLayoutChangeListener(f fVar) {
    }

    public void t(float f2) {
    }

    public void u(double d2, double d3) {
        RectF bitmapRect = getBitmapRect();
        this.v.set((float) d2, (float) d3);
        E(bitmapRect, this.v);
        PointF pointF = this.v;
        float f2 = pointF.x;
        if (f2 != 0.0f || pointF.y != 0.0f) {
            w(f2, pointF.y);
            a(true, true);
        }
    }

    public void v(float f2, float f3, float f4) {
        this.b.postScale(f2, f2, f3, f4);
        setImageMatrix(getImageViewMatrix());
    }

    public void w(float f2, float f3) {
        if (f2 != 0.0f || f3 != 0.0f) {
            this.b.postTranslate(f2, f3);
            setImageMatrix(getImageViewMatrix());
        }
    }

    public void x(Matrix matrix) {
        float l = l(matrix, 0);
        float l2 = l(matrix, 4);
        float l3 = l(matrix, 2);
        float l4 = l(matrix, 5);
        Log.d("ImageViewTouchBase", "matrix: { x: " + l3 + ", y: " + l4 + ", scalex: " + l + ", scaley: " + l2 + " }");
    }

    public void y() {
        if (z) {
            Log.i("ImageViewTouchBase", "resetMatrix");
        }
        this.b = new Matrix();
        float h = h(getDisplayType());
        setImageMatrix(getImageViewMatrix());
        if (z) {
            Log.d("ImageViewTouchBase", "default scale: " + h + ", scale: " + getScale());
        }
        if (h != getScale()) {
            F(h);
        }
        postInvalidate();
    }

    public void z(float f2, float f3) {
        u(f2, f3);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setImageBitmap(Bitmap bitmap, Matrix matrix, float f2, float f3) {
        if (bitmap != null) {
            setImageDrawable(new pd2(bitmap), matrix, f2, f3);
        } else {
            setImageDrawable(null, matrix, f2, f3);
        }
    }

    public void setImageDrawable(Drawable drawable, Matrix matrix, float f2, float f3) {
        if (getWidth() <= 0) {
            this.d = new a(drawable, matrix, f2, f3);
        } else {
            B(drawable, matrix, f2, f3);
        }
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Matrix();
        this.b = new Matrix();
        this.d = null;
        this.e = false;
        this.f = -1.0f;
        this.g = -1.0f;
        this.j = new Matrix();
        this.k = new float[9];
        this.l = DisplayType.FIT_IF_BIGGER;
        this.r = new PointF();
        this.s = new RectF();
        this.t = new RectF();
        this.u = new RectF();
        this.v = new PointF();
        this.w = new RectF();
        this.x = new RectF();
        o(context, attributeSet, i);
    }
}
