package o;

import io.reactivex.internal.disposables.DisposableHelper;
/* loaded from: classes5.dex */
public final class od5 extends c1 {
    public final f26 b;

    /* loaded from: classes5.dex */
    public static final class a implements pd5, co1 {
        public final pd5 a;
        public final f26 b;
        public co1 c;
        public boolean d;

        public a(pd5 pd5Var, f26 f26Var) {
            this.a = pd5Var;
            this.b = f26Var;
        }

        @Override // o.co1
        public void dispose() {
            this.c.dispose();
        }

        @Override // o.co1
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // o.pd5
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onComplete();
        }

        @Override // o.pd5
        public void onError(Throwable th) {
            if (this.d) {
                bn6.p(th);
                return;
            }
            this.d = true;
            this.a.onError(th);
        }

        @Override // o.pd5
        public void onNext(Object obj) {
            if (this.d) {
                return;
            }
            try {
                if (!this.b.test(obj)) {
                    this.d = true;
                    this.c.dispose();
                    this.a.onComplete();
                    return;
                }
                this.a.onNext(obj);
            } catch (Throwable th) {
                a62.b(th);
                this.c.dispose();
                onError(th);
            }
        }

        @Override // o.pd5
        public void onSubscribe(co1 co1Var) {
            if (DisposableHelper.validate(this.c, co1Var)) {
                this.c = co1Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public od5(nd5 nd5Var, f26 f26Var) {
        super(nd5Var);
        this.b = f26Var;
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        this.a.a(new a(pd5Var, this.b));
    }
}
