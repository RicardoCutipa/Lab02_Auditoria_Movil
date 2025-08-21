package o;

import java.util.List;
/* loaded from: classes4.dex */
public final class kb1 {
    public final int a;
    public final String b;
    public final List c;

    public kb1(int i, String str, List list) {
        cr3.f(str, "type");
        this.a = i;
        this.b = str;
        this.c = list;
    }

    public final List a() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kb1)) {
            return false;
        }
        kb1 kb1Var = (kb1) obj;
        if (this.a == kb1Var.a && cr3.a(this.b, kb1Var.b) && cr3.a(this.c, kb1Var.c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((this.a * 31) + this.b.hashCode()) * 31;
        List list = this.c;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        return "DashAdaptationSet(id=" + this.a + ", type=" + this.b + ", representations=" + this.c + ')';
    }
}
