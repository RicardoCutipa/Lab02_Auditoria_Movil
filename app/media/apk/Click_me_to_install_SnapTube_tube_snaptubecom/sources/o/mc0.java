package o;

import android.graphics.Rect;
/* loaded from: classes.dex */
public final class mc0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public mc0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final int a() {
        return this.d - this.b;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.c - this.a;
    }

    public final boolean e() {
        if (a() == 0 && d() == 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            cls = null;
        } else {
            cls = obj.getClass();
        }
        if (!cr3.a(mc0.class, cls)) {
            return false;
        }
        if (obj != null) {
            mc0 mc0Var = (mc0) obj;
            if (this.a == mc0Var.a && this.b == mc0Var.b && this.c == mc0Var.c && this.d == mc0Var.d) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.window.core.Bounds");
    }

    public final Rect f() {
        return new Rect(this.a, this.b, this.c, this.d);
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public String toString() {
        return ((Object) mc0.class.getSimpleName()) + " { [" + this.a + ',' + this.b + ',' + this.c + ',' + this.d + "] }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mc0(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        cr3.f(rect, "rect");
    }
}
