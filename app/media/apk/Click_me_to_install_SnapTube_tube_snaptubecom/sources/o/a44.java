package o;

import java.util.List;
import o.cr7;
import o.j37;
/* loaded from: classes5.dex */
public abstract class a44 implements j37 {
    public final j37 a;
    public final int b;

    public /* synthetic */ a44(j37 j37Var, nf1 nf1Var) {
        this(j37Var);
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
        throw new IllegalArgumentException(str + " is not a valid list index");
    }

    @Override // o.j37
    public o37 d() {
        return cr7.b.a;
    }

    @Override // o.j37
    public int e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a44)) {
            return false;
        }
        a44 a44Var = (a44) obj;
        if (cr3.a(this.a, a44Var.a) && cr3.a(i(), a44Var.i())) {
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
            return this.a;
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + i() + " expects only non-negative indices").toString());
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + i().hashCode();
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
        return i() + '(' + this.a + ')';
    }

    public a44(j37 j37Var) {
        this.a = j37Var;
        this.b = 1;
    }
}
