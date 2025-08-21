package o;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public final class ob1 {
    public final String a;
    public final List b;

    public ob1(String str, List list) {
        cr3.f(str, "baseUrl");
        this.a = str;
        this.b = list;
    }

    public final yb1 a() {
        List<xb1> list = this.b;
        Object obj = null;
        if (list == null) {
            return null;
        }
        ArrayList<kb1> arrayList = new ArrayList();
        for (xb1 xb1Var : list) {
            List a = xb1Var.a();
            if (a == null) {
                a = vu0.j();
            }
            av0.x(arrayList, a);
        }
        ArrayList arrayList2 = new ArrayList();
        for (kb1 kb1Var : arrayList) {
            List a2 = kb1Var.a();
            if (a2 == null) {
                a2 = vu0.j();
            }
            av0.x(arrayList2, a2);
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((yb1) next).a()) {
                obj = next;
                break;
            }
        }
        return (yb1) obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ob1)) {
            return false;
        }
        ob1 ob1Var = (ob1) obj;
        if (cr3.a(this.a, ob1Var.a) && cr3.a(this.b, ob1Var.b)) {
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
        return "DashManifestWrapper(baseUrl=" + this.a + ", periods=" + this.b + ')';
    }
}
