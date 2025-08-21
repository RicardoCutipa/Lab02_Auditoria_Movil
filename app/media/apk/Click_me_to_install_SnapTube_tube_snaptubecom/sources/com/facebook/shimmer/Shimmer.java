package com.facebook.shimmer;

import android.content.res.TypedArray;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
/* loaded from: classes2.dex */
public class Shimmer {
    public final float[] a = new float[4];
    public final int[] b = new int[4];
    public final RectF c = new RectF();
    public int d = 0;
    public int e = -1;
    public int f = 1291845631;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public float j = 1.0f;
    public float k = 1.0f;
    public float l = 0.0f;
    public float m = 0.5f;
    public float n = 20.0f;

    /* renamed from: o  reason: collision with root package name */
    public boolean f124o = true;
    public boolean p = true;
    public boolean q = true;
    public int r = -1;
    public int s = 1;
    public long t = 1000;
    public long u;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Direction {
        public static final int BOTTOM_TO_TOP = 3;
        public static final int LEFT_TO_RIGHT = 0;
        public static final int RIGHT_TO_LEFT = 2;
        public static final int TOP_TO_BOTTOM = 1;
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Shape {
        public static final int LINEAR = 0;
        public static final int RADIAL = 1;
    }

    /* loaded from: classes2.dex */
    public static class a extends b {
        public a() {
            this.a.q = true;
        }

        @Override // com.facebook.shimmer.Shimmer.b
        /* renamed from: v */
        public a d() {
            return this;
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class b {
        public final Shimmer a = new Shimmer();

        public static float b(float f, float f2, float f3) {
            return Math.min(f2, Math.max(f, f3));
        }

        public Shimmer a() {
            this.a.b();
            this.a.c();
            return this.a;
        }

        public b c(TypedArray typedArray) {
            int i = R$styleable.ShimmerFrameLayout_shimmer_clip_to_children;
            if (typedArray.hasValue(i)) {
                g(typedArray.getBoolean(i, this.a.f124o));
            }
            int i2 = R$styleable.ShimmerFrameLayout_shimmer_auto_start;
            if (typedArray.hasValue(i2)) {
                e(typedArray.getBoolean(i2, this.a.p));
            }
            int i3 = R$styleable.ShimmerFrameLayout_shimmer_base_alpha;
            if (typedArray.hasValue(i3)) {
                f(typedArray.getFloat(i3, 0.3f));
            }
            int i4 = R$styleable.ShimmerFrameLayout_shimmer_highlight_alpha;
            if (typedArray.hasValue(i4)) {
                n(typedArray.getFloat(i4, 1.0f));
            }
            int i5 = R$styleable.ShimmerFrameLayout_shimmer_duration;
            if (typedArray.hasValue(i5)) {
                j(typedArray.getInt(i5, (int) this.a.t));
            }
            int i6 = R$styleable.ShimmerFrameLayout_shimmer_repeat_count;
            if (typedArray.hasValue(i6)) {
                p(typedArray.getInt(i6, this.a.r));
            }
            int i7 = R$styleable.ShimmerFrameLayout_shimmer_repeat_delay;
            if (typedArray.hasValue(i7)) {
                q(typedArray.getInt(i7, (int) this.a.u));
            }
            int i8 = R$styleable.ShimmerFrameLayout_shimmer_repeat_mode;
            if (typedArray.hasValue(i8)) {
                r(typedArray.getInt(i8, this.a.s));
            }
            int i9 = R$styleable.ShimmerFrameLayout_shimmer_direction;
            if (typedArray.hasValue(i9)) {
                int i10 = typedArray.getInt(i9, this.a.d);
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            h(0);
                        } else {
                            h(3);
                        }
                    } else {
                        h(2);
                    }
                } else {
                    h(1);
                }
            }
            int i11 = R$styleable.ShimmerFrameLayout_shimmer_shape;
            if (typedArray.hasValue(i11)) {
                if (typedArray.getInt(i11, this.a.g) != 1) {
                    s(0);
                } else {
                    s(1);
                }
            }
            int i12 = R$styleable.ShimmerFrameLayout_shimmer_dropoff;
            if (typedArray.hasValue(i12)) {
                i(typedArray.getFloat(i12, this.a.m));
            }
            int i13 = R$styleable.ShimmerFrameLayout_shimmer_fixed_width;
            if (typedArray.hasValue(i13)) {
                l(typedArray.getDimensionPixelSize(i13, this.a.h));
            }
            int i14 = R$styleable.ShimmerFrameLayout_shimmer_fixed_height;
            if (typedArray.hasValue(i14)) {
                k(typedArray.getDimensionPixelSize(i14, this.a.i));
            }
            int i15 = R$styleable.ShimmerFrameLayout_shimmer_intensity;
            if (typedArray.hasValue(i15)) {
                o(typedArray.getFloat(i15, this.a.l));
            }
            int i16 = R$styleable.ShimmerFrameLayout_shimmer_width_ratio;
            if (typedArray.hasValue(i16)) {
                u(typedArray.getFloat(i16, this.a.j));
            }
            int i17 = R$styleable.ShimmerFrameLayout_shimmer_height_ratio;
            if (typedArray.hasValue(i17)) {
                m(typedArray.getFloat(i17, this.a.k));
            }
            int i18 = R$styleable.ShimmerFrameLayout_shimmer_tilt;
            if (typedArray.hasValue(i18)) {
                t(typedArray.getFloat(i18, this.a.n));
            }
            return d();
        }

        public abstract b d();

        public b e(boolean z) {
            this.a.p = z;
            return d();
        }

        public b f(float f) {
            Shimmer shimmer = this.a;
            shimmer.f = (((int) (b(0.0f, 1.0f, f) * 255.0f)) << 24) | (shimmer.f & ViewCompat.MEASURED_SIZE_MASK);
            return d();
        }

        public b g(boolean z) {
            this.a.f124o = z;
            return d();
        }

        public b h(int i) {
            this.a.d = i;
            return d();
        }

        public b i(float f) {
            if (f >= 0.0f) {
                this.a.m = f;
                return d();
            }
            throw new IllegalArgumentException("Given invalid dropoff value: " + f);
        }

        public b j(long j) {
            if (j >= 0) {
                this.a.t = j;
                return d();
            }
            throw new IllegalArgumentException("Given a negative duration: " + j);
        }

        public b k(int i) {
            if (i >= 0) {
                this.a.i = i;
                return d();
            }
            throw new IllegalArgumentException("Given invalid height: " + i);
        }

        public b l(int i) {
            if (i >= 0) {
                this.a.h = i;
                return d();
            }
            throw new IllegalArgumentException("Given invalid width: " + i);
        }

        public b m(float f) {
            if (f >= 0.0f) {
                this.a.k = f;
                return d();
            }
            throw new IllegalArgumentException("Given invalid height ratio: " + f);
        }

        public b n(float f) {
            Shimmer shimmer = this.a;
            shimmer.e = (((int) (b(0.0f, 1.0f, f) * 255.0f)) << 24) | (shimmer.e & ViewCompat.MEASURED_SIZE_MASK);
            return d();
        }

        public b o(float f) {
            if (f >= 0.0f) {
                this.a.l = f;
                return d();
            }
            throw new IllegalArgumentException("Given invalid intensity value: " + f);
        }

        public b p(int i) {
            this.a.r = i;
            return d();
        }

        public b q(long j) {
            if (j >= 0) {
                this.a.u = j;
                return d();
            }
            throw new IllegalArgumentException("Given a negative repeat delay: " + j);
        }

        public b r(int i) {
            this.a.s = i;
            return d();
        }

        public b s(int i) {
            this.a.g = i;
            return d();
        }

        public b t(float f) {
            this.a.n = f;
            return d();
        }

        public b u(float f) {
            if (f >= 0.0f) {
                this.a.j = f;
                return d();
            }
            throw new IllegalArgumentException("Given invalid width ratio: " + f);
        }
    }

    /* loaded from: classes2.dex */
    public static class c extends b {
        public c() {
            this.a.q = false;
        }

        @Override // com.facebook.shimmer.Shimmer.b
        /* renamed from: v */
        public c c(TypedArray typedArray) {
            super.c(typedArray);
            int i = R$styleable.ShimmerFrameLayout_shimmer_base_color;
            if (typedArray.hasValue(i)) {
                x(typedArray.getColor(i, this.a.f));
            }
            int i2 = R$styleable.ShimmerFrameLayout_shimmer_highlight_color;
            if (typedArray.hasValue(i2)) {
                y(typedArray.getColor(i2, this.a.e));
            }
            return d();
        }

        @Override // com.facebook.shimmer.Shimmer.b
        /* renamed from: w */
        public c d() {
            return this;
        }

        public c x(int i) {
            Shimmer shimmer = this.a;
            shimmer.f = (i & ViewCompat.MEASURED_SIZE_MASK) | (shimmer.f & ViewCompat.MEASURED_STATE_MASK);
            return d();
        }

        public c y(int i) {
            this.a.e = i;
            return d();
        }
    }

    public int a(int i) {
        int i2 = this.i;
        if (i2 <= 0) {
            return Math.round(this.k * i);
        }
        return i2;
    }

    public void b() {
        if (this.g != 1) {
            int[] iArr = this.b;
            int i = this.f;
            iArr[0] = i;
            int i2 = this.e;
            iArr[1] = i2;
            iArr[2] = i2;
            iArr[3] = i;
            return;
        }
        int[] iArr2 = this.b;
        int i3 = this.e;
        iArr2[0] = i3;
        iArr2[1] = i3;
        int i4 = this.f;
        iArr2[2] = i4;
        iArr2[3] = i4;
    }

    public void c() {
        if (this.g != 1) {
            this.a[0] = Math.max(((1.0f - this.l) - this.m) / 2.0f, 0.0f);
            this.a[1] = Math.max(((1.0f - this.l) - 0.001f) / 2.0f, 0.0f);
            this.a[2] = Math.min(((this.l + 1.0f) + 0.001f) / 2.0f, 1.0f);
            this.a[3] = Math.min(((this.l + 1.0f) + this.m) / 2.0f, 1.0f);
            return;
        }
        float[] fArr = this.a;
        fArr[0] = 0.0f;
        fArr[1] = Math.min(this.l, 1.0f);
        this.a[2] = Math.min(this.l + this.m, 1.0f);
        this.a[3] = 1.0f;
    }

    public int d(int i) {
        int i2 = this.h;
        if (i2 <= 0) {
            return Math.round(this.j * i);
        }
        return i2;
    }
}
