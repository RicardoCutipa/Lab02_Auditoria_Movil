package o;

import androidx.core.app.NotificationCompat;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import o.oc6;
import okhttp3.internal.connection.RealConnection;
/* loaded from: classes5.dex */
public final class pc6 {
    public static final a f = new a(null);
    public final int a;
    public final long b;
    public final ty7 c;
    public final b d;
    public final ConcurrentLinkedQueue e;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends ix7 {
        public b(String str) {
            super(str, false, 2, null);
        }

        @Override // o.ix7
        public long f() {
            return pc6.this.b(System.nanoTime());
        }
    }

    public pc6(yy7 yy7Var, int i, long j, TimeUnit timeUnit) {
        cr3.f(yy7Var, "taskRunner");
        cr3.f(timeUnit, "timeUnit");
        this.a = i;
        this.b = timeUnit.toNanos(j);
        this.c = yy7Var.i();
        this.d = new b(cr3.o(si8.i, " ConnectionPool"));
        this.e = new ConcurrentLinkedQueue();
        if (j > 0) {
            return;
        }
        throw new IllegalArgumentException(cr3.o("keepAliveDuration <= 0: ", Long.valueOf(j)).toString());
    }

    public final boolean a(rd rdVar, oc6 oc6Var, List list, boolean z) {
        cr3.f(rdVar, "address");
        cr3.f(oc6Var, NotificationCompat.CATEGORY_CALL);
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            RealConnection realConnection = (RealConnection) it2.next();
            cr3.e(realConnection, "connection");
            synchronized (realConnection) {
                if (z) {
                    try {
                        if (!realConnection.u()) {
                            dd8 dd8Var = dd8.a;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (realConnection.s(rdVar, list)) {
                    oc6Var.c(realConnection);
                    return true;
                }
                dd8 dd8Var2 = dd8.a;
            }
        }
        return false;
    }

    public final long b(long j) {
        Iterator it2 = this.e.iterator();
        int i = 0;
        long j2 = Long.MIN_VALUE;
        RealConnection realConnection = null;
        int i2 = 0;
        while (it2.hasNext()) {
            RealConnection realConnection2 = (RealConnection) it2.next();
            cr3.e(realConnection2, "connection");
            synchronized (realConnection2) {
                if (d(realConnection2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long o2 = j - realConnection2.o();
                    if (o2 > j2) {
                        realConnection = realConnection2;
                        j2 = o2;
                    }
                    dd8 dd8Var = dd8.a;
                }
            }
        }
        long j3 = this.b;
        if (j2 < j3 && i <= this.a) {
            if (i > 0) {
                return j3 - j2;
            }
            if (i2 > 0) {
                return j3;
            }
            return -1L;
        }
        cr3.c(realConnection);
        synchronized (realConnection) {
            if (!realConnection.n().isEmpty()) {
                return 0L;
            }
            if (realConnection.o() + j2 != j) {
                return 0L;
            }
            realConnection.C(true);
            this.e.remove(realConnection);
            si8.n(realConnection.socket());
            if (this.e.isEmpty()) {
                this.c.a();
            }
            return 0L;
        }
    }

    public final boolean c(RealConnection realConnection) {
        cr3.f(realConnection, "connection");
        if (si8.h && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + realConnection);
        } else if (!realConnection.p() && this.a != 0) {
            ty7.j(this.c, this.d, 0L, 2, null);
            return false;
        } else {
            realConnection.C(true);
            this.e.remove(realConnection);
            if (this.e.isEmpty()) {
                this.c.a();
            }
            return true;
        }
    }

    public final int d(RealConnection realConnection, long j) {
        if (si8.h && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + realConnection);
        }
        List n = realConnection.n();
        int i = 0;
        while (i < n.size()) {
            Reference reference = (Reference) n.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                cr5.a.g().m("A connection to " + realConnection.z().a().l() + " was leaked. Did you forget to close a response body?", ((oc6.b) reference).a());
                n.remove(i);
                realConnection.C(true);
                if (n.isEmpty()) {
                    realConnection.B(j - this.b);
                    return 0;
                }
            }
        }
        return n.size();
    }

    public final void e(RealConnection realConnection) {
        cr3.f(realConnection, "connection");
        if (si8.h && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + realConnection);
        }
        this.e.add(realConnection);
        ty7.j(this.c, this.d, 0L, 2, null);
    }
}
