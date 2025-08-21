package o;

import java.util.concurrent.atomic.AtomicLong;
import rx.c;
/* loaded from: classes5.dex */
public final class yi5 implements c.b {
    public final int a;

    /* loaded from: classes5.dex */
    public class a extends nr7 {
        public int a;
        public boolean b;
        public final /* synthetic */ nr7 c;

        /* renamed from: o.yi5$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0579a implements x46 {
            public final AtomicLong a = new AtomicLong(0);
            public final /* synthetic */ x46 b;

            public C0579a(x46 x46Var) {
                this.b = x46Var;
            }

            @Override // o.x46
            public void request(long j) {
                long j2;
                long min;
                if (j > 0 && !a.this.b) {
                    do {
                        j2 = this.a.get();
                        min = Math.min(j, yi5.this.a - j2);
                        if (min == 0) {
                            return;
                        }
                    } while (!this.a.compareAndSet(j2, j2 + min));
                    this.b.request(min);
                }
            }
        }

        public a(nr7 nr7Var) {
            this.c = nr7Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!this.b) {
                this.b = true;
                this.c.onCompleted();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (!this.b) {
                this.b = true;
                try {
                    this.c.onError(th);
                    return;
                } finally {
                    unsubscribe();
                }
            }
            xm6.j(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            boolean z;
            if (!isUnsubscribed()) {
                int i = this.a;
                int i2 = i + 1;
                this.a = i2;
                int i3 = yi5.this.a;
                if (i < i3) {
                    if (i2 == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.c.onNext(obj);
                    if (z && !this.b) {
                        this.b = true;
                        try {
                            this.c.onCompleted();
                        } finally {
                            unsubscribe();
                        }
                    }
                }
            }
        }

        @Override // o.nr7
        public void setProducer(x46 x46Var) {
            this.c.setProducer(new C0579a(x46Var));
        }
    }

    public yi5(int i) {
        if (i >= 0) {
            this.a = i;
            return;
        }
        throw new IllegalArgumentException("limit >= 0 required but it was " + i);
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        a aVar = new a(nr7Var);
        if (this.a == 0) {
            nr7Var.onCompleted();
            aVar.unsubscribe();
        }
        nr7Var.add(aVar);
        return aVar;
    }
}
