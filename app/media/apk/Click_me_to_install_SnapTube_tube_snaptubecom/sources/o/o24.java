package o;

import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes3.dex */
public abstract class o24 {
    public static final a c = new a(null);
    public int a = 2;
    public final ArrayList b = new ArrayList();

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final int a() {
        return this.a;
    }

    public void c() {
        Iterator it2 = this.b.iterator();
        if (!it2.hasNext()) {
            this.b.clear();
        } else {
            j58.a(it2.next());
            throw null;
        }
    }

    public void e() {
        this.a = 2;
    }

    public void f() {
        this.a = 1;
        Iterator it2 = this.b.iterator();
        if (!it2.hasNext()) {
            return;
        }
        j58.a(it2.next());
        throw null;
    }

    public void b() {
    }

    public void d() {
    }

    public void g() {
    }
}
