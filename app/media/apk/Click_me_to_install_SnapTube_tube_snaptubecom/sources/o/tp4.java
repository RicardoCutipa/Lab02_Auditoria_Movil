package o;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public final class tp4 {
    public final String a;
    public final List b;

    public tp4(String str, List list) {
        cr3.f(str, "id");
        cr3.f(list, "rules");
        this.a = str;
        this.b = list;
    }

    public final tp4 a(String str, List list) {
        cr3.f(str, "id");
        cr3.f(list, "rules");
        return new tp4(str, list);
    }

    public final tp4 b(vu2 vu2Var) {
        cr3.f(vu2Var, "predicate");
        String str = this.a;
        List list = this.b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Boolean) vu2Var.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return a(str, arrayList);
    }

    public final String c() {
        return this.a;
    }

    public final List d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tp4)) {
            return false;
        }
        tp4 tp4Var = (tp4) obj;
        if (cr3.a(this.a, tp4Var.a) && cr3.a(this.b, tp4Var.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        String str = this.a;
        List list = this.b;
        return "MediationPlacement(id=" + str + ", rules=" + list + ")";
    }
}
