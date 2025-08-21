package o;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
/* loaded from: classes5.dex */
public final class bd5 extends vc5 {
    public final s96 a;

    /* loaded from: classes5.dex */
    public static final class a implements ro2, co1 {
        public final pd5 a;
        public rr7 b;

        public a(pd5 pd5Var) {
            this.a = pd5Var;
        }

        @Override // o.co1
        public void dispose() {
            this.b.cancel();
            this.b = SubscriptionHelper.CANCELLED;
        }

        @Override // o.co1
        public boolean isDisposed() {
            if (this.b == SubscriptionHelper.CANCELLED) {
                return true;
            }
            return false;
        }

        @Override // o.mr7
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // o.mr7
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // o.mr7
        public void onNext(Object obj) {
            this.a.onNext(obj);
        }

        @Override // o.mr7
        public void onSubscribe(rr7 rr7Var) {
            if (SubscriptionHelper.validate(this.b, rr7Var)) {
                this.b = rr7Var;
                this.a.onSubscribe(this);
                rr7Var.request(Long.MAX_VALUE);
            }
        }
    }

    public bd5(s96 s96Var) {
        this.a = s96Var;
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        this.a.a(new a(pd5Var));
    }
}
