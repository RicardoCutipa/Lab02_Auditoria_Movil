package androidx.work;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import o.cr3;
import o.dd8;
import o.i44;
import o.it3;
import o.j57;
import o.vu2;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public final class JobListenableFuture implements i44 {
    public final it3 a;
    public final j57 b;

    public JobListenableFuture(it3 it3Var, j57 j57Var) {
        cr3.f(it3Var, "job");
        cr3.f(j57Var, "underlying");
        this.a = it3Var;
        this.b = j57Var;
        it3Var.g0(new vu2() { // from class: androidx.work.JobListenableFuture.1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Throwable th) {
                if (th == null) {
                    if (!JobListenableFuture.this.b.isDone()) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                } else if (th instanceof CancellationException) {
                    JobListenableFuture.this.b.cancel(true);
                } else {
                    j57 j57Var2 = JobListenableFuture.this.b;
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    j57Var2.q(th);
                }
            }
        });
    }

    @Override // o.i44
    public void a(Runnable runnable, Executor executor) {
        this.b.a(runnable, executor);
    }

    public final void c(Object obj) {
        this.b.p(obj);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.b.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.b.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.b.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.b.get(j, timeUnit);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ JobListenableFuture(o.it3 r1, o.j57 r2, int r3, o.nf1 r4) {
        /*
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto Ld
            o.j57 r2 = o.j57.t()
            java.lang.String r3 = "create()"
            o.cr3.e(r2, r3)
        Ld:
            r0.<init>(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.JobListenableFuture.<init>(o.it3, o.j57, int, o.nf1):void");
    }
}
