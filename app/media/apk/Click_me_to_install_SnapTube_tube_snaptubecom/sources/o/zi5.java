package o;

import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicLong;
import rx.c;
import rx.internal.operators.NotificationLite;
/* loaded from: classes5.dex */
public final class zi5 implements c.b {
    public final int a;

    /* loaded from: classes5.dex */
    public class a implements x46 {
        public final /* synthetic */ b a;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // o.x46
        public void request(long j) {
            this.a.c(j);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends nr7 implements pu2 {
        public final nr7 a;
        public final AtomicLong b = new AtomicLong();
        public final ArrayDeque c = new ArrayDeque();
        public final int d;

        public b(nr7 nr7Var, int i) {
            this.a = nr7Var;
            this.d = i;
        }

        public void c(long j) {
            if (j > 0) {
                zz.h(this.b, j, this.c, this.a, this);
            }
        }

        @Override // o.pu2
        public Object call(Object obj) {
            return NotificationLite.e(obj);
        }

        @Override // o.qd5
        public void onCompleted() {
            zz.e(this.b, this.c, this.a, this);
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.c.clear();
            this.a.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (this.c.size() == this.d) {
                this.c.poll();
            }
            this.c.offer(NotificationLite.h(obj));
        }
    }

    public zi5(int i) {
        if (i >= 0) {
            this.a = i;
            return;
        }
        throw new IndexOutOfBoundsException("count cannot be negative");
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        b bVar = new b(nr7Var, this.a);
        nr7Var.add(bVar);
        nr7Var.setProducer(new a(bVar));
        return bVar;
    }
}
