package o;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import rx.d;
/* loaded from: classes5.dex */
public final class m78 extends rx.d {
    public static final m78 a = new m78();

    /* loaded from: classes5.dex */
    public static final class a extends d.a implements qr7 {
        public final AtomicInteger a = new AtomicInteger();
        public final PriorityBlockingQueue b = new PriorityBlockingQueue();
        public final wb0 c = new wb0();
        public final AtomicInteger d = new AtomicInteger();

        /* renamed from: o.m78$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0539a implements v3 {
            public final /* synthetic */ b a;

            public C0539a(b bVar) {
                this.a = bVar;
            }

            @Override // o.v3
            public void call() {
                a.this.b.remove(this.a);
            }
        }

        @Override // rx.d.a
        public qr7 b(v3 v3Var) {
            return e(v3Var, a());
        }

        @Override // rx.d.a
        public qr7 c(v3 v3Var, long j, TimeUnit timeUnit) {
            long a = a() + timeUnit.toMillis(j);
            return e(new ae7(v3Var, this, a), a);
        }

        public final qr7 e(v3 v3Var, long j) {
            if (this.c.isUnsubscribed()) {
                return ds7.c();
            }
            b bVar = new b(v3Var, Long.valueOf(j), this.a.incrementAndGet());
            this.b.add(bVar);
            if (this.d.getAndIncrement() == 0) {
                do {
                    b bVar2 = (b) this.b.poll();
                    if (bVar2 != null) {
                        bVar2.a.call();
                    }
                } while (this.d.decrementAndGet() > 0);
                return ds7.c();
            }
            return ds7.a(new C0539a(bVar));
        }

        @Override // o.qr7
        public boolean isUnsubscribed() {
            return this.c.isUnsubscribed();
        }

        @Override // o.qr7
        public void unsubscribe() {
            this.c.unsubscribe();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements Comparable {
        public final v3 a;
        public final Long b;
        public final int c;

        public b(v3 v3Var, Long l, int i) {
            this.a = v3Var;
            this.b = l;
            this.c = i;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(b bVar) {
            int compareTo = this.b.compareTo(bVar.b);
            if (compareTo == 0) {
                return m78.c(this.c, bVar.c);
            }
            return compareTo;
        }
    }

    public static int c(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        if (i == i2) {
            return 0;
        }
        return 1;
    }

    @Override // rx.d
    public d.a a() {
        return new a();
    }
}
