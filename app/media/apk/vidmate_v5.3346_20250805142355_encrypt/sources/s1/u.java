package s1;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.android.gms:play-services-tasks@@17.0.2 */
/* loaded from: classes.dex */
public final class u<TResult> extends h<TResult> {

    /* renamed from: a  reason: collision with root package name */
    public final Object f4394a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final s<TResult> f4395b = new s<>();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    public boolean f4396c;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f4397d;
    @GuardedBy("mLock")
    public TResult e;
    @GuardedBy("mLock")

    /* renamed from: f  reason: collision with root package name */
    public Exception f4398f;

    @Override // s1.h
    public final void a(Executor executor, b bVar) {
        this.f4395b.b(new n(executor, bVar));
        t();
    }

    @Override // s1.h
    public final void b(f3.d dVar) {
        c(j.f4361a, dVar);
    }

    @Override // s1.h
    public final void c(Executor executor, c cVar) {
        this.f4395b.b(new o(executor, cVar));
        t();
    }

    @Override // s1.h
    public final u d(Executor executor, d dVar) {
        this.f4395b.b(new p(executor, dVar));
        t();
        return this;
    }

    @Override // s1.h
    public final u e(Executor executor, e eVar) {
        this.f4395b.b(new q(executor, eVar));
        t();
        return this;
    }

    @Override // s1.h
    public final <TContinuationResult> h<TContinuationResult> f(Executor executor, a<TResult, TContinuationResult> aVar) {
        u uVar = new u();
        s<TResult> sVar = this.f4395b;
        int i6 = c1.a.f374w;
        sVar.b(new l(executor, aVar, uVar, 0));
        t();
        return uVar;
    }

    @Override // s1.h
    public final void g(a aVar) {
        f(j.f4361a, aVar);
    }

    @Override // s1.h
    public final <TContinuationResult> h<TContinuationResult> h(Executor executor, a<TResult, h<TContinuationResult>> aVar) {
        u uVar = new u();
        this.f4395b.b(new m(executor, aVar, uVar));
        t();
        return uVar;
    }

    @Override // s1.h
    public final Exception i() {
        Exception exc;
        synchronized (this.f4394a) {
            exc = this.f4398f;
        }
        return exc;
    }

    @Override // s1.h
    public final TResult j() {
        TResult tresult;
        synchronized (this.f4394a) {
            a1.n.i("Task is not yet complete", this.f4396c);
            if (!this.f4397d) {
                if (this.f4398f == null) {
                    tresult = this.e;
                } else {
                    throw new f(this.f4398f);
                }
            } else {
                throw new CancellationException("Task is already canceled.");
            }
        }
        return tresult;
    }

    @Override // s1.h
    public final <X extends Throwable> TResult k(Class<X> cls) {
        TResult tresult;
        synchronized (this.f4394a) {
            a1.n.i("Task is not yet complete", this.f4396c);
            if (!this.f4397d) {
                if (!cls.isInstance(this.f4398f)) {
                    if (this.f4398f == null) {
                        tresult = this.e;
                    } else {
                        throw new f(this.f4398f);
                    }
                } else {
                    throw cls.cast(this.f4398f);
                }
            } else {
                throw new CancellationException("Task is already canceled.");
            }
        }
        return tresult;
    }

    @Override // s1.h
    public final boolean l() {
        return this.f4397d;
    }

    @Override // s1.h
    public final boolean m() {
        boolean z5;
        synchronized (this.f4394a) {
            z5 = this.f4396c;
        }
        return z5;
    }

    @Override // s1.h
    public final boolean n() {
        boolean z5;
        synchronized (this.f4394a) {
            if (this.f4396c && !this.f4397d && this.f4398f == null) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }

    @Override // s1.h
    public final <TContinuationResult> h<TContinuationResult> o(Executor executor, g<TResult, TContinuationResult> gVar) {
        u uVar = new u();
        this.f4395b.b(new l(executor, gVar, uVar, 1));
        t();
        return uVar;
    }

    @Override // s1.h
    public final <TContinuationResult> h<TContinuationResult> p(g<TResult, TContinuationResult> gVar) {
        return o(j.f4361a, gVar);
    }

    public final void q() {
        synchronized (this.f4394a) {
            if (this.f4396c) {
                return;
            }
            this.f4396c = true;
            this.f4397d = true;
            this.f4395b.a(this);
        }
    }

    public final void r(Exception exc) {
        if (exc != null) {
            synchronized (this.f4394a) {
                a1.n.i("Task is already complete", !this.f4396c);
                this.f4396c = true;
                this.f4398f = exc;
            }
            this.f4395b.a(this);
            return;
        }
        throw new NullPointerException("Exception must not be null");
    }

    public final void s(TResult tresult) {
        synchronized (this.f4394a) {
            a1.n.i("Task is already complete", !this.f4396c);
            this.f4396c = true;
            this.e = tresult;
        }
        this.f4395b.a(this);
    }

    public final void t() {
        synchronized (this.f4394a) {
            if (!this.f4396c) {
                return;
            }
            this.f4395b.a(this);
        }
    }
}
