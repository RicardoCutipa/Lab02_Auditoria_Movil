package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.google.android.material.R$styleable;
import o.aa1;
import o.qf6;
import o.wl6;
import o.x;
import o.x02;
import o.x51;
import o.y51;
import o.yi4;
/* loaded from: classes2.dex */
public class a {
    public static final x51 m = new qf6(0.5f);
    public y51 a;
    public y51 b;
    public y51 c;
    public y51 d;
    public x51 e;
    public x51 f;
    public x51 g;
    public x51 h;
    public x02 i;
    public x02 j;
    public x02 k;
    public x02 l;

    /* loaded from: classes2.dex */
    public interface c {
        x51 a(x51 x51Var);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i, int i2) {
        return c(context, i, i2, 0);
    }

    public static b c(Context context, int i, int i2, int i3) {
        return d(context, i, i2, new x(i3));
    }

    public static b d(Context context, int i, int i2, x51 x51Var) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, R$styleable.ShapeAppearance);
        try {
            int i3 = obtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamily, 0);
            int i4 = obtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopLeft, i3);
            int i5 = obtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopRight, i3);
            int i6 = obtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomRight, i3);
            int i7 = obtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomLeft, i3);
            x51 m2 = m(obtainStyledAttributes, R$styleable.ShapeAppearance_cornerSize, x51Var);
            x51 m3 = m(obtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopLeft, m2);
            x51 m4 = m(obtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopRight, m2);
            x51 m5 = m(obtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomRight, m2);
            return new b().C(i4, m3).G(i5, m4).x(i6, m5).t(i7, m(obtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomLeft, m2));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i, int i2) {
        return f(context, attributeSet, i, i2, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        return g(context, attributeSet, i, i2, new x(i3));
    }

    public static b g(Context context, AttributeSet attributeSet, int i, int i2, x51 x51Var) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialShape, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearance, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearanceOverlay, 0);
        obtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, x51Var);
    }

    public static x51 m(TypedArray typedArray, int i, x51 x51Var) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue == null) {
            return x51Var;
        }
        int i2 = peekValue.type;
        if (i2 == 5) {
            return new x(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        if (i2 == 6) {
            return new qf6(peekValue.getFraction(1.0f, 1.0f));
        }
        return x51Var;
    }

    public x02 h() {
        return this.k;
    }

    public y51 i() {
        return this.d;
    }

    public x51 j() {
        return this.h;
    }

    public y51 k() {
        return this.c;
    }

    public x51 l() {
        return this.g;
    }

    public x02 n() {
        return this.l;
    }

    public x02 o() {
        return this.j;
    }

    public x02 p() {
        return this.i;
    }

    public y51 q() {
        return this.a;
    }

    public x51 r() {
        return this.e;
    }

    public y51 s() {
        return this.b;
    }

    public x51 t() {
        return this.f;
    }

    public boolean u(RectF rectF) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.l.getClass().equals(x02.class) && this.j.getClass().equals(x02.class) && this.i.getClass().equals(x02.class) && this.k.getClass().equals(x02.class)) {
            z = true;
        } else {
            z = false;
        }
        float a = this.e.a(rectF);
        if (this.f.a(rectF) == a && this.h.a(rectF) == a && this.g.a(rectF) == a) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((this.b instanceof wl6) && (this.a instanceof wl6) && (this.c instanceof wl6) && (this.d instanceof wl6)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z || !z2 || !z3) {
            return false;
        }
        return true;
    }

    public b v() {
        return new b(this);
    }

    public a w(float f) {
        return v().o(f).m();
    }

    public a x(x51 x51Var) {
        return v().p(x51Var).m();
    }

    public a y(c cVar) {
        return v().F(cVar.a(r())).J(cVar.a(t())).w(cVar.a(j())).A(cVar.a(l())).m();
    }

    public a(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public y51 a;
        public y51 b;
        public y51 c;
        public y51 d;
        public x51 e;
        public x51 f;
        public x51 g;
        public x51 h;
        public x02 i;
        public x02 j;
        public x02 k;
        public x02 l;

        public b() {
            this.a = yi4.b();
            this.b = yi4.b();
            this.c = yi4.b();
            this.d = yi4.b();
            this.e = new x(0.0f);
            this.f = new x(0.0f);
            this.g = new x(0.0f);
            this.h = new x(0.0f);
            this.i = yi4.c();
            this.j = yi4.c();
            this.k = yi4.c();
            this.l = yi4.c();
        }

        public static float n(y51 y51Var) {
            if (y51Var instanceof wl6) {
                return ((wl6) y51Var).a;
            }
            if (y51Var instanceof aa1) {
                return ((aa1) y51Var).a;
            }
            return -1.0f;
        }

        public b A(x51 x51Var) {
            this.g = x51Var;
            return this;
        }

        public b B(x02 x02Var) {
            this.i = x02Var;
            return this;
        }

        public b C(int i, x51 x51Var) {
            return D(yi4.a(i)).F(x51Var);
        }

        public b D(y51 y51Var) {
            this.a = y51Var;
            float n = n(y51Var);
            if (n != -1.0f) {
                E(n);
            }
            return this;
        }

        public b E(float f) {
            this.e = new x(f);
            return this;
        }

        public b F(x51 x51Var) {
            this.e = x51Var;
            return this;
        }

        public b G(int i, x51 x51Var) {
            return H(yi4.a(i)).J(x51Var);
        }

        public b H(y51 y51Var) {
            this.b = y51Var;
            float n = n(y51Var);
            if (n != -1.0f) {
                I(n);
            }
            return this;
        }

        public b I(float f) {
            this.f = new x(f);
            return this;
        }

        public b J(x51 x51Var) {
            this.f = x51Var;
            return this;
        }

        public a m() {
            return new a(this);
        }

        public b o(float f) {
            return E(f).I(f).z(f).v(f);
        }

        public b p(x51 x51Var) {
            return F(x51Var).J(x51Var).A(x51Var).w(x51Var);
        }

        public b q(int i, float f) {
            return r(yi4.a(i)).o(f);
        }

        public b r(y51 y51Var) {
            return D(y51Var).H(y51Var).y(y51Var).u(y51Var);
        }

        public b s(x02 x02Var) {
            this.k = x02Var;
            return this;
        }

        public b t(int i, x51 x51Var) {
            return u(yi4.a(i)).w(x51Var);
        }

        public b u(y51 y51Var) {
            this.d = y51Var;
            float n = n(y51Var);
            if (n != -1.0f) {
                v(n);
            }
            return this;
        }

        public b v(float f) {
            this.h = new x(f);
            return this;
        }

        public b w(x51 x51Var) {
            this.h = x51Var;
            return this;
        }

        public b x(int i, x51 x51Var) {
            return y(yi4.a(i)).A(x51Var);
        }

        public b y(y51 y51Var) {
            this.c = y51Var;
            float n = n(y51Var);
            if (n != -1.0f) {
                z(n);
            }
            return this;
        }

        public b z(float f) {
            this.g = new x(f);
            return this;
        }

        public b(a aVar) {
            this.a = yi4.b();
            this.b = yi4.b();
            this.c = yi4.b();
            this.d = yi4.b();
            this.e = new x(0.0f);
            this.f = new x(0.0f);
            this.g = new x(0.0f);
            this.h = new x(0.0f);
            this.i = yi4.c();
            this.j = yi4.c();
            this.k = yi4.c();
            this.l = yi4.c();
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = aVar.h;
            this.i = aVar.i;
            this.j = aVar.j;
            this.k = aVar.k;
            this.l = aVar.l;
        }
    }

    public a() {
        this.a = yi4.b();
        this.b = yi4.b();
        this.c = yi4.b();
        this.d = yi4.b();
        this.e = new x(0.0f);
        this.f = new x(0.0f);
        this.g = new x(0.0f);
        this.h = new x(0.0f);
        this.i = yi4.c();
        this.j = yi4.c();
        this.k = yi4.c();
        this.l = yi4.c();
    }
}
