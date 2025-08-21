package o;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o.d31;
/* loaded from: classes.dex */
public class q49 implements d31.a {
    public static final String d = gb4.f("WorkConstraintsTracker");
    public final p49 a;
    public final d31[] b;
    public final Object c;

    public q49(Context context, rx7 rx7Var, p49 p49Var) {
        Context applicationContext = context.getApplicationContext();
        this.a = p49Var;
        this.b = new d31[]{new s80(applicationContext, rx7Var), new h90(applicationContext, rx7Var), new dp7(applicationContext, rx7Var), new e35(applicationContext, rx7Var), new y35(applicationContext, rx7Var), new m35(applicationContext, rx7Var), new g35(applicationContext, rx7Var)};
        this.c = new Object();
    }

    @Override // o.d31.a
    public void a(List list) {
        synchronized (this.c) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (c(str)) {
                        gb4.c().a(d, String.format("Constraints met for %s", str), new Throwable[0]);
                        arrayList.add(str);
                    }
                }
                p49 p49Var = this.a;
                if (p49Var != null) {
                    p49Var.f(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.d31.a
    public void b(List list) {
        synchronized (this.c) {
            try {
                p49 p49Var = this.a;
                if (p49Var != null) {
                    p49Var.b(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c(String str) {
        d31[] d31VarArr;
        synchronized (this.c) {
            try {
                for (d31 d31Var : this.b) {
                    if (d31Var.d(str)) {
                        gb4.c().a(d, String.format("Work %s constrained by %s", str, d31Var.getClass().getSimpleName()), new Throwable[0]);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(Iterable iterable) {
        synchronized (this.c) {
            try {
                for (d31 d31Var : this.b) {
                    d31Var.g(null);
                }
                for (d31 d31Var2 : this.b) {
                    d31Var2.e(iterable);
                }
                for (d31 d31Var3 : this.b) {
                    d31Var3.g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.c) {
            try {
                for (d31 d31Var : this.b) {
                    d31Var.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
