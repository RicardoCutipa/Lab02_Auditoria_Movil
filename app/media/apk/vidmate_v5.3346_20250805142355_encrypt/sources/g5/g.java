package g5;

import j5.f;
import java.lang.ref.Reference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* compiled from: ConnectionPool.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: g  reason: collision with root package name */
    public static final ThreadPoolExecutor f1618g;

    /* renamed from: a  reason: collision with root package name */
    public final int f1619a;

    /* renamed from: b  reason: collision with root package name */
    public final long f1620b;

    /* renamed from: c  reason: collision with root package name */
    public final a f1621c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayDeque f1622d;
    public final s0.h e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1623f;

    /* compiled from: ConnectionPool.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j6;
            while (true) {
                g gVar = g.this;
                long nanoTime = System.nanoTime();
                synchronized (gVar) {
                    Iterator it = gVar.f1622d.iterator();
                    j5.c cVar = null;
                    long j7 = Long.MIN_VALUE;
                    int i6 = 0;
                    int i7 = 0;
                    while (it.hasNext()) {
                        j5.c cVar2 = (j5.c) it.next();
                        if (gVar.a(cVar2, nanoTime) > 0) {
                            i7++;
                        } else {
                            i6++;
                            long j8 = nanoTime - cVar2.f2116o;
                            if (j8 > j7) {
                                cVar = cVar2;
                                j7 = j8;
                            }
                        }
                    }
                    j6 = gVar.f1620b;
                    if (j7 < j6 && i6 <= gVar.f1619a) {
                        if (i6 > 0) {
                            j6 -= j7;
                        } else if (i7 <= 0) {
                            gVar.f1623f = false;
                            j6 = -1;
                        }
                    }
                    gVar.f1622d.remove(cVar);
                    h5.c.e(cVar.e);
                    j6 = 0;
                }
                if (j6 == -1) {
                    return;
                }
                if (j6 > 0) {
                    long j9 = j6 / 1000000;
                    long j10 = j6 - (1000000 * j9);
                    synchronized (g.this) {
                        try {
                            g.this.wait(j9, (int) j10);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = h5.c.f1847a;
        f1618g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new h5.d("OkHttp ConnectionPool", true));
    }

    public g() {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        this.f1621c = new a();
        this.f1622d = new ArrayDeque();
        this.e = new s0.h();
        this.f1619a = 5;
        this.f1620b = timeUnit.toNanos(5L);
    }

    public final int a(j5.c cVar, long j6) {
        ArrayList arrayList = cVar.f2115n;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i6);
            if (reference.get() != null) {
                i6++;
            } else {
                StringBuilder c6 = c.b.c("A connection to ");
                c6.append(cVar.f2105c.f1589a.f1534a);
                c6.append(" was leaked. Did you forget to close a response body?");
                n5.e.f3243a.m(((f.a) reference).f2140a, c6.toString());
                arrayList.remove(i6);
                cVar.f2112k = true;
                if (arrayList.isEmpty()) {
                    cVar.f2116o = j6 - this.f1620b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
