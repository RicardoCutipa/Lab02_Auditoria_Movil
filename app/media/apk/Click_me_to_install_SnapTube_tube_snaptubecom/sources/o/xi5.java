package o;

import rx.c;
import rx.d;
/* loaded from: classes5.dex */
public final class xi5 implements c.a {
    public final rx.d a;
    public final rx.c b;
    public final boolean c;

    /* loaded from: classes5.dex */
    public static final class a extends nr7 implements v3 {
        public final nr7 a;
        public final boolean b;
        public final d.a c;
        public rx.c d;
        public Thread e;

        /* renamed from: o.xi5$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0574a implements x46 {
            public final /* synthetic */ x46 a;

            /* renamed from: o.xi5$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            public class C0575a implements v3 {
                public final /* synthetic */ long a;

                public C0575a(long j) {
                    this.a = j;
                }

                @Override // o.v3
                public void call() {
                    C0574a.this.a.request(this.a);
                }
            }

            public C0574a(x46 x46Var) {
                this.a = x46Var;
            }

            @Override // o.x46
            public void request(long j) {
                if (a.this.e != Thread.currentThread()) {
                    a aVar = a.this;
                    if (aVar.b) {
                        aVar.c.b(new C0575a(j));
                        return;
                    }
                }
                this.a.request(j);
            }
        }

        public a(nr7 nr7Var, boolean z, d.a aVar, rx.c cVar) {
            this.a = nr7Var;
            this.b = z;
            this.c = aVar;
            this.d = cVar;
        }

        @Override // o.v3
        public void call() {
            rx.c cVar = this.d;
            this.d = null;
            this.e = Thread.currentThread();
            cVar.R0(this);
        }

        @Override // o.qd5
        public void onCompleted() {
            try {
                this.a.onCompleted();
            } finally {
                this.c.unsubscribe();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            try {
                this.a.onError(th);
            } finally {
                this.c.unsubscribe();
            }
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.a.onNext(obj);
        }

        @Override // o.nr7
        public void setProducer(x46 x46Var) {
            this.a.setProducer(new C0574a(x46Var));
        }
    }

    public xi5(rx.c cVar, rx.d dVar, boolean z) {
        this.a = dVar;
        this.b = cVar;
        this.c = z;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        d.a a2 = this.a.a();
        a aVar = new a(nr7Var, this.c, a2, this.b);
        nr7Var.add(aVar);
        nr7Var.add(a2);
        a2.b(aVar);
    }
}
