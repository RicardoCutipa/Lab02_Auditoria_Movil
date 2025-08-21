package o;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
/* loaded from: classes5.dex */
public final class ty7 {
    public final yy7 a;
    public final String b;
    public boolean c;
    public ix7 d;
    public final List e;
    public boolean f;

    public ty7(yy7 yy7Var, String str) {
        cr3.f(yy7Var, "taskRunner");
        cr3.f(str, "name");
        this.a = yy7Var;
        this.b = str;
        this.e = new ArrayList();
    }

    public static /* synthetic */ void j(ty7 ty7Var, ix7 ix7Var, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        ty7Var.i(ix7Var, j);
    }

    public final void a() {
        if (si8.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this.a) {
            try {
                if (b()) {
                    h().h(this);
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        ix7 ix7Var = this.d;
        if (ix7Var != null) {
            cr3.c(ix7Var);
            if (ix7Var.a()) {
                this.f = true;
            }
        }
        int size = this.e.size() - 1;
        boolean z = false;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (((ix7) this.e.get(size)).a()) {
                    ix7 ix7Var2 = (ix7) this.e.get(size);
                    if (yy7.h.a().isLoggable(Level.FINE)) {
                        xx7.a(ix7Var2, this, "canceled");
                    }
                    this.e.remove(size);
                    z = true;
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        return z;
    }

    public final ix7 c() {
        return this.d;
    }

    public final boolean d() {
        return this.f;
    }

    public final List e() {
        return this.e;
    }

    public final String f() {
        return this.b;
    }

    public final boolean g() {
        return this.c;
    }

    public final yy7 h() {
        return this.a;
    }

    public final void i(ix7 ix7Var, long j) {
        cr3.f(ix7Var, "task");
        synchronized (this.a) {
            if (g()) {
                if (ix7Var.a()) {
                    if (yy7.h.a().isLoggable(Level.FINE)) {
                        xx7.a(ix7Var, this, "schedule canceled (queue is shutdown)");
                    }
                    return;
                }
                if (yy7.h.a().isLoggable(Level.FINE)) {
                    xx7.a(ix7Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
            if (k(ix7Var, j, false)) {
                h().h(this);
            }
            dd8 dd8Var = dd8.a;
        }
    }

    public final boolean k(ix7 ix7Var, long j, boolean z) {
        String o2;
        cr3.f(ix7Var, "task");
        ix7Var.e(this);
        long nanoTime = this.a.g().nanoTime();
        long j2 = nanoTime + j;
        int indexOf = this.e.indexOf(ix7Var);
        if (indexOf != -1) {
            if (ix7Var.c() <= j2) {
                if (yy7.h.a().isLoggable(Level.FINE)) {
                    xx7.a(ix7Var, this, "already scheduled");
                }
                return false;
            }
            this.e.remove(indexOf);
        }
        ix7Var.g(j2);
        if (yy7.h.a().isLoggable(Level.FINE)) {
            if (z) {
                o2 = cr3.o("run again after ", xx7.b(j2 - nanoTime));
            } else {
                o2 = cr3.o("scheduled after ", xx7.b(j2 - nanoTime));
            }
            xx7.a(ix7Var, this, o2);
        }
        Iterator it2 = this.e.iterator();
        int i = 0;
        while (true) {
            if (it2.hasNext()) {
                if (((ix7) it2.next()).c() - nanoTime > j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            i = this.e.size();
        }
        this.e.add(i, ix7Var);
        if (i != 0) {
            return false;
        }
        return true;
    }

    public final void l(ix7 ix7Var) {
        this.d = ix7Var;
    }

    public final void m(boolean z) {
        this.f = z;
    }

    public final void n(boolean z) {
        this.c = z;
    }

    public final void o() {
        if (si8.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this.a) {
            try {
                n(true);
                if (b()) {
                    h().h(this);
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return this.b;
    }
}
