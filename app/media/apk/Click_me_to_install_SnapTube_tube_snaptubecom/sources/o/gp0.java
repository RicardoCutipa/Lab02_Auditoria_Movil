package o;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes5.dex */
public final class gp0 {
    public final String a;
    public List b;
    public final List c;
    public final Set d;
    public final List e;
    public final List f;
    public final List g;

    public gp0(String str) {
        cr3.f(str, "serialName");
        this.a = str;
        this.b = vu0.j();
        this.c = new ArrayList();
        this.d = new HashSet();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    public static /* synthetic */ void b(gp0 gp0Var, String str, j37 j37Var, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            list = vu0.j();
        }
        if ((i & 8) != 0) {
            z = false;
        }
        gp0Var.a(str, j37Var, list, z);
    }

    public final void a(String str, j37 j37Var, List list, boolean z) {
        cr3.f(str, "elementName");
        cr3.f(j37Var, "descriptor");
        cr3.f(list, "annotations");
        if (this.d.add(str)) {
            this.c.add(str);
            this.e.add(j37Var);
            this.f.add(list);
            this.g.add(Boolean.valueOf(z));
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + str + "' is already registered").toString());
    }

    public final List c() {
        return this.b;
    }

    public final List d() {
        return this.f;
    }

    public final List e() {
        return this.e;
    }

    public final List f() {
        return this.c;
    }

    public final List g() {
        return this.g;
    }

    public final void h(List list) {
        cr3.f(list, "<set-?>");
        this.b = list;
    }
}
