package o;

import java.util.List;
/* loaded from: classes4.dex */
public final class xb1 {
    public final String a;
    public final List b;

    public xb1(String str, List list) {
        cr3.f(str, "id");
        this.a = str;
        this.b = list;
    }

    public final List a() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xb1)) {
            return false;
        }
        xb1 xb1Var = (xb1) obj;
        if (cr3.a(this.a, xb1Var.a) && cr3.a(this.b, xb1Var.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        List list = this.b;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        return "DashPeriod(id=" + this.a + ", adaptationSets=" + this.b + ')';
    }
}
