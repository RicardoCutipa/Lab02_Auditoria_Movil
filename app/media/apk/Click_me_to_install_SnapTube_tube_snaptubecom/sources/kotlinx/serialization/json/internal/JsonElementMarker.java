package kotlinx.serialization.json.internal;

import o.cr3;
import o.j12;
import o.j37;
/* loaded from: classes5.dex */
public final class JsonElementMarker {
    public final j12 a;
    public boolean b;

    public JsonElementMarker(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        this.a = new j12(j37Var, new JsonElementMarker$origin$1(this));
    }

    public final boolean b() {
        return this.b;
    }

    public final void c(int i) {
        this.a.a(i);
    }

    public final int d() {
        return this.a.d();
    }

    public final boolean e(j37 j37Var, int i) {
        boolean z;
        if (!j37Var.j(i) && j37Var.h(i).b()) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        return z;
    }
}
