package o;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
/* loaded from: classes2.dex */
public class lg9 {
    public static lg9 c = new lg9();
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();

    public static lg9 e() {
        return c;
    }

    public Collection a() {
        return Collections.unmodifiableCollection(this.b);
    }

    public void b(bf9 bf9Var) {
        this.a.add(bf9Var);
    }

    public Collection c() {
        return Collections.unmodifiableCollection(this.a);
    }

    public void d(bf9 bf9Var) {
        boolean g = g();
        this.a.remove(bf9Var);
        this.b.remove(bf9Var);
        if (g && !g()) {
            gi9.d().f();
        }
    }

    public void f(bf9 bf9Var) {
        boolean g = g();
        this.b.add(bf9Var);
        if (!g) {
            gi9.d().e();
        }
    }

    public boolean g() {
        if (this.b.size() > 0) {
            return true;
        }
        return false;
    }
}
