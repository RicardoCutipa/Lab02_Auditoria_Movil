package o;

import android.app.Activity;
import android.content.Context;
import androidx.window.core.Version;
import androidx.window.layout.SidecarCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import o.ca7;
import o.p92;
/* loaded from: classes.dex */
public final class ca7 implements j29 {
    public static volatile ca7 d;
    public p92 a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static final a c = new a(null);
    public static final ReentrantLock e = new ReentrantLock();

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final ca7 a(Context context) {
            cr3.f(context, "context");
            if (ca7.d == null) {
                ReentrantLock reentrantLock = ca7.e;
                reentrantLock.lock();
                try {
                    if (ca7.d == null) {
                        ca7.d = new ca7(ca7.c.b(context));
                    }
                    dd8 dd8Var = dd8.a;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            ca7 ca7Var = ca7.d;
            cr3.c(ca7Var);
            return ca7Var;
        }

        public final p92 b(Context context) {
            cr3.f(context, "context");
            try {
                if (!c(SidecarCompat.f.c())) {
                    return null;
                }
                SidecarCompat sidecarCompat = new SidecarCompat(context);
                if (!sidecarCompat.l()) {
                    return null;
                }
                return sidecarCompat;
            } catch (Throwable unused) {
                return null;
            }
        }

        public final boolean c(Version version) {
            if (version == null || version.compareTo(Version.f.a()) < 0) {
                return false;
            }
            return true;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public final class b implements p92.a {
        public final /* synthetic */ ca7 a;

        public b(ca7 ca7Var) {
            cr3.f(ca7Var, "this$0");
            this.a = ca7Var;
        }

        @Override // o.p92.a
        public void a(Activity activity, v39 v39Var) {
            cr3.f(activity, "activity");
            cr3.f(v39Var, "newLayout");
            Iterator it2 = this.a.h().iterator();
            while (it2.hasNext()) {
                c cVar = (c) it2.next();
                if (cr3.a(cVar.d(), activity)) {
                    cVar.b(v39Var);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class c {
        public final Activity a;
        public final Executor b;
        public final m31 c;
        public v39 d;

        public c(Activity activity, Executor executor, m31 m31Var) {
            cr3.f(activity, "activity");
            cr3.f(executor, "executor");
            cr3.f(m31Var, "callback");
            this.a = activity;
            this.b = executor;
            this.c = m31Var;
        }

        public static final void c(c cVar, v39 v39Var) {
            cr3.f(cVar, "this$0");
            cr3.f(v39Var, "$newLayoutInfo");
            cVar.c.accept(v39Var);
        }

        public final void b(final v39 v39Var) {
            cr3.f(v39Var, "newLayoutInfo");
            this.d = v39Var;
            this.b.execute(new Runnable() { // from class: o.da7
                @Override // java.lang.Runnable
                public final void run() {
                    ca7.c.c(ca7.c.this, v39Var);
                }
            });
        }

        public final Activity d() {
            return this.a;
        }

        public final m31 e() {
            return this.c;
        }

        public final v39 f() {
            return this.d;
        }
    }

    public ca7(p92 p92Var) {
        this.a = p92Var;
        p92 p92Var2 = this.a;
        if (p92Var2 != null) {
            p92Var2.c(new b(this));
        }
    }

    @Override // o.j29
    public void a(Activity activity, Executor executor, m31 m31Var) {
        v39 v39Var;
        Object obj;
        cr3.f(activity, "activity");
        cr3.f(executor, "executor");
        cr3.f(m31Var, "callback");
        ReentrantLock reentrantLock = e;
        reentrantLock.lock();
        try {
            p92 g = g();
            if (g == null) {
                m31Var.accept(new v39(vu0.j()));
                return;
            }
            boolean i = i(activity);
            c cVar = new c(activity, executor, m31Var);
            h().add(cVar);
            if (!i) {
                g.a(activity);
            } else {
                Iterator it2 = h().iterator();
                while (true) {
                    v39Var = null;
                    if (it2.hasNext()) {
                        obj = it2.next();
                        if (cr3.a(activity, ((c) obj).d())) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                c cVar2 = (c) obj;
                if (cVar2 != null) {
                    v39Var = cVar2.f();
                }
                if (v39Var != null) {
                    cVar.b(v39Var);
                }
            }
            dd8 dd8Var = dd8.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // o.j29
    public void b(m31 m31Var) {
        cr3.f(m31Var, "callback");
        synchronized (e) {
            try {
                if (g() == null) {
                    return;
                }
                ArrayList<c> arrayList = new ArrayList();
                Iterator it2 = h().iterator();
                while (it2.hasNext()) {
                    c cVar = (c) it2.next();
                    if (cVar.e() == m31Var) {
                        cr3.e(cVar, "callbackWrapper");
                        arrayList.add(cVar);
                    }
                }
                h().removeAll(arrayList);
                for (c cVar2 : arrayList) {
                    f(cVar2.d());
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(Activity activity) {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.b;
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            for (c cVar : copyOnWriteArrayList) {
                if (cr3.a(cVar.d(), activity)) {
                    return;
                }
            }
        }
        p92 p92Var = this.a;
        if (p92Var != null) {
            p92Var.b(activity);
        }
    }

    public final p92 g() {
        return this.a;
    }

    public final CopyOnWriteArrayList h() {
        return this.b;
    }

    public final boolean i(Activity activity) {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.b;
        if ((copyOnWriteArrayList instanceof Collection) && copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (c cVar : copyOnWriteArrayList) {
            if (cr3.a(cVar.d(), activity)) {
                return true;
            }
        }
        return false;
    }
}
