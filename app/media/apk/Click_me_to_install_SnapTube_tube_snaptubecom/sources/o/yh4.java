package o;

import java.util.List;
import o.cr7;
import o.j37;
/* loaded from: classes5.dex */
public abstract class yh4 implements j37 {
    public final String a;
    public final j37 b;
    public final j37 c;
    public final int d;

    public /* synthetic */ yh4(String str, j37 j37Var, j37 j37Var2, nf1 nf1Var) {
        this(str, j37Var, j37Var2);
    }

    @Override // o.j37
    public boolean b() {
        return j37.a.c(this);
    }

    @Override // o.j37
    public int c(String str) {
        cr3.f(str, "name");
        Integer m = vq7.m(str);
        if (m != null) {
            return m.intValue();
        }
        throw new IllegalArgumentException(str + " is not a valid map index");
    }

    @Override // o.j37
    public o37 d() {
        return cr7.c.a;
    }

    @Override // o.j37
    public int e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh4)) {
            return false;
        }
        yh4 yh4Var = (yh4) obj;
        if (cr3.a(i(), yh4Var.i()) && cr3.a(this.b, yh4Var.b) && cr3.a(this.c, yh4Var.c)) {
            return true;
        }
        return false;
    }

    @Override // o.j37
    public String f(int i) {
        return String.valueOf(i);
    }

    @Override // o.j37
    public List g(int i) {
        if (i >= 0) {
            return vu0.j();
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + i() + " expects only non-negative indices").toString());
    }

    @Override // o.j37
    public List getAnnotations() {
        return j37.a.a(this);
    }

    @Override // o.j37
    public j37 h(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.c;
                }
                throw new IllegalStateException("Unreached".toString());
            }
            return this.b;
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + i() + " expects only non-negative indices").toString());
    }

    public int hashCode() {
        return (((i().hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @Override // o.j37
    public String i() {
        return this.a;
    }

    @Override // o.j37
    public boolean isInline() {
        return j37.a.b(this);
    }

    @Override // o.j37
    public boolean j(int i) {
        if (i >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + i() + " expects only non-negative indices").toString());
    }

    public String toString() {
        return i() + '(' + this.b + ", " + this.c + ')';
    }

    public yh4(String str, j37 j37Var, j37 j37Var2) {
        this.a = str;
        this.b = j37Var;
        this.c = j37Var2;
        this.d = 2;
    }
}
