package o;

import java.util.List;
/* loaded from: classes5.dex */
public final class x41 implements j37 {
    public final j37 a;
    public final ex3 b;
    public final String c;

    public x41(j37 j37Var, ex3 ex3Var) {
        cr3.f(j37Var, "original");
        cr3.f(ex3Var, "kClass");
        this.a = j37Var;
        this.b = ex3Var;
        this.c = j37Var.i() + '<' + ex3Var.d() + '>';
    }

    @Override // o.j37
    public boolean b() {
        return this.a.b();
    }

    @Override // o.j37
    public int c(String str) {
        cr3.f(str, "name");
        return this.a.c(str);
    }

    @Override // o.j37
    public o37 d() {
        return this.a.d();
    }

    @Override // o.j37
    public int e() {
        return this.a.e();
    }

    public boolean equals(Object obj) {
        x41 x41Var;
        if (obj instanceof x41) {
            x41Var = (x41) obj;
        } else {
            x41Var = null;
        }
        if (x41Var == null || !cr3.a(this.a, x41Var.a) || !cr3.a(x41Var.b, this.b)) {
            return false;
        }
        return true;
    }

    @Override // o.j37
    public String f(int i) {
        return this.a.f(i);
    }

    @Override // o.j37
    public List g(int i) {
        return this.a.g(i);
    }

    @Override // o.j37
    public List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // o.j37
    public j37 h(int i) {
        return this.a.h(i);
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + i().hashCode();
    }

    @Override // o.j37
    public String i() {
        return this.c;
    }

    @Override // o.j37
    public boolean isInline() {
        return this.a.isInline();
    }

    @Override // o.j37
    public boolean j(int i) {
        return this.a.j(i);
    }

    public String toString() {
        return "ContextDescriptor(kClass: " + this.b + ", original: " + this.a + ')';
    }
}
