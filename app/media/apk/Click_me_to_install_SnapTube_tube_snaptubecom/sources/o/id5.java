package o;
/* loaded from: classes5.dex */
public final class id5 extends c1 {
    public final kv2 b;

    /* loaded from: classes5.dex */
    public static final class a extends d80 {
        public final kv2 f;

        public a(pd5 pd5Var, kv2 kv2Var) {
            super(pd5Var);
            this.f = kv2Var;
        }

        @Override // o.pd5
        public void onNext(Object obj) {
            if (this.d) {
                return;
            }
            if (this.e != 0) {
                this.a.onNext(null);
                return;
            }
            try {
                this.a.onNext(sc5.d(this.f.apply(obj), "The mapper function returned a null value."));
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // o.ob7
        public Object poll() {
            Object poll = this.c.poll();
            if (poll != null) {
                return sc5.d(this.f.apply(poll), "The mapper function returned a null value.");
            }
            return null;
        }

        @Override // o.bb6
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public id5(nd5 nd5Var, kv2 kv2Var) {
        super(nd5Var);
        this.b = kv2Var;
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        this.a.a(new a(pd5Var, this.b));
    }
}
