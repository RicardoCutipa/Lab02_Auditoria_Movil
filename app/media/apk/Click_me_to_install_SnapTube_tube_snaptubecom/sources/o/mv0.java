package o;
/* loaded from: classes.dex */
public final class mv0 {
    public final c54 a;
    public final c54 b;
    public final c54 c;
    public final d54 d;
    public final d54 e;

    public mv0(c54 c54Var, c54 c54Var2, c54 c54Var3, d54 d54Var, d54 d54Var2) {
        cr3.f(c54Var, "refresh");
        cr3.f(c54Var2, "prepend");
        cr3.f(c54Var3, "append");
        cr3.f(d54Var, "source");
        this.a = c54Var;
        this.b = c54Var2;
        this.c = c54Var3;
        this.d = d54Var;
        this.e = d54Var2;
    }

    public final c54 a() {
        return this.c;
    }

    public final c54 b() {
        return this.b;
    }

    public final c54 c() {
        return this.a;
    }

    public final d54 d() {
        return this.d;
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
        if (!cr3.a(mv0.class, cls)) {
            return false;
        }
        if (obj != null) {
            mv0 mv0Var = (mv0) obj;
            if (cr3.a(this.a, mv0Var.a) && cr3.a(this.b, mv0Var.b) && cr3.a(this.c, mv0Var.c) && cr3.a(this.d, mv0Var.d) && cr3.a(this.e, mv0Var.e)) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.paging.CombinedLoadStates");
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        d54 d54Var = this.e;
        if (d54Var == null) {
            hashCode = 0;
        } else {
            hashCode = d54Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        return "CombinedLoadStates(refresh=" + this.a + ", prepend=" + this.b + ", append=" + this.c + ", source=" + this.d + ", mediator=" + this.e + ')';
    }
}
