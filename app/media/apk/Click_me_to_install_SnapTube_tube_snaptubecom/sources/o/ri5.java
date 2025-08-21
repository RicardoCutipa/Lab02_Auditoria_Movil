package o;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import rx.a;
import rx.c;
import rx.internal.operators.NotificationLite;
import rx.internal.util.BackpressureDrainManager;
/* loaded from: classes5.dex */
public class ri5 implements c.b {
    public final Long a = null;
    public final v3 b = null;
    public final a.d c = rx.a.b;

    /* loaded from: classes5.dex */
    public static final class a extends nr7 implements BackpressureDrainManager.a {
        public final AtomicLong b;
        public final nr7 c;
        public final BackpressureDrainManager e;
        public final v3 f;
        public final a.d g;
        public final ConcurrentLinkedQueue a = new ConcurrentLinkedQueue();
        public final AtomicBoolean d = new AtomicBoolean(false);

        public a(nr7 nr7Var, Long l, v3 v3Var, a.d dVar) {
            AtomicLong atomicLong;
            this.c = nr7Var;
            if (l != null) {
                atomicLong = new AtomicLong(l.longValue());
            } else {
                atomicLong = null;
            }
            this.b = atomicLong;
            this.f = v3Var;
            this.e = new BackpressureDrainManager(this);
            this.g = dVar;
        }

        @Override // rx.internal.util.BackpressureDrainManager.a
        public void a(Throwable th) {
            if (th != null) {
                this.c.onError(th);
            } else {
                this.c.onCompleted();
            }
        }

        @Override // rx.internal.util.BackpressureDrainManager.a
        public boolean accept(Object obj) {
            return NotificationLite.a(this.c, obj);
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0049 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean c() {
            /*
                r6 = this;
                java.util.concurrent.atomic.AtomicLong r0 = r6.b
                r1 = 1
                if (r0 != 0) goto L6
                return r1
            L6:
                java.util.concurrent.atomic.AtomicLong r0 = r6.b
                long r2 = r0.get()
                r4 = 0
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 > 0) goto L4a
                r0 = 0
                rx.a$d r4 = r6.g     // Catch: rx.exceptions.MissingBackpressureException -> L23
                boolean r4 = r4.a()     // Catch: rx.exceptions.MissingBackpressureException -> L23
                if (r4 == 0) goto L34
                java.lang.Object r4 = r6.poll()     // Catch: rx.exceptions.MissingBackpressureException -> L23
                if (r4 == 0) goto L34
                r4 = 1
                goto L35
            L23:
                r4 = move-exception
                java.util.concurrent.atomic.AtomicBoolean r5 = r6.d
                boolean r5 = r5.compareAndSet(r0, r1)
                if (r5 == 0) goto L34
                r6.unsubscribe()
                o.nr7 r5 = r6.c
                r5.onError(r4)
            L34:
                r4 = 0
            L35:
                o.v3 r5 = r6.f
                if (r5 == 0) goto L47
                r5.call()     // Catch: java.lang.Throwable -> L3d
                goto L47
            L3d:
                r1 = move-exception
                o.b62.e(r1)
                rx.internal.util.BackpressureDrainManager r2 = r6.e
                r2.terminateAndDrain(r1)
                return r0
            L47:
                if (r4 != 0) goto L4a
                return r0
            L4a:
                java.util.concurrent.atomic.AtomicLong r0 = r6.b
                r4 = 1
                long r4 = r2 - r4
                boolean r0 = r0.compareAndSet(r2, r4)
                if (r0 == 0) goto L6
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: o.ri5.a.c():boolean");
        }

        public x46 d() {
            return this.e;
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!this.d.get()) {
                this.e.terminateAndDrain();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (!this.d.get()) {
                this.e.terminateAndDrain(th);
            }
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (!c()) {
                return;
            }
            this.a.offer(NotificationLite.h(obj));
            this.e.drain();
        }

        @Override // o.nr7
        public void onStart() {
            request(Long.MAX_VALUE);
        }

        @Override // rx.internal.util.BackpressureDrainManager.a
        public Object peek() {
            return this.a.peek();
        }

        @Override // rx.internal.util.BackpressureDrainManager.a
        public Object poll() {
            Object poll = this.a.poll();
            AtomicLong atomicLong = this.b;
            if (atomicLong != null && poll != null) {
                atomicLong.incrementAndGet();
            }
            return poll;
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public static final ri5 a = new ri5();
    }

    public static ri5 b() {
        return b.a;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        a aVar = new a(nr7Var, this.a, this.b, this.c);
        nr7Var.add(aVar);
        nr7Var.setProducer(aVar.d());
        return aVar;
    }
}
