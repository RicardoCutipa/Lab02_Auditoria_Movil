package o;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import o.oe7;
/* loaded from: classes2.dex */
public abstract class vb6 {
    public final a a;
    public volatile Object b;

    /* loaded from: classes2.dex */
    public static abstract class a {

        /* renamed from: o.vb6$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0569a extends a {
            public final zo7 a = zo7.c();

            @Override // o.vb6.a
            public long b() {
                return this.a.d(TimeUnit.MICROSECONDS);
            }

            @Override // o.vb6.a
            public void c(long j) {
                if (j > 0) {
                    cd8.a(j, TimeUnit.MICROSECONDS);
                }
            }
        }

        public static final a a() {
            return new C0569a();
        }

        public abstract long b();

        public abstract void c(long j);
    }

    public vb6(a aVar) {
        this.a = (a) y16.c(aVar);
    }

    public static void b(int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        y16.b(z, "Requested permits (%s) must be positive", i);
    }

    public static vb6 c(double d) {
        return d(a.a(), d);
    }

    public static vb6 d(a aVar, double d) {
        oe7.b bVar = new oe7.b(aVar, 1.0d);
        bVar.l(d);
        return bVar;
    }

    public double a(int i) {
        long i2 = i(i);
        this.a.c(i2);
        return (i2 * 1.0d) / TimeUnit.SECONDS.toMicros(1L);
    }

    public abstract double e();

    public abstract void f(double d, long j);

    public final double g() {
        double e;
        synchronized (h()) {
            e = e();
        }
        return e;
    }

    public final Object h() {
        Object obj = this.b;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.b;
                    if (obj == null) {
                        obj = new Object();
                        this.b = obj;
                    }
                } finally {
                }
            }
        }
        return obj;
    }

    public final long i(int i) {
        long j;
        b(i);
        synchronized (h()) {
            j = j(i, this.a.b());
        }
        return j;
    }

    public final long j(int i, long j) {
        return Math.max(k(i, j) - j, 0L);
    }

    public abstract long k(int i, long j);

    public final void l(double d) {
        boolean z;
        if (d > 0.0d && !Double.isNaN(d)) {
            z = true;
        } else {
            z = false;
        }
        y16.a(z, "rate must be positive");
        synchronized (h()) {
            f(d, this.a.b());
        }
    }

    public String toString() {
        return String.format(Locale.ROOT, "RateLimiter[stableRate=%3.1fqps]", Double.valueOf(g()));
    }
}
