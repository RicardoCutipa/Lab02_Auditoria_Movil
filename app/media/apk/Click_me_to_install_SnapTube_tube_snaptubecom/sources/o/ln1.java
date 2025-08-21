package o;

import androidx.core.app.NotificationCompat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o.oc6;
/* loaded from: classes5.dex */
public final class ln1 {
    public Runnable c;
    public ExecutorService d;
    public int a = 64;
    public int b = 5;
    public final ArrayDeque e = new ArrayDeque();
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();

    public final void a(oc6.a aVar) {
        oc6.a d;
        cr3.f(aVar, NotificationCompat.CATEGORY_CALL);
        synchronized (this) {
            try {
                this.e.add(aVar);
                if (!aVar.b().n() && (d = d(aVar.d())) != null) {
                    aVar.e(d);
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        k();
    }

    public final synchronized void b(oc6 oc6Var) {
        cr3.f(oc6Var, NotificationCompat.CATEGORY_CALL);
        this.g.add(oc6Var);
    }

    public final synchronized ExecutorService c() {
        ExecutorService executorService;
        try {
            if (this.d == null) {
                this.d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), si8.N(cr3.o(si8.i, " Dispatcher"), false));
            }
            executorService = this.d;
            cr3.c(executorService);
        } catch (Throwable th) {
            throw th;
        }
        return executorService;
    }

    public final oc6.a d(String str) {
        Iterator it2 = this.f.iterator();
        while (it2.hasNext()) {
            oc6.a aVar = (oc6.a) it2.next();
            if (cr3.a(aVar.d(), str)) {
                return aVar;
            }
        }
        Iterator it3 = this.e.iterator();
        while (it3.hasNext()) {
            oc6.a aVar2 = (oc6.a) it3.next();
            if (cr3.a(aVar2.d(), str)) {
                return aVar2;
            }
        }
        return null;
    }

    public final void e(Deque deque, Object obj) {
        Runnable h;
        synchronized (this) {
            if (deque.remove(obj)) {
                h = h();
                dd8 dd8Var = dd8.a;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (!k() && h != null) {
            h.run();
        }
    }

    public final void f(oc6.a aVar) {
        cr3.f(aVar, NotificationCompat.CATEGORY_CALL);
        aVar.c().decrementAndGet();
        e(this.f, aVar);
    }

    public final void g(oc6 oc6Var) {
        cr3.f(oc6Var, NotificationCompat.CATEGORY_CALL);
        e(this.g, oc6Var);
    }

    public final synchronized Runnable h() {
        return this.c;
    }

    public final synchronized int i() {
        return this.a;
    }

    public final synchronized int j() {
        return this.b;
    }

    public final boolean k() {
        int i;
        boolean z;
        if (si8.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it2 = this.e.iterator();
                cr3.e(it2, "readyAsyncCalls.iterator()");
                while (it2.hasNext()) {
                    oc6.a aVar = (oc6.a) it2.next();
                    if (this.f.size() >= i()) {
                        break;
                    } else if (aVar.c().get() < j()) {
                        it2.remove();
                        aVar.c().incrementAndGet();
                        cr3.e(aVar, "asyncCall");
                        arrayList.add(aVar);
                        this.f.add(aVar);
                    }
                }
                if (l() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((oc6.a) arrayList.get(i)).a(c());
        }
        return z;
    }

    public final synchronized int l() {
        return this.f.size() + this.g.size();
    }

    public final synchronized void m(Runnable runnable) {
        this.c = runnable;
    }

    public final void n(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.a = i;
                dd8 dd8Var = dd8.a;
            }
            k();
            return;
        }
        throw new IllegalArgumentException(cr3.o("max < 1: ", Integer.valueOf(i)).toString());
    }
}
