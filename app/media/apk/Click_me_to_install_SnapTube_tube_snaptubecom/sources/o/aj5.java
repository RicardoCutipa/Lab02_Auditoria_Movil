package o;

import rx.c;
/* loaded from: classes5.dex */
public final class aj5 implements c.b {
    public final rx.c a;

    /* loaded from: classes5.dex */
    public class a extends nr7 {
        public final /* synthetic */ nr7 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(nr7 nr7Var, boolean z, nr7 nr7Var2) {
            super(nr7Var, z);
            this.a = nr7Var2;
        }

        @Override // o.qd5
        public void onCompleted() {
            try {
                this.a.onCompleted();
            } finally {
                this.a.unsubscribe();
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            try {
                this.a.onError(th);
            } finally {
                this.a.unsubscribe();
            }
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            this.a.onNext(obj);
        }
    }

    /* loaded from: classes5.dex */
    public class b extends nr7 {
        public final /* synthetic */ nr7 a;

        public b(nr7 nr7Var) {
            this.a = nr7Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.a.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            onCompleted();
        }

        @Override // o.nr7
        public void onStart() {
            request(Long.MAX_VALUE);
        }
    }

    public aj5(rx.c cVar) {
        this.a = cVar;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        x37 x37Var = new x37(nr7Var, false);
        a aVar = new a(x37Var, false, x37Var);
        b bVar = new b(aVar);
        x37Var.add(aVar);
        x37Var.add(bVar);
        nr7Var.add(x37Var);
        this.a.R0(bVar);
        return aVar;
    }
}
