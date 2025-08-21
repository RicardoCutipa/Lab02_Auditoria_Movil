package u2;

import j2.h0;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import s1.h;
import s1.k;
import s1.u;
/* compiled from: ConfigCacheClient.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: d  reason: collision with root package name */
    public static final HashMap f4509d = new HashMap();
    public static final b e = b.f4508a;

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f4510a;

    /* renamed from: b  reason: collision with root package name */
    public final f f4511b;

    /* renamed from: c  reason: collision with root package name */
    public u f4512c = null;

    /* compiled from: ConfigCacheClient.java */
    /* loaded from: classes.dex */
    public static class a<TResult> implements s1.e<TResult>, s1.d, s1.b {

        /* renamed from: a  reason: collision with root package name */
        public final CountDownLatch f4513a = new CountDownLatch(1);

        @Override // s1.b
        public final void b() {
            this.f4513a.countDown();
        }

        @Override // s1.d
        public final void c(Exception exc) {
            this.f4513a.countDown();
        }

        @Override // s1.e
        public final void d(TResult tresult) {
            this.f4513a.countDown();
        }
    }

    public c(ExecutorService executorService, f fVar) {
        this.f4510a = executorService;
        this.f4511b = fVar;
    }

    public static Object a(h hVar, TimeUnit timeUnit) {
        a aVar = new a();
        Executor executor = e;
        hVar.e(executor, aVar);
        hVar.d(executor, aVar);
        hVar.a(executor, aVar);
        if (aVar.f4513a.await(5L, timeUnit)) {
            if (hVar.n()) {
                return hVar.j();
            }
            throw new ExecutionException(hVar.i());
        }
        throw new TimeoutException("Task await timed out.");
    }

    public final synchronized h<d> b() {
        u uVar = this.f4512c;
        if (uVar == null || (uVar.m() && !this.f4512c.n())) {
            ExecutorService executorService = this.f4510a;
            f fVar = this.f4511b;
            fVar.getClass();
            this.f4512c = k.c(executorService, new h0(3, fVar));
        }
        return this.f4512c;
    }
}
