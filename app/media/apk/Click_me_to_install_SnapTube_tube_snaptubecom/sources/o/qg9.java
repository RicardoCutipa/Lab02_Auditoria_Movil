package o;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
/* loaded from: classes2.dex */
public class qg9 {
    public static qg9 c = new qg9();
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();

    public static qg9 e() {
        return c;
    }

    public Collection a() {
        return Collections.unmodifiableCollection(this.b);
    }

    public void b(se9 se9Var) {
        this.a.add(se9Var);
    }

    public Collection c() {
        return Collections.unmodifiableCollection(this.a);
    }

    public void d(se9 se9Var) {
        boolean g = g();
        this.a.remove(se9Var);
        this.b.remove(se9Var);
        if (g && !g()) {
            ii9.d().f();
        }
    }

    public void f(se9 se9Var) {
        boolean g = g();
        this.b.add(se9Var);
        if (!g) {
            ii9.d().e();
        }
    }

    public boolean g() {
        if (this.b.size() > 0) {
            return true;
        }
        return false;
    }
}
