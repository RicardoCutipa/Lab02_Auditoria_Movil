package o;

import rx.c;
import rx.exceptions.OnErrorThrowable;
/* loaded from: classes5.dex */
public final class zf5 implements c.a {
    public final rx.c a;
    public final pu2 b;

    /* loaded from: classes5.dex */
    public static final class a extends nr7 {
        public final nr7 a;
        public final pu2 b;
        public boolean c;

        public a(nr7 nr7Var, pu2 pu2Var) {
            this.a = nr7Var;
            this.b = pu2Var;
            request(0L);
        }

        @Override // o.qd5
        public void onCompleted() {
            if (this.c) {
                return;
            }
            this.a.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (this.c) {
                xm6.j(th);
                return;
            }
            this.c = true;
            this.a.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            try {
                if (((Boolean) this.b.call(obj)).booleanValue()) {
                    this.a.onNext(obj);
                } else {
                    request(1L);
                }
            } catch (Throwable th) {
                b62.e(th);
                unsubscribe();
                onError(OnErrorThrowable.addValueAsLastCause(th, obj));
            }
        }

        @Override // o.nr7
        public void setProducer(x46 x46Var) {
            super.setProducer(x46Var);
            this.a.setProducer(x46Var);
        }
    }

    public zf5(rx.c cVar, pu2 pu2Var) {
        this.a = cVar;
        this.b = pu2Var;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        a aVar = new a(nr7Var, this.b);
        nr7Var.add(aVar);
        this.a.R0(aVar);
    }
}
