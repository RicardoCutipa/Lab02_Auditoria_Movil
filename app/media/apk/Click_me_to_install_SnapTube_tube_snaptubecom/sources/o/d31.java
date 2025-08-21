package o;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public abstract class d31 implements f31 {
    public final List a = new ArrayList();
    public Object b;
    public g31 c;
    public a d;

    /* loaded from: classes.dex */
    public interface a {
        void a(List list);

        void b(List list);
    }

    public d31(g31 g31Var) {
        this.c = g31Var;
    }

    @Override // o.f31
    public void a(Object obj) {
        this.b = obj;
        h(this.d, obj);
    }

    public abstract boolean b(p59 p59Var);

    public abstract boolean c(Object obj);

    public boolean d(String str) {
        Object obj = this.b;
        if (obj != null && c(obj) && this.a.contains(str)) {
            return true;
        }
        return false;
    }

    public void e(Iterable iterable) {
        this.a.clear();
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            p59 p59Var = (p59) it2.next();
            if (b(p59Var)) {
                this.a.add(p59Var.a);
            }
        }
        if (this.a.isEmpty()) {
            this.c.c(this);
        } else {
            this.c.a(this);
        }
        h(this.d, this.b);
    }

    public void f() {
        if (!this.a.isEmpty()) {
            this.a.clear();
            this.c.c(this);
        }
    }

    public void g(a aVar) {
        if (this.d != aVar) {
            this.d = aVar;
            h(aVar, this.b);
        }
    }

    public final void h(a aVar, Object obj) {
        if (!this.a.isEmpty() && aVar != null) {
            if (obj != null && !c(obj)) {
                aVar.a(this.a);
            } else {
                aVar.b(this.a);
            }
        }
    }
}
