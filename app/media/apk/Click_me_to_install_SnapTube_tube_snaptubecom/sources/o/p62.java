package o;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import rx.d;
import rx.internal.schedulers.ScheduledAction;
/* loaded from: classes5.dex */
public final class p62 extends rx.d {
    public final Executor a;

    /* loaded from: classes5.dex */
    public static final class a extends d.a implements Runnable {
        public final Executor a;
        public final ConcurrentLinkedQueue c = new ConcurrentLinkedQueue();
        public final AtomicInteger d = new AtomicInteger();
        public final xz0 b = new xz0();
        public final ScheduledExecutorService e = rx.internal.schedulers.a.a();

        /* renamed from: o.p62$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0549a implements v3 {
            public final /* synthetic */ ky4 a;

            public C0549a(ky4 ky4Var) {
                this.a = ky4Var;
            }

            @Override // o.v3
            public void call() {
                a.this.b.c(this.a);
            }
        }

        /* loaded from: classes5.dex */
        public class b implements v3 {
            public final /* synthetic */ ky4 a;
            public final /* synthetic */ v3 b;
            public final /* synthetic */ qr7 c;

            public b(ky4 ky4Var, v3 v3Var, qr7 qr7Var) {
                this.a = ky4Var;
                this.b = v3Var;
                this.c = qr7Var;
            }

            @Override // o.v3
            public void call() {
                if (this.a.isUnsubscribed()) {
                    return;
                }
                qr7 b = a.this.b(this.b);
                this.a.a(b);
                if (b.getClass() == ScheduledAction.class) {
                    ((ScheduledAction) b).add(this.c);
                }
            }
        }

        public a(Executor executor) {
            this.a = executor;
        }

        @Override // rx.d.a
        public qr7 b(v3 v3Var) {
            if (isUnsubscribed()) {
                return ds7.c();
            }
            ScheduledAction scheduledAction = new ScheduledAction(xm6.p(v3Var), this.b);
            this.b.a(scheduledAction);
            this.c.offer(scheduledAction);
            if (this.d.getAndIncrement() == 0) {
                try {
                    this.a.execute(this);
                } catch (RejectedExecutionException e) {
                    this.b.c(scheduledAction);
                    this.d.decrementAndGet();
                    xm6.j(e);
                    throw e;
                }
            }
            return scheduledAction;
        }

        @Override // rx.d.a
        public qr7 c(v3 v3Var, long j, TimeUnit timeUnit) {
            if (j <= 0) {
                return b(v3Var);
            }
            if (isUnsubscribed()) {
                return ds7.c();
            }
            v3 p = xm6.p(v3Var);
            ky4 ky4Var = new ky4();
            ky4 ky4Var2 = new ky4();
            ky4Var2.a(ky4Var);
            this.b.a(ky4Var2);
            qr7 a = ds7.a(new C0549a(ky4Var2));
            ScheduledAction scheduledAction = new ScheduledAction(new b(ky4Var2, p, a));
            ky4Var.a(scheduledAction);
            try {
                scheduledAction.add(this.e.schedule(scheduledAction, j, timeUnit));
                return a;
            } catch (RejectedExecutionException e) {
                xm6.j(e);
                throw e;
            }
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            return this.b.isUnsubscribed();
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!this.b.isUnsubscribed()) {
                ScheduledAction scheduledAction = (ScheduledAction) this.c.poll();
                if (scheduledAction == null) {
                    return;
                }
                if (!scheduledAction.isUnsubscribed()) {
                    if (!this.b.isUnsubscribed()) {
                        scheduledAction.run();
                    } else {
                        this.c.clear();
                        return;
                    }
                }
                if (this.d.decrementAndGet() == 0) {
                    return;
                }
            }
            this.c.clear();
        }

        @Override // o.qr7
        public void unsubscribe() {
            this.b.unsubscribe();
            this.c.clear();
        }
    }

    public p62(Executor executor) {
        this.a = executor;
    }

    @Override // rx.d
    public d.a a() {
        return new a(this.a);
    }
}
