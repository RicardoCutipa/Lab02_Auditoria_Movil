package o;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import rx.c;
import rx.exceptions.MissingBackpressureException;
import rx.internal.operators.NotificationLite;
import rx.internal.util.ExceptionsUtils;
import rx.internal.util.ScalarSynchronousObservable;
/* loaded from: classes5.dex */
public final class xf5 implements c.a {
    public final rx.c a;
    public final pu2 b;
    public final int c;
    public final int d;

    /* loaded from: classes5.dex */
    public class a implements x46 {
        public final /* synthetic */ d a;

        public a(d dVar) {
            this.a = dVar;
        }

        @Override // o.x46
        public void request(long j) {
            this.a.i(j);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements x46 {
        public final Object a;
        public final d b;
        public boolean c;

        public b(Object obj, d dVar) {
            this.a = obj;
            this.b = dVar;
        }

        @Override // o.x46
        public void request(long j) {
            if (!this.c && j > 0) {
                this.c = true;
                d dVar = this.b;
                dVar.g(this.a);
                dVar.e(1L);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class c extends nr7 {
        public final d a;
        public long b;

        public c(d dVar) {
            this.a = dVar;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.a.e(this.b);
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.a.f(th, this.b);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.b++;
            this.a.g(obj);
        }

        @Override // o.nr7
        public void setProducer(x46 x46Var) {
            this.a.d.c(x46Var);
        }
    }

    /* loaded from: classes5.dex */
    public static final class d extends nr7 {
        public final nr7 a;
        public final pu2 b;
        public final int c;
        public final Queue e;
        public final q37 h;
        public volatile boolean i;
        public volatile boolean j;
        public final y46 d = new y46();
        public final AtomicInteger f = new AtomicInteger();
        public final AtomicReference g = new AtomicReference();

        public d(nr7 nr7Var, pu2 pu2Var, int i, int i2) {
            Queue sl7Var;
            this.a = nr7Var;
            this.b = pu2Var;
            this.c = i2;
            if (wd8.b()) {
                sl7Var = new ll7(i);
            } else {
                sl7Var = new sl7(i);
            }
            this.e = sl7Var;
            this.h = new q37();
            request(i);
        }

        public void c() {
            boolean z;
            if (this.f.getAndIncrement() != 0) {
                return;
            }
            int i = this.c;
            while (!this.a.isUnsubscribed()) {
                if (!this.j) {
                    if (i == 1 && this.g.get() != null) {
                        Throwable terminate = ExceptionsUtils.terminate(this.g);
                        if (!ExceptionsUtils.isTerminated(terminate)) {
                            this.a.onError(terminate);
                            return;
                        }
                        return;
                    }
                    boolean z2 = this.i;
                    Object poll = this.e.poll();
                    if (poll == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z2 && z) {
                        Throwable terminate2 = ExceptionsUtils.terminate(this.g);
                        if (terminate2 == null) {
                            this.a.onCompleted();
                            return;
                        } else if (!ExceptionsUtils.isTerminated(terminate2)) {
                            this.a.onError(terminate2);
                            return;
                        } else {
                            return;
                        }
                    } else if (!z) {
                        try {
                            rx.c cVar = (rx.c) this.b.call(NotificationLite.e(poll));
                            if (cVar == null) {
                                d(new NullPointerException("The source returned by the mapper was null"));
                                return;
                            } else if (cVar != rx.c.A()) {
                                if (cVar instanceof ScalarSynchronousObservable) {
                                    this.j = true;
                                    this.d.c(new b(((ScalarSynchronousObservable) cVar).X0(), this));
                                } else {
                                    c cVar2 = new c(this);
                                    this.h.a(cVar2);
                                    if (!cVar2.isUnsubscribed()) {
                                        this.j = true;
                                        cVar.R0(cVar2);
                                    } else {
                                        return;
                                    }
                                }
                                request(1L);
                            } else {
                                request(1L);
                            }
                        } catch (Throwable th) {
                            b62.e(th);
                            d(th);
                            return;
                        }
                    }
                }
                if (this.f.decrementAndGet() == 0) {
                    return;
                }
            }
        }

        public void d(Throwable th) {
            unsubscribe();
            if (ExceptionsUtils.addThrowable(this.g, th)) {
                Throwable terminate = ExceptionsUtils.terminate(this.g);
                if (!ExceptionsUtils.isTerminated(terminate)) {
                    this.a.onError(terminate);
                    return;
                }
                return;
            }
            h(th);
        }

        public void e(long j) {
            if (j != 0) {
                this.d.b(j);
            }
            this.j = false;
            c();
        }

        public void f(Throwable th, long j) {
            if (!ExceptionsUtils.addThrowable(this.g, th)) {
                h(th);
            } else if (this.c == 0) {
                Throwable terminate = ExceptionsUtils.terminate(this.g);
                if (!ExceptionsUtils.isTerminated(terminate)) {
                    this.a.onError(terminate);
                }
                unsubscribe();
            } else {
                if (j != 0) {
                    this.d.b(j);
                }
                this.j = false;
                c();
            }
        }

        public void g(Object obj) {
            this.a.onNext(obj);
        }

        public void h(Throwable th) {
            xm6.j(th);
        }

        public void i(long j) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                this.d.request(j);
            } else if (i >= 0) {
            } else {
                throw new IllegalArgumentException("n >= 0 required but it was " + j);
            }
        }

        @Override // o.qd5
        public void onCompleted() {
            this.i = true;
            c();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (ExceptionsUtils.addThrowable(this.g, th)) {
                this.i = true;
                if (this.c == 0) {
                    Throwable terminate = ExceptionsUtils.terminate(this.g);
                    if (!ExceptionsUtils.isTerminated(terminate)) {
                        this.a.onError(terminate);
                    }
                    this.h.unsubscribe();
                    return;
                }
                c();
                return;
            }
            h(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (!this.e.offer(NotificationLite.h(obj))) {
                unsubscribe();
                onError(new MissingBackpressureException());
                return;
            }
            c();
        }
    }

    public xf5(rx.c cVar, pu2 pu2Var, int i, int i2) {
        this.a = cVar;
        this.b = pu2Var;
        this.c = i;
        this.d = i2;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        nr7 nr7Var2;
        if (this.d == 0) {
            nr7Var2 = new x37(nr7Var);
        } else {
            nr7Var2 = nr7Var;
        }
        d dVar = new d(nr7Var2, this.b, this.c, this.d);
        nr7Var.add(dVar);
        nr7Var.add(dVar.h);
        nr7Var.setProducer(new a(dVar));
        if (!nr7Var.isUnsubscribed()) {
            this.a.R0(dVar);
        }
    }
}
