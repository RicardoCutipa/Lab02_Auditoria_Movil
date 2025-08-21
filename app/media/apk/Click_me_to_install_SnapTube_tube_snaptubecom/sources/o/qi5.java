package o;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import rx.c;
import rx.d;
import rx.exceptions.MissingBackpressureException;
import rx.internal.operators.NotificationLite;
/* loaded from: classes5.dex */
public final class qi5 implements c.b {
    public final rx.d a;
    public final boolean b;
    public final int c;

    /* loaded from: classes5.dex */
    public static final class a extends nr7 implements v3 {
        public final nr7 a;
        public final d.a b;
        public final boolean c;
        public final Queue d;
        public final int e;
        public volatile boolean f;
        public final AtomicLong g = new AtomicLong();
        public final AtomicLong h = new AtomicLong();
        public Throwable i;
        public long j;

        /* renamed from: o.qi5$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0556a implements x46 {
            public C0556a() {
            }

            @Override // o.x46
            public void request(long j) {
                if (j > 0) {
                    zz.b(a.this.g, j);
                    a.this.e();
                }
            }
        }

        public a(rx.d dVar, nr7 nr7Var, boolean z, int i) {
            this.a = nr7Var;
            this.b = dVar.a();
            this.c = z;
            i = i <= 0 ? jn6.d : i;
            this.e = i - (i >> 2);
            if (wd8.b()) {
                this.d = new ll7(i);
            } else {
                this.d = new sl7(i);
            }
            request(i);
        }

        public boolean c(boolean z, boolean z2, nr7 nr7Var, Queue queue) {
            if (nr7Var.isUnsubscribed()) {
                queue.clear();
                return true;
            } else if (z) {
                if (this.c) {
                    if (z2) {
                        Throwable th = this.i;
                        try {
                            if (th != null) {
                                nr7Var.onError(th);
                            } else {
                                nr7Var.onCompleted();
                            }
                            return false;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return false;
                }
                Throwable th3 = this.i;
                if (th3 != null) {
                    queue.clear();
                    try {
                        nr7Var.onError(th3);
                        return true;
                    } finally {
                    }
                } else if (z2) {
                    try {
                        nr7Var.onCompleted();
                        return true;
                    } finally {
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }

        @Override // o.v3
        public void call() {
            int i;
            boolean z;
            long j = this.j;
            Queue queue = this.d;
            nr7 nr7Var = this.a;
            long j2 = 1;
            do {
                long j3 = this.g.get();
                while (true) {
                    i = (j3 > j ? 1 : (j3 == j ? 0 : -1));
                    if (i == 0) {
                        break;
                    }
                    boolean z2 = this.f;
                    Object poll = queue.poll();
                    if (poll == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (c(z2, z, nr7Var, queue)) {
                        return;
                    }
                    if (z) {
                        break;
                    }
                    nr7Var.onNext(NotificationLite.e(poll));
                    j++;
                    if (j == this.e) {
                        j3 = zz.i(this.g, j);
                        request(j);
                        j = 0;
                    }
                }
                if (i == 0 && c(this.f, queue.isEmpty(), nr7Var, queue)) {
                    return;
                }
                this.j = j;
                j2 = this.h.addAndGet(-j2);
            } while (j2 != 0);
        }

        public void d() {
            nr7 nr7Var = this.a;
            nr7Var.setProducer(new C0556a());
            nr7Var.add(this.b);
            nr7Var.add(this);
        }

        public void e() {
            if (this.h.getAndIncrement() == 0) {
                this.b.b(this);
            }
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!isUnsubscribed() && !this.f) {
                this.f = true;
                e();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (!isUnsubscribed() && !this.f) {
                this.i = th;
                this.f = true;
                e();
                return;
            }
            xm6.j(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (!isUnsubscribed() && !this.f) {
                if (!this.d.offer(NotificationLite.h(obj))) {
                    onError(new MissingBackpressureException());
                } else {
                    e();
                }
            }
        }
    }

    public qi5(rx.d dVar, boolean z, int i) {
        this.a = dVar;
        this.b = z;
        this.c = i <= 0 ? jn6.d : i;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        rx.d dVar = this.a;
        if (dVar instanceof m78) {
            return nr7Var;
        }
        a aVar = new a(dVar, nr7Var, this.b, this.c);
        aVar.d();
        return aVar;
    }
}
