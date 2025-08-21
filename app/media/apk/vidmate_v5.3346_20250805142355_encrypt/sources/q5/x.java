package q5;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
/* compiled from: Timeout.java */
/* loaded from: classes.dex */
public class x {

    /* renamed from: d  reason: collision with root package name */
    public static final a f4177d = new a();

    /* renamed from: a  reason: collision with root package name */
    public boolean f4178a;

    /* renamed from: b  reason: collision with root package name */
    public long f4179b;

    /* renamed from: c  reason: collision with root package name */
    public long f4180c;

    /* compiled from: Timeout.java */
    /* loaded from: classes.dex */
    public class a extends x {
        @Override // q5.x
        public final x d(long j6) {
            return this;
        }

        @Override // q5.x
        public final void f() {
        }

        @Override // q5.x
        public final x g(long j6, TimeUnit timeUnit) {
            return this;
        }
    }

    public x a() {
        this.f4178a = false;
        return this;
    }

    public x b() {
        this.f4180c = 0L;
        return this;
    }

    public long c() {
        if (this.f4178a) {
            return this.f4179b;
        }
        throw new IllegalStateException("No deadline");
    }

    public x d(long j6) {
        this.f4178a = true;
        this.f4179b = j6;
        return this;
    }

    public boolean e() {
        return this.f4178a;
    }

    public void f() {
        if (!Thread.interrupted()) {
            if (this.f4178a && this.f4179b - System.nanoTime() <= 0) {
                throw new InterruptedIOException("deadline reached");
            }
            return;
        }
        Thread.currentThread().interrupt();
        throw new InterruptedIOException("interrupted");
    }

    public x g(long j6, TimeUnit timeUnit) {
        if (j6 >= 0) {
            if (timeUnit != null) {
                this.f4180c = timeUnit.toNanos(j6);
                return this;
            }
            throw new IllegalArgumentException("unit == null");
        }
        throw new IllegalArgumentException(k3.e.d("timeout < 0: ", j6));
    }
}
