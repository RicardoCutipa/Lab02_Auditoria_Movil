package com.google.android.exoplayer2.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.google.android.exoplayer2.ui.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import o.ju;
import o.ni8;
/* loaded from: classes2.dex */
public class DefaultTimeBar extends View implements a {
    public long A;
    public int B;
    public Rect C;
    public ValueAnimator D;
    public float E;
    public boolean F;
    public long G;
    public long H;
    public long I;
    public long J;
    public int K;
    public long[] L;
    public boolean[] M;
    public final Rect a;
    public final Rect b;
    public final Rect c;
    public final Rect d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Drawable k;
    public final int l;
    public final int m;
    public final int n;

    /* renamed from: o  reason: collision with root package name */
    public final int f225o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final StringBuilder t;
    public final Formatter u;
    public final Runnable v;
    public final CopyOnWriteArraySet w;
    public final Point x;
    public final float y;
    public int z;

    public DefaultTimeBar(Context context) {
        this(context, null);
    }

    public static int d(float f, int i) {
        return (int) ((i * f) + 0.5f);
    }

    private long getPositionIncrement() {
        long j = this.A;
        if (j == C.TIME_UNSET) {
            long j2 = this.H;
            if (j2 == C.TIME_UNSET) {
                return 0L;
            }
            return j2 / this.z;
        }
        return j;
    }

    private String getProgressText() {
        return ni8.Y(this.t, this.u, this.I);
    }

    private long getScrubberPosition() {
        if (this.b.width() > 0 && this.H != C.TIME_UNSET) {
            return (this.d.width() * this.H) / this.b.width();
        }
        return 0L;
    }

    public static int k(float f, int i) {
        return (int) (i / f);
    }

    public static boolean o(Drawable drawable, int i) {
        boolean layoutDirection;
        if (ni8.a >= 23) {
            layoutDirection = drawable.setLayoutDirection(i);
            if (layoutDirection) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.ui.a
    public void a(a.InterfaceC0225a interfaceC0225a) {
        this.w.add(interfaceC0225a);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        t();
    }

    public final void e(Canvas canvas) {
        int i;
        if (this.H <= 0) {
            return;
        }
        Rect rect = this.d;
        int r = ni8.r(rect.right, rect.left, this.b.right);
        int centerY = this.d.centerY();
        Drawable drawable = this.k;
        if (drawable == null) {
            if (!this.F && !isFocused()) {
                if (isEnabled()) {
                    i = this.f225o;
                } else {
                    i = this.p;
                }
            } else {
                i = this.q;
            }
            canvas.drawCircle(r, centerY, (int) ((i * this.E) / 2.0f), this.j);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.E)) / 2;
        int intrinsicHeight = ((int) (this.k.getIntrinsicHeight() * this.E)) / 2;
        this.k.setBounds(r - intrinsicWidth, centerY - intrinsicHeight, r + intrinsicWidth, centerY + intrinsicHeight);
        this.k.draw(canvas);
    }

    public final void f(Canvas canvas) {
        Paint paint;
        int height = this.b.height();
        int centerY = this.b.centerY() - (height / 2);
        int i = height + centerY;
        if (this.H <= 0) {
            Rect rect = this.b;
            canvas.drawRect(rect.left, centerY, rect.right, i, this.g);
            return;
        }
        Rect rect2 = this.c;
        int i2 = rect2.left;
        int i3 = rect2.right;
        int max = Math.max(Math.max(this.b.left, i3), this.d.right);
        int i4 = this.b.right;
        if (max < i4) {
            canvas.drawRect(max, centerY, i4, i, this.g);
        }
        int max2 = Math.max(i2, this.d.right);
        if (i3 > max2) {
            canvas.drawRect(max2, centerY, i3, i, this.f);
        }
        if (this.d.width() > 0) {
            Rect rect3 = this.d;
            canvas.drawRect(rect3.left, centerY, rect3.right, i, this.e);
        }
        if (this.K == 0) {
            return;
        }
        long[] jArr = (long[]) ju.e(this.L);
        boolean[] zArr = (boolean[]) ju.e(this.M);
        int i5 = this.n / 2;
        for (int i6 = 0; i6 < this.K; i6++) {
            long s = ni8.s(jArr[i6], 0L, this.H);
            Rect rect4 = this.b;
            int min = rect4.left + Math.min(rect4.width() - this.n, Math.max(0, ((int) ((this.b.width() * s) / this.H)) - i5));
            if (zArr[i6]) {
                paint = this.i;
            } else {
                paint = this.h;
            }
            canvas.drawRect(min, centerY, min + this.n, i, paint);
        }
    }

    public final boolean g(float f, float f2) {
        return this.a.contains((int) f, (int) f2);
    }

    @Override // com.google.android.exoplayer2.ui.a
    public long getPreferredUpdateDelay() {
        int k = k(this.y, this.b.width());
        if (k != 0) {
            long j = this.H;
            if (j != 0 && j != C.TIME_UNSET) {
                return j / k;
            }
        }
        return Long.MAX_VALUE;
    }

    public final /* synthetic */ void h() {
        r(false);
    }

    public final /* synthetic */ void i(ValueAnimator valueAnimator) {
        this.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate(this.a);
    }

    public final void j(float f) {
        Rect rect = this.d;
        Rect rect2 = this.b;
        rect.right = ni8.r((int) f, rect2.left, rect2.right);
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public final Point l(MotionEvent motionEvent) {
        this.x.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.x;
    }

    public final boolean m(long j) {
        long j2;
        long j3 = this.H;
        if (j3 <= 0) {
            return false;
        }
        if (this.F) {
            j2 = this.G;
        } else {
            j2 = this.I;
        }
        long j4 = j2;
        long s = ni8.s(j4 + j, 0L, j3);
        if (s == j4) {
            return false;
        }
        if (!this.F) {
            q(s);
        } else {
            u(s);
        }
        s();
        return true;
    }

    public final boolean n(Drawable drawable) {
        if (ni8.a >= 23 && o(drawable, getLayoutDirection())) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        f(canvas);
        e(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.F && !z) {
            r(false);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.H <= 0) {
            return;
        }
        if (ni8.a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            return;
        }
        accessibilityNodeInfo.addAction(4096);
        accessibilityNodeInfo.addAction(FragmentTransaction.TRANSIT_EXIT_MASK);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onKeyDown(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            boolean r0 = r4.isEnabled()
            if (r0 == 0) goto L30
            long r0 = r4.getPositionIncrement()
            r2 = 66
            r3 = 1
            if (r5 == r2) goto L27
            switch(r5) {
                case 21: goto L13;
                case 22: goto L14;
                case 23: goto L27;
                default: goto L12;
            }
        L12:
            goto L30
        L13:
            long r0 = -r0
        L14:
            boolean r0 = r4.m(r0)
            if (r0 == 0) goto L30
            java.lang.Runnable r5 = r4.v
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.v
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L27:
            boolean r0 = r4.F
            if (r0 == 0) goto L30
            r5 = 0
            r4.r(r5)
            return r3
        L30:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.DefaultTimeBar.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = (i6 - this.m) / 2;
        int i8 = this.m;
        int i9 = ((i8 - this.l) / 2) + i7;
        this.a.set(getPaddingLeft(), i7, i5 - getPaddingRight(), i8 + i7);
        Rect rect = this.b;
        Rect rect2 = this.a;
        int i10 = rect2.left;
        int i11 = this.r;
        rect.set(i10 + i11, i9, rect2.right - i11, this.l + i9);
        if (ni8.a >= 29) {
            p(i5, i6);
        }
        s();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.m;
        } else if (mode != 1073741824) {
            size = Math.min(this.m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        t();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.k;
        if (drawable != null && o(drawable, i)) {
            invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
        if (r3 != 3) goto L32;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.isEnabled()
            r1 = 0
            if (r0 == 0) goto L76
            long r2 = r7.H
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L10
            goto L76
        L10:
            android.graphics.Point r0 = r7.l(r8)
            int r2 = r0.x
            int r0 = r0.y
            int r3 = r8.getAction()
            r4 = 1
            if (r3 == 0) goto L5d
            r5 = 3
            if (r3 == r4) goto L4e
            r6 = 2
            if (r3 == r6) goto L28
            if (r3 == r5) goto L4e
            goto L76
        L28:
            boolean r8 = r7.F
            if (r8 == 0) goto L76
            int r8 = r7.s
            if (r0 >= r8) goto L3a
            int r8 = r7.B
            int r2 = r2 - r8
            int r2 = r2 / r5
            int r8 = r8 + r2
            float r8 = (float) r8
            r7.j(r8)
            goto L40
        L3a:
            r7.B = r2
            float r8 = (float) r2
            r7.j(r8)
        L40:
            long r0 = r7.getScrubberPosition()
            r7.u(r0)
            r7.s()
            r7.invalidate()
            return r4
        L4e:
            boolean r0 = r7.F
            if (r0 == 0) goto L76
            int r8 = r8.getAction()
            if (r8 != r5) goto L59
            r1 = 1
        L59:
            r7.r(r1)
            return r4
        L5d:
            float r8 = (float) r2
            float r0 = (float) r0
            boolean r0 = r7.g(r8, r0)
            if (r0 == 0) goto L76
            r7.j(r8)
            long r0 = r7.getScrubberPosition()
            r7.q(r0)
            r7.s()
            r7.invalidate()
            return r4
        L76:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.DefaultTimeBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(int i, int i2) {
        Rect rect = this.C;
        if (rect != null && rect.width() == i && this.C.height() == i2) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i, i2);
        this.C = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.H <= 0) {
            return false;
        }
        if (i == 8192) {
            if (m(-getPositionIncrement())) {
                r(false);
            }
        } else if (i != 4096) {
            return false;
        } else {
            if (m(getPositionIncrement())) {
                r(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public final void q(long j) {
        this.G = j;
        this.F = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it2 = this.w.iterator();
        while (it2.hasNext()) {
            ((a.InterfaceC0225a) it2.next()).d(this, j);
        }
    }

    public final void r(boolean z) {
        removeCallbacks(this.v);
        this.F = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it2 = this.w.iterator();
        while (it2.hasNext()) {
            ((a.InterfaceC0225a) it2.next()).c(this, this.G, z);
        }
    }

    public final void s() {
        long j;
        this.c.set(this.b);
        this.d.set(this.b);
        if (this.F) {
            j = this.G;
        } else {
            j = this.I;
        }
        if (this.H > 0) {
            int width = (int) ((this.b.width() * this.J) / this.H);
            Rect rect = this.c;
            Rect rect2 = this.b;
            rect.right = Math.min(rect2.left + width, rect2.right);
            int width2 = (int) ((this.b.width() * j) / this.H);
            Rect rect3 = this.d;
            Rect rect4 = this.b;
            rect3.right = Math.min(rect4.left + width2, rect4.right);
        } else {
            Rect rect5 = this.c;
            int i = this.b.left;
            rect5.right = i;
            this.d.right = i;
        }
        invalidate(this.a);
    }

    @Override // com.google.android.exoplayer2.ui.a
    public void setAdGroupTimesMs(@Nullable long[] jArr, @Nullable boolean[] zArr, int i) {
        boolean z;
        if (i != 0 && (jArr == null || zArr == null)) {
            z = false;
        } else {
            z = true;
        }
        ju.a(z);
        this.K = i;
        this.L = jArr;
        this.M = zArr;
        s();
    }

    public void setAdMarkerColor(@ColorInt int i) {
        this.h.setColor(i);
        invalidate(this.a);
    }

    public void setBufferedColor(@ColorInt int i) {
        this.f.setColor(i);
        invalidate(this.a);
    }

    @Override // com.google.android.exoplayer2.ui.a
    public void setBufferedPosition(long j) {
        this.J = j;
        s();
    }

    @Override // com.google.android.exoplayer2.ui.a
    public void setDuration(long j) {
        this.H = j;
        if (this.F && j == C.TIME_UNSET) {
            r(true);
        }
        s();
    }

    @Override // android.view.View, com.google.android.exoplayer2.ui.a
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.F && !z) {
            r(true);
        }
    }

    public void setKeyCountIncrement(int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        this.z = i;
        this.A = C.TIME_UNSET;
    }

    public void setKeyTimeIncrement(long j) {
        boolean z;
        if (j > 0) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        this.z = -1;
        this.A = j;
    }

    public void setPlayedAdMarkerColor(@ColorInt int i) {
        this.i.setColor(i);
        invalidate(this.a);
    }

    public void setPlayedColor(@ColorInt int i) {
        this.e.setColor(i);
        invalidate(this.a);
    }

    @Override // com.google.android.exoplayer2.ui.a
    public void setPosition(long j) {
        this.I = j;
        setContentDescription(getProgressText());
        s();
    }

    public void setScrubberColor(@ColorInt int i) {
        this.j.setColor(i);
        invalidate(this.a);
    }

    public void setUnplayedColor(@ColorInt int i) {
        this.g.setColor(i);
        invalidate(this.a);
    }

    public final void t() {
        Drawable drawable = this.k;
        if (drawable != null && drawable.isStateful() && this.k.setState(getDrawableState())) {
            invalidate();
        }
    }

    public final void u(long j) {
        if (this.G == j) {
            return;
        }
        this.G = j;
        Iterator it2 = this.w.iterator();
        while (it2.hasNext()) {
            ((a.InterfaceC0225a) it2.next()).b(this, j);
        }
    }

    public DefaultTimeBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DefaultTimeBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new Rect();
        this.d = new Rect();
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint();
        this.f = paint2;
        Paint paint3 = new Paint();
        this.g = paint3;
        Paint paint4 = new Paint();
        this.h = paint4;
        Paint paint5 = new Paint();
        this.i = paint5;
        Paint paint6 = new Paint();
        this.j = paint6;
        paint6.setAntiAlias(true);
        this.w = new CopyOnWriteArraySet();
        this.x = new Point();
        float f = context.getResources().getDisplayMetrics().density;
        this.y = f;
        this.s = d(f, -50);
        int d = d(f, 4);
        int d2 = d(f, 26);
        int d3 = d(f, 4);
        int d4 = d(f, 12);
        int d5 = d(f, 0);
        int d6 = d(f, 16);
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.DefaultTimeBar, 0, 0);
            try {
                Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.DefaultTimeBar_scrubber_drawable);
                this.k = drawable;
                if (drawable != null) {
                    n(drawable);
                    d2 = Math.max(drawable.getMinimumHeight(), d2);
                }
                this.l = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_bar_height, d);
                this.m = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_touch_target_height, d2);
                this.n = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_ad_marker_width, d3);
                this.f225o = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_enabled_size, d4);
                this.p = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_disabled_size, d5);
                this.q = obtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_dragged_size, d6);
                int i2 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_color, -1);
                int i3 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_scrubber_color, -1);
                int i4 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_buffered_color, -855638017);
                int i5 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_unplayed_color, 872415231);
                int i6 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_ad_marker_color, -1291845888);
                int i7 = obtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_ad_marker_color, 872414976);
                paint.setColor(i2);
                paint6.setColor(i3);
                paint2.setColor(i4);
                paint3.setColor(i5);
                paint4.setColor(i6);
                paint5.setColor(i7);
                obtainStyledAttributes.recycle();
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.l = d;
            this.m = d2;
            this.n = d3;
            this.f225o = d4;
            this.p = d5;
            this.q = d6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.k = null;
        }
        StringBuilder sb = new StringBuilder();
        this.t = sb;
        this.u = new Formatter(sb, Locale.getDefault());
        this.v = new Runnable() { // from class: o.ki1
            @Override // java.lang.Runnable
            public final void run() {
                DefaultTimeBar.this.h();
            }
        };
        Drawable drawable2 = this.k;
        if (drawable2 != null) {
            this.r = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.r = (Math.max(this.p, Math.max(this.f225o, this.q)) + 1) / 2;
        }
        this.E = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.D = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.li1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DefaultTimeBar.this.i(valueAnimator2);
            }
        });
        this.H = C.TIME_UNSET;
        this.A = C.TIME_UNSET;
        this.z = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}
