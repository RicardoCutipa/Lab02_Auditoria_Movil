package o;

import java.util.List;
/* loaded from: classes.dex */
public final class ml5 {
    public final List a;
    public final Integer b;
    public final jl5 c;
    public final int d;

    public ml5(List list, Integer num, jl5 jl5Var, int i) {
        cr3.f(list, "pages");
        cr3.f(jl5Var, "config");
        this.a = list;
        this.b = num;
        this.c = jl5Var;
        this.d = i;
    }

    public final Integer a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ml5) {
            ml5 ml5Var = (ml5) obj;
            if (cr3.a(this.a, ml5Var.a) && cr3.a(this.b, ml5Var.b) && cr3.a(this.c, ml5Var.c) && this.d == ml5Var.d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = this.a.hashCode();
        Integer num = this.b;
        if (num != null) {
            i = num.hashCode();
        } else {
            i = 0;
        }
        return hashCode + i + this.c.hashCode() + this.d;
    }

    public String toString() {
        return "PagingState(pages=" + this.a + ", anchorPosition=" + this.b + ", config=" + this.c + ", leadingPlaceholderCount=" + this.d + ')';
    }
}
