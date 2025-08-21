package rx.internal.operators;

import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import o.b62;
import o.jn6;
import o.ll7;
import o.nr7;
import o.pu2;
import o.sl7;
import o.tl7;
import o.wd8;
import o.x46;
import o.xm6;
import o.zz;
import rx.c;
import rx.exceptions.MissingBackpressureException;
import rx.internal.operators.OnSubscribeFromIterable;
import rx.internal.util.ExceptionsUtils;
import rx.internal.util.ScalarSynchronousObservable;
/* loaded from: classes5.dex */
public final class a implements c.a {
    public final rx.c a;
    public final pu2 b;
    public final int c;

    /* renamed from: rx.internal.operators.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class C0600a implements x46 {
        public final /* synthetic */ b a;

        public C0600a(b bVar) {
            this.a = bVar;
        }

        @Override // o.x46
        public void request(long j) {
            this.a.e(j);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends nr7 {
        public final nr7 a;
        public final pu2 b;
        public final long c;
        public final Queue d;
        public volatile boolean h;
        public long i;
        public Iterator j;
        public final AtomicReference e = new AtomicReference();
        public final AtomicInteger g = new AtomicInteger();
        public final AtomicLong f = new AtomicLong();

        public b(nr7 nr7Var, pu2 pu2Var, int i) {
            this.a = nr7Var;
            this.b = pu2Var;
            if (i == Integer.MAX_VALUE) {
                this.c = Long.MAX_VALUE;
                this.d = new tl7(jn6.d);
            } else {
                this.c = i - (i >> 2);
                if (wd8.b()) {
                    this.d = new ll7(i);
                } else {
                    this.d = new sl7(i);
                }
            }
            request(i);
        }

        public boolean c(boolean z, boolean z2, nr7 nr7Var, Queue queue) {
            if (nr7Var.isUnsubscribed()) {
                queue.clear();
                this.j = null;
                return true;
            } else if (z) {
                if (((Throwable) this.e.get()) != null) {
                    Throwable terminate = ExceptionsUtils.terminate(this.e);
                    unsubscribe();
                    queue.clear();
                    this.j = null;
                    nr7Var.onError(terminate);
                    return true;
                } else if (z2) {
                    nr7Var.onCompleted();
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x00d9 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x00d0 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0010 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void d() {
            /*
                Method dump skipped, instructions count: 218
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.a.b.d():void");
        }

        public void e(long j) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                zz.b(this.f, j);
                d();
            } else if (i >= 0) {
            } else {
                throw new IllegalStateException("n >= 0 required but it was " + j);
            }
        }

        @Override // o.qd5
        public void onCompleted() {
            this.h = true;
            d();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (ExceptionsUtils.addThrowable(this.e, th)) {
                this.h = true;
                d();
                return;
            }
            xm6.j(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (!this.d.offer(NotificationLite.h(obj))) {
                unsubscribe();
                onError(new MissingBackpressureException());
                return;
            }
            d();
        }
    }

    /* loaded from: classes5.dex */
    public static final class c implements c.a {
        public final Object a;
        public final pu2 b;

        public c(Object obj, pu2 pu2Var) {
            this.a = obj;
            this.b = pu2Var;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            try {
                Iterator it2 = ((Iterable) this.b.call(this.a)).iterator();
                if (!it2.hasNext()) {
                    nr7Var.onCompleted();
                } else {
                    nr7Var.setProducer(new OnSubscribeFromIterable.IterableProducer(nr7Var, it2));
                }
            } catch (Throwable th) {
                b62.g(th, nr7Var, this.a);
            }
        }
    }

    public a(rx.c cVar, pu2 pu2Var, int i) {
        this.a = cVar;
        this.b = pu2Var;
        this.c = i;
    }

    public static rx.c b(rx.c cVar, pu2 pu2Var, int i) {
        if (cVar instanceof ScalarSynchronousObservable) {
            return rx.c.Q0(new c(((ScalarSynchronousObservable) cVar).X0(), pu2Var));
        }
        return rx.c.Q0(new a(cVar, pu2Var, i));
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        b bVar = new b(nr7Var, this.b, this.c);
        nr7Var.add(bVar);
        nr7Var.setProducer(new C0600a(bVar));
        this.a.R0(bVar);
    }
}
