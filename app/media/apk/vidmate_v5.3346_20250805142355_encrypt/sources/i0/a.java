package i0;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: AbstractFuture.java */
/* loaded from: classes.dex */
public abstract class a<V> implements t1.a<V> {

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f1865d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(a.class.getName());

    /* renamed from: f  reason: collision with root package name */
    public static final AbstractC0027a f1866f;

    /* renamed from: g  reason: collision with root package name */
    public static final Object f1867g;

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f1868a;

    /* renamed from: b  reason: collision with root package name */
    public volatile d f1869b;

    /* renamed from: c  reason: collision with root package name */
    public volatile h f1870c;

    /* compiled from: AbstractFuture.java */
    /* renamed from: i0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0027a {
        public abstract boolean a(a<?> aVar, d dVar, d dVar2);

        public abstract boolean b(a<?> aVar, Object obj, Object obj2);

        public abstract boolean c(a<?> aVar, h hVar, h hVar2);

        public abstract void d(h hVar, h hVar2);

        public abstract void e(h hVar, Thread thread);
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: c  reason: collision with root package name */
        public static final b f1871c;

        /* renamed from: d  reason: collision with root package name */
        public static final b f1872d;

        /* renamed from: a  reason: collision with root package name */
        public final boolean f1873a;

        /* renamed from: b  reason: collision with root package name */
        public final Throwable f1874b;

        static {
            if (a.f1865d) {
                f1872d = null;
                f1871c = null;
                return;
            }
            f1872d = new b(null, false);
            f1871c = new b(null, true);
        }

        public b(Throwable th, boolean z5) {
            this.f1873a = z5;
            this.f1874b = th;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: b  reason: collision with root package name */
        public static final c f1875b = new c(new C0028a());

        /* renamed from: a  reason: collision with root package name */
        public final Throwable f1876a;

        /* compiled from: AbstractFuture.java */
        /* renamed from: i0.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0028a extends Throwable {
            public C0028a() {
                super("Failure occurred while trying to finish a future.");
            }

            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public c(Throwable th) {
            boolean z5 = a.f1865d;
            th.getClass();
            this.f1876a = th;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: d  reason: collision with root package name */
        public static final d f1877d = new d(null, null);

        /* renamed from: a  reason: collision with root package name */
        public final Runnable f1878a;

        /* renamed from: b  reason: collision with root package name */
        public final Executor f1879b;

        /* renamed from: c  reason: collision with root package name */
        public d f1880c;

        public d(Runnable runnable, Executor executor) {
            this.f1878a = runnable;
            this.f1879b = executor;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class e extends AbstractC0027a {

        /* renamed from: a  reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<h, Thread> f1881a;

        /* renamed from: b  reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<h, h> f1882b;

        /* renamed from: c  reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, h> f1883c;

        /* renamed from: d  reason: collision with root package name */
        public final AtomicReferenceFieldUpdater<a, d> f1884d;
        public final AtomicReferenceFieldUpdater<a, Object> e;

        public e(AtomicReferenceFieldUpdater<h, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<h, h> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, h> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, d> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            this.f1881a = atomicReferenceFieldUpdater;
            this.f1882b = atomicReferenceFieldUpdater2;
            this.f1883c = atomicReferenceFieldUpdater3;
            this.f1884d = atomicReferenceFieldUpdater4;
            this.e = atomicReferenceFieldUpdater5;
        }

        @Override // i0.a.AbstractC0027a
        public final boolean a(a<?> aVar, d dVar, d dVar2) {
            AtomicReferenceFieldUpdater<a, d> atomicReferenceFieldUpdater = this.f1884d;
            while (!atomicReferenceFieldUpdater.compareAndSet(aVar, dVar, dVar2)) {
                if (atomicReferenceFieldUpdater.get(aVar) != dVar) {
                    return false;
                }
            }
            return true;
        }

        @Override // i0.a.AbstractC0027a
        public final boolean b(a<?> aVar, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater = this.e;
            while (!atomicReferenceFieldUpdater.compareAndSet(aVar, obj, obj2)) {
                if (atomicReferenceFieldUpdater.get(aVar) != obj) {
                    return false;
                }
            }
            return true;
        }

        @Override // i0.a.AbstractC0027a
        public final boolean c(a<?> aVar, h hVar, h hVar2) {
            AtomicReferenceFieldUpdater<a, h> atomicReferenceFieldUpdater = this.f1883c;
            while (!atomicReferenceFieldUpdater.compareAndSet(aVar, hVar, hVar2)) {
                if (atomicReferenceFieldUpdater.get(aVar) != hVar) {
                    return false;
                }
            }
            return true;
        }

        @Override // i0.a.AbstractC0027a
        public final void d(h hVar, h hVar2) {
            this.f1882b.lazySet(hVar, hVar2);
        }

        @Override // i0.a.AbstractC0027a
        public final void e(h hVar, Thread thread) {
            this.f1881a.lazySet(hVar, thread);
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class f<V> implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final a<V> f1885a;

        /* renamed from: b  reason: collision with root package name */
        public final t1.a<? extends V> f1886b;

        public f(a<V> aVar, t1.a<? extends V> aVar2) {
            this.f1885a = aVar;
            this.f1886b = aVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f1885a.f1868a != this) {
                return;
            }
            if (a.f1866f.b(this.f1885a, this, a.f(this.f1886b))) {
                a.c(this.f1885a);
            }
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class g extends AbstractC0027a {
        @Override // i0.a.AbstractC0027a
        public final boolean a(a<?> aVar, d dVar, d dVar2) {
            synchronized (aVar) {
                if (aVar.f1869b == dVar) {
                    aVar.f1869b = dVar2;
                    return true;
                }
                return false;
            }
        }

        @Override // i0.a.AbstractC0027a
        public final boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                if (aVar.f1868a == obj) {
                    aVar.f1868a = obj2;
                    return true;
                }
                return false;
            }
        }

        @Override // i0.a.AbstractC0027a
        public final boolean c(a<?> aVar, h hVar, h hVar2) {
            synchronized (aVar) {
                if (aVar.f1870c == hVar) {
                    aVar.f1870c = hVar2;
                    return true;
                }
                return false;
            }
        }

        @Override // i0.a.AbstractC0027a
        public final void d(h hVar, h hVar2) {
            hVar.f1889b = hVar2;
        }

        @Override // i0.a.AbstractC0027a
        public final void e(h hVar, Thread thread) {
            hVar.f1888a = thread;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class h {

        /* renamed from: c  reason: collision with root package name */
        public static final h f1887c = new h(0);

        /* renamed from: a  reason: collision with root package name */
        public volatile Thread f1888a;

        /* renamed from: b  reason: collision with root package name */
        public volatile h f1889b;

        public h(int i6) {
        }

        public h() {
            a.f1866f.e(this, Thread.currentThread());
        }
    }

    static {
        AbstractC0027a gVar;
        try {
            gVar = new e(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            gVar = new g();
        }
        f1866f = gVar;
        if (th != null) {
            e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f1867g = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [i0.a$a] */
    /* JADX WARN: Type inference failed for: r5v0, types: [i0.a<?>] */
    /* JADX WARN: Type inference failed for: r5v1, types: [i0.a] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v7, types: [i0.a<V>, i0.a] */
    public static void c(a<?> aVar) {
        d dVar;
        d dVar2;
        d dVar3 = null;
        while (true) {
            h hVar = ((a) aVar).f1870c;
            if (f1866f.c((a) aVar, hVar, h.f1887c)) {
                while (hVar != null) {
                    Thread thread = hVar.f1888a;
                    if (thread != null) {
                        hVar.f1888a = null;
                        LockSupport.unpark(thread);
                    }
                    hVar = hVar.f1889b;
                }
                do {
                    dVar = ((a) aVar).f1869b;
                } while (!f1866f.a((a) aVar, dVar, d.f1877d));
                while (true) {
                    dVar2 = dVar3;
                    dVar3 = dVar;
                    if (dVar3 == null) {
                        break;
                    }
                    dVar = dVar3.f1880c;
                    dVar3.f1880c = dVar2;
                }
                while (dVar2 != null) {
                    dVar3 = dVar2.f1880c;
                    Runnable runnable = dVar2.f1878a;
                    if (runnable instanceof f) {
                        f fVar = (f) runnable;
                        aVar = fVar.f1885a;
                        if (aVar.f1868a == fVar) {
                            if (f1866f.b(aVar, fVar, f(fVar.f1886b))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        d(runnable, dVar2.f1879b);
                    }
                    dVar2 = dVar3;
                }
                return;
            }
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e6) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e6);
        }
    }

    public static Object e(Object obj) {
        if (!(obj instanceof b)) {
            if (!(obj instanceof c)) {
                if (obj == f1867g) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((c) obj).f1876a);
        }
        Throwable th = ((b) obj).f1874b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(th);
        throw cancellationException;
    }

    public static Object f(t1.a<?> aVar) {
        Object obj;
        if (aVar instanceof a) {
            Object obj2 = ((a) aVar).f1868a;
            if (obj2 instanceof b) {
                b bVar = (b) obj2;
                if (bVar.f1873a) {
                    if (bVar.f1874b != null) {
                        return new b(bVar.f1874b, false);
                    }
                    return b.f1872d;
                }
                return obj2;
            }
            return obj2;
        }
        boolean z5 = ((a) aVar).f1868a instanceof b;
        if ((!f1865d) & z5) {
            return b.f1872d;
        }
        boolean z6 = false;
        while (true) {
            try {
                try {
                    obj = ((a) aVar).get();
                    break;
                } catch (InterruptedException unused) {
                    z6 = true;
                } catch (Throwable th) {
                    if (z6) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException e6) {
                if (!z5) {
                    return new c(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + aVar, e6));
                }
                return new b(e6, false);
            } catch (ExecutionException e7) {
                return new c(e7.getCause());
            } catch (Throwable th2) {
                return new c(th2);
            }
        }
        if (z6) {
            Thread.currentThread().interrupt();
        }
        if (obj == null) {
            return f1867g;
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        V v5;
        String valueOf;
        boolean z5 = false;
        while (true) {
            try {
                try {
                    v5 = get();
                    break;
                } catch (InterruptedException unused) {
                    z5 = true;
                } catch (Throwable th) {
                    if (z5) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e6) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e6.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e7) {
                sb.append("FAILURE, cause=[");
                sb.append(e7.getCause());
                sb.append("]");
                return;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (v5 == this) {
            valueOf = "this future";
        } else {
            valueOf = String.valueOf(v5);
        }
        sb.append(valueOf);
        sb.append("]");
    }

    public final void b(Runnable runnable, Executor executor) {
        executor.getClass();
        d dVar = this.f1869b;
        if (dVar != d.f1877d) {
            d dVar2 = new d(runnable, executor);
            do {
                dVar2.f1880c = dVar;
                if (f1866f.a(this, dVar, dVar2)) {
                    return;
                }
                dVar = this.f1869b;
            } while (dVar != d.f1877d);
            d(runnable, executor);
        }
        d(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        boolean z6;
        b bVar;
        boolean z7;
        Object obj = this.f1868a;
        if (obj == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!(z6 | (obj instanceof f))) {
            return false;
        }
        if (f1865d) {
            bVar = new b(new CancellationException("Future.cancel() was called."), z5);
        } else if (z5) {
            bVar = b.f1871c;
        } else {
            bVar = b.f1872d;
        }
        boolean z8 = false;
        a<V> aVar = this;
        while (true) {
            if (f1866f.b(aVar, obj, bVar)) {
                c(aVar);
                if (!(obj instanceof f)) {
                    break;
                }
                t1.a<? extends V> aVar2 = ((f) obj).f1886b;
                if (aVar2 instanceof a) {
                    aVar = (a) aVar2;
                    obj = aVar.f1868a;
                    if (obj == null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (!z7 && !(obj instanceof f)) {
                        break;
                    }
                    z8 = true;
                } else {
                    ((a) aVar2).cancel(z5);
                    break;
                }
            } else {
                obj = aVar.f1868a;
                if (!(obj instanceof f)) {
                    return z8;
                }
            }
        }
        return true;
    }

    public final String g() {
        String valueOf;
        Object obj = this.f1868a;
        if (obj instanceof f) {
            StringBuilder c6 = c.b.c("setFuture=[");
            t1.a<? extends V> aVar = ((f) obj).f1886b;
            if (aVar == this) {
                valueOf = "this future";
            } else {
                valueOf = String.valueOf(aVar);
            }
            return k3.e.f(c6, valueOf, "]");
        } else if (this instanceof ScheduledFuture) {
            StringBuilder c7 = c.b.c("remaining delay=[");
            c7.append(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS));
            c7.append(" ms]");
            return c7.toString();
        } else {
            return null;
        }
    }

    @Override // java.util.concurrent.Future
    public final V get(long j6, TimeUnit timeUnit) {
        Locale locale;
        long nanos = timeUnit.toNanos(j6);
        if (!Thread.interrupted()) {
            Object obj = this.f1868a;
            if ((obj != null) & (!(obj instanceof f))) {
                return (V) e(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                h hVar = this.f1870c;
                if (hVar != h.f1887c) {
                    h hVar2 = new h();
                    do {
                        AbstractC0027a abstractC0027a = f1866f;
                        abstractC0027a.d(hVar2, hVar);
                        if (abstractC0027a.c(this, hVar, hVar2)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f1868a;
                                    if ((obj2 != null) & (!(obj2 instanceof f))) {
                                        return (V) e(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    h(hVar2);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            h(hVar2);
                        } else {
                            hVar = this.f1870c;
                        }
                    } while (hVar != h.f1887c);
                    return (V) e(this.f1868a);
                }
                return (V) e(this.f1868a);
            }
            while (nanos > 0) {
                Object obj3 = this.f1868a;
                if ((obj3 != null) & (!(obj3 instanceof f))) {
                    return (V) e(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String aVar = toString();
            String lowerCase = timeUnit.toString().toLowerCase(Locale.ROOT);
            String str = "Waited " + j6 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String e6 = k3.e.e(str, " (plus ");
                long j7 = -nanos;
                long convert = timeUnit.convert(j7, TimeUnit.NANOSECONDS);
                long nanos2 = j7 - timeUnit.toNanos(convert);
                int i6 = (convert > 0L ? 1 : (convert == 0L ? 0 : -1));
                boolean z5 = i6 == 0 || nanos2 > 1000;
                if (i6 > 0) {
                    String str2 = e6 + convert + " " + lowerCase;
                    if (z5) {
                        str2 = k3.e.e(str2, ",");
                    }
                    e6 = k3.e.e(str2, " ");
                }
                if (z5) {
                    e6 = e6 + nanos2 + " nanoseconds ";
                }
                str = k3.e.e(e6, "delay)");
            }
            if (isDone()) {
                throw new TimeoutException(k3.e.e(str, " but future completed as timeout expired"));
            }
            throw new TimeoutException(c.b.b(str, " for ", aVar));
        }
        throw new InterruptedException();
    }

    public final void h(h hVar) {
        hVar.f1888a = null;
        while (true) {
            h hVar2 = this.f1870c;
            if (hVar2 == h.f1887c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f1889b;
                if (hVar2.f1888a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f1889b = hVar4;
                    if (hVar3.f1888a == null) {
                        break;
                    }
                } else if (!f1866f.c(this, hVar2, hVar4)) {
                    break;
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f1868a instanceof b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        boolean z5;
        Object obj = this.f1868a;
        if (obj != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        return (!(obj instanceof f)) & z5;
    }

    public final String toString() {
        String sb;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f1868a instanceof b) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                sb = g();
            } catch (RuntimeException e6) {
                StringBuilder c6 = c.b.c("Exception thrown from implementation: ");
                c6.append(e6.getClass());
                sb = c6.toString();
            }
            if (sb != null && !sb.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(sb);
                sb2.append("]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final V get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f1868a;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return (V) e(obj2);
            }
            h hVar = this.f1870c;
            if (hVar != h.f1887c) {
                h hVar2 = new h();
                do {
                    AbstractC0027a abstractC0027a = f1866f;
                    abstractC0027a.d(hVar2, hVar);
                    if (abstractC0027a.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f1868a;
                            } else {
                                h(hVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return (V) e(obj);
                    }
                    hVar = this.f1870c;
                } while (hVar != h.f1887c);
                return (V) e(this.f1868a);
            }
            return (V) e(this.f1868a);
        }
        throw new InterruptedException();
    }
}
