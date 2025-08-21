package o;

import java.util.List;
/* loaded from: classes4.dex */
public final class vu1 {
    public final List a;
    public final jj5 b;

    public vu1(List list, jj5 jj5Var) {
        cr3.f(list, "downloadList");
        this.a = list;
        this.b = jj5Var;
    }

    public final List a() {
        return this.a;
    }

    public final jj5 b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vu1)) {
            return false;
        }
        vu1 vu1Var = (vu1) obj;
        if (cr3.a(this.a, vu1Var.a) && cr3.a(this.b, vu1Var.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        jj5 jj5Var = this.b;
        if (jj5Var == null) {
            hashCode = 0;
        } else {
            hashCode = jj5Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        List list = this.a;
        jj5 jj5Var = this.b;
        return "DownloadingChangeModel(downloadList=" + list + ", optionalModel=" + jj5Var + ")";
    }

    public /* synthetic */ vu1(List list, jj5 jj5Var, int i, nf1 nf1Var) {
        this(list, (i & 2) != 0 ? null : jj5Var);
    }
}
