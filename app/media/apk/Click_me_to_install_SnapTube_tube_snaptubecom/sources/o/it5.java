package o;
/* loaded from: classes2.dex */
public final class it5 {
    public static final it5 e = new it5(1.0f);
    public final float a;
    public final float b;
    public final boolean c;
    public final int d;

    public it5(float f) {
        this(f, 1.0f, false);
    }

    public long a(long j) {
        return j * this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || it5.class != obj.getClass()) {
            return false;
        }
        it5 it5Var = (it5) obj;
        if (this.a == it5Var.a && this.b == it5Var.b && this.c == it5Var.c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + Float.floatToRawIntBits(this.a)) * 31) + Float.floatToRawIntBits(this.b)) * 31) + (this.c ? 1 : 0);
    }

    public it5(float f, float f2, boolean z) {
        ju.a(f > 0.0f);
        ju.a(f2 > 0.0f);
        this.a = f;
        this.b = f2;
        this.c = z;
        this.d = Math.round(f * 1000.0f);
    }
}
