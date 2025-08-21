package o;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;
import rx.internal.operators.NotificationLite;
/* loaded from: classes5.dex */
public final class fb0 {
    public static final Object b = new Object();
    public static final Object c = new Object();
    public static final Object d = new Object();
    public final rx.c a;

    /* loaded from: classes5.dex */
    public class a extends nr7 {
        public final /* synthetic */ CountDownLatch a;
        public final /* synthetic */ AtomicReference b;
        public final /* synthetic */ AtomicReference c;

        public a(CountDownLatch countDownLatch, AtomicReference atomicReference, AtomicReference atomicReference2) {
            this.a = countDownLatch;
            this.b = atomicReference;
            this.c = atomicReference2;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.a.countDown();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.b.set(th);
            this.a.countDown();
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.c.set(obj);
        }
    }

    /* loaded from: classes5.dex */
    public class b extends nr7 {
        public final /* synthetic */ BlockingQueue a;

        public b(BlockingQueue blockingQueue) {
            this.a = blockingQueue;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.a.offer(NotificationLite.b());
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.a.offer(NotificationLite.c(th));
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.a.offer(NotificationLite.h(obj));
        }
    }

    /* loaded from: classes5.dex */
    public class c extends nr7 {
        public final /* synthetic */ BlockingQueue a;
        public final /* synthetic */ x46[] b;

        public c(BlockingQueue blockingQueue, x46[] x46VarArr) {
            this.a = blockingQueue;
            this.b = x46VarArr;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.a.offer(NotificationLite.b());
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.a.offer(NotificationLite.c(th));
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.a.offer(NotificationLite.h(obj));
        }

        @Override // o.nr7
        public void onStart() {
            this.a.offer(fb0.b);
        }

        @Override // o.nr7
        public void setProducer(x46 x46Var) {
            this.b[0] = x46Var;
            this.a.offer(fb0.c);
        }
    }

    /* loaded from: classes5.dex */
    public class d implements v3 {
        public final /* synthetic */ BlockingQueue a;

        public d(BlockingQueue blockingQueue) {
            this.a = blockingQueue;
        }

        @Override // o.v3
        public void call() {
            this.a.offer(fb0.d);
        }
    }

    /* loaded from: classes5.dex */
    public class e implements qd5 {
        public final /* synthetic */ w3 a;
        public final /* synthetic */ w3 b;
        public final /* synthetic */ v3 c;

        public e(w3 w3Var, w3 w3Var2, v3 v3Var) {
            this.a = w3Var;
            this.b = w3Var2;
            this.c = v3Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.c.call();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.b.call(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.a.call(obj);
        }
    }

    public fb0(rx.c cVar) {
        this.a = cVar;
    }

    public static fb0 c(rx.c cVar) {
        return new fb0(cVar);
    }

    public final Object a(rx.c cVar) {
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        gb0.a(countDownLatch, cVar.v0(new a(countDownLatch, atomicReference2, atomicReference)));
        if (atomicReference2.get() != null) {
            b62.c((Throwable) atomicReference2.get());
        }
        return atomicReference.get();
    }

    public Object b() {
        return a(this.a.D());
    }

    public void d(w3 w3Var, w3 w3Var2) {
        e(w3Var, w3Var2, u4.a());
    }

    public void e(w3 w3Var, w3 w3Var2, v3 v3Var) {
        f(new e(w3Var, w3Var2, v3Var));
    }

    public void f(qd5 qd5Var) {
        Object poll;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        qr7 v0 = this.a.v0(new b(linkedBlockingQueue));
        do {
            try {
                try {
                    poll = linkedBlockingQueue.poll();
                    if (poll == null) {
                        poll = linkedBlockingQueue.take();
                    }
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    qd5Var.onError(e2);
                    v0.unsubscribe();
                    return;
                }
            } catch (Throwable th) {
                v0.unsubscribe();
                throw th;
            }
        } while (!NotificationLite.a(qd5Var, poll));
        v0.unsubscribe();
    }

    public void g(nr7 nr7Var) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        x46[] x46VarArr = {null};
        c cVar = new c(linkedBlockingQueue, x46VarArr);
        nr7Var.add(cVar);
        nr7Var.add(ds7.a(new d(linkedBlockingQueue)));
        this.a.v0(cVar);
        while (!nr7Var.isUnsubscribed()) {
            try {
                try {
                    Object poll = linkedBlockingQueue.poll();
                    if (poll == null) {
                        poll = linkedBlockingQueue.take();
                    }
                    if (nr7Var.isUnsubscribed() || poll == d) {
                        break;
                    } else if (poll == b) {
                        nr7Var.onStart();
                    } else if (poll == c) {
                        nr7Var.setProducer(x46VarArr[0]);
                    } else if (NotificationLite.a(nr7Var, poll)) {
                        cVar.unsubscribe();
                        return;
                    }
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    nr7Var.onError(e2);
                }
            } finally {
                cVar.unsubscribe();
            }
        }
    }
}
