package o;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
public class l38 {
    public static final b d = new b(null);
    public static final l38 e = new a();
    public boolean a;
    public long b;
    public long c;

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    public l38 a() {
        this.a = false;
        return this;
    }

    public l38 b() {
        this.c = 0L;
        return this;
    }

    public long c() {
        if (this.a) {
            return this.b;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public l38 d(long j) {
        this.a = true;
        this.b = j;
        return this;
    }

    public boolean e() {
        return this.a;
    }

    public void f() {
        if (!Thread.currentThread().isInterrupted()) {
            if (this.a && this.b - System.nanoTime() <= 0) {
                throw new InterruptedIOException("deadline reached");
            }
            return;
        }
        throw new InterruptedIOException("interrupted");
    }

    public l38 g(long j, TimeUnit timeUnit) {
        boolean z;
        cr3.f(timeUnit, "unit");
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.c = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException(cr3.o("timeout < 0: ", Long.valueOf(j)).toString());
    }

    public long h() {
        return this.c;
    }

    /* loaded from: classes5.dex */
    public static final class a extends l38 {
        @Override // o.l38
        public l38 g(long j, TimeUnit timeUnit) {
            cr3.f(timeUnit, "unit");
            return this;
        }

        @Override // o.l38
        public void f() {
        }

        @Override // o.l38
        public l38 d(long j) {
            return this;
        }
    }
}
