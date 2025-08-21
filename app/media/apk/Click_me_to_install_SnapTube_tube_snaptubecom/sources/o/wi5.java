package o;

import rx.c;
/* loaded from: classes5.dex */
public final class wi5 implements c.b {
    public final int a;

    /* loaded from: classes5.dex */
    public class a extends nr7 {
        public int a;
        public final /* synthetic */ nr7 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(nr7 nr7Var, nr7 nr7Var2) {
            super(nr7Var);
            this.b = nr7Var2;
        }

        @Override // o.qd5
        public void onCompleted() {
            this.b.onCompleted();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            this.b.onError(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            int i = this.a;
            if (i >= wi5.this.a) {
                this.b.onNext(obj);
            } else {
                this.a = i + 1;
            }
        }

        @Override // o.nr7
        public void setProducer(x46 x46Var) {
            this.b.setProducer(x46Var);
            x46Var.request(wi5.this.a);
        }
    }

    public wi5(int i) {
        if (i >= 0) {
            this.a = i;
            return;
        }
        throw new IllegalArgumentException("n >= 0 required but it was " + i);
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        return new a(nr7Var, nr7Var);
    }
}
