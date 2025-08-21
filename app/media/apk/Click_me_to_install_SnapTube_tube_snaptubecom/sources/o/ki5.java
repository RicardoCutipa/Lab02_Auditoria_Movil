package o;

import java.util.concurrent.TimeUnit;
import rx.c;
import rx.d;
/* loaded from: classes5.dex */
public final class ki5 implements c.b {
    public final long a;
    public final TimeUnit b;
    public final rx.d c;

    /* loaded from: classes5.dex */
    public class a extends nr7 {
        public boolean a;
        public final /* synthetic */ d.a b;
        public final /* synthetic */ nr7 c;

        /* renamed from: o.ki5$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0535a implements v3 {
            public C0535a() {
            }

            @Override // o.v3
            public void call() {
                a aVar = a.this;
                if (!aVar.a) {
                    aVar.a = true;
                    aVar.c.onCompleted();
                }
            }
        }

        /* loaded from: classes5.dex */
        public class b implements v3 {
            public final /* synthetic */ Throwable a;

            public b(Throwable th) {
                this.a = th;
            }

            @Override // o.v3
            public void call() {
                a aVar = a.this;
                if (!aVar.a) {
                    aVar.a = true;
                    aVar.c.onError(this.a);
                    a.this.b.unsubscribe();
                }
            }
        }

        /* loaded from: classes5.dex */
        public class c implements v3 {
            public final /* synthetic */ Object a;

            public c(Object obj) {
                this.a = obj;
            }

            @Override // o.v3
            public void call() {
                a aVar = a.this;
                if (!aVar.a) {
                    aVar.c.onNext(this.a);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(nr7 nr7Var, d.a aVar, nr7 nr7Var2) {
            super(nr7Var);
            this.b = aVar;
            this.c = nr7Var2;
        }

        @Override // o.qd5
        public void onCompleted() {
            d.a aVar = this.b;
            C0535a c0535a = new C0535a();
            ki5 ki5Var = ki5.this;
            aVar.c(c0535a, ki5Var.a, ki5Var.b);
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.b.b(new b(th));
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            d.a aVar = this.b;
            c cVar = new c(obj);
            ki5 ki5Var = ki5.this;
            aVar.c(cVar, ki5Var.a, ki5Var.b);
        }
    }

    public ki5(long j, TimeUnit timeUnit, rx.d dVar) {
        this.a = j;
        this.b = timeUnit;
        this.c = dVar;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        d.a a2 = this.c.a();
        nr7Var.add(a2);
        return new a(nr7Var, a2, nr7Var);
    }
}
