package o;

import rx.c;
import rx.internal.producers.SingleDelayedProducer;
/* loaded from: classes5.dex */
public final class hi5 implements c.b {
    public final pu2 a;
    public final boolean b;

    /* loaded from: classes5.dex */
    public class a extends nr7 {
        public boolean a;
        public boolean b;
        public final /* synthetic */ SingleDelayedProducer c;
        public final /* synthetic */ nr7 d;

        public a(SingleDelayedProducer singleDelayedProducer, nr7 nr7Var) {
            this.c = singleDelayedProducer;
            this.d = nr7Var;
        }

        @Override // o.qd5
        public void onCompleted() {
            if (!this.b) {
                this.b = true;
                if (this.a) {
                    this.c.setValue(Boolean.FALSE);
                } else {
                    this.c.setValue(Boolean.valueOf(hi5.this.b));
                }
            }
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (!this.b) {
                this.b = true;
                this.d.onError(th);
                return;
            }
            xm6.j(th);
        }

        @Override // o.qd5
        public void onNext(Object obj) {
            if (this.b) {
                return;
            }
            this.a = true;
            try {
                if (((Boolean) hi5.this.a.call(obj)).booleanValue()) {
                    this.b = true;
                    this.c.setValue(Boolean.valueOf(true ^ hi5.this.b));
                    unsubscribe();
                }
            } catch (Throwable th) {
                b62.g(th, this, obj);
            }
        }
    }

    public hi5(pu2 pu2Var, boolean z) {
        this.a = pu2Var;
        this.b = z;
    }

    @Override // o.pu2
    /* renamed from: a */
    public nr7 call(nr7 nr7Var) {
        SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(nr7Var);
        a aVar = new a(singleDelayedProducer, nr7Var);
        nr7Var.add(aVar);
        nr7Var.setProducer(singleDelayedProducer);
        return aVar;
    }
}
