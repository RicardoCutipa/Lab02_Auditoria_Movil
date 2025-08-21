package o;

import rx.e;
import rx.internal.producers.SingleProducer;
/* loaded from: classes5.dex */
public abstract class gc7 implements e.c {

    /* loaded from: classes5.dex */
    public static final class a extends rc7 {
        public final nr7 b;

        public a(nr7 nr7Var) {
            this.b = nr7Var;
        }

        @Override // o.rc7
        public void b(Throwable th) {
            this.b.onError(th);
        }

        @Override // o.rc7
        public void c(Object obj) {
            this.b.setProducer(new SingleProducer(this.b, obj));
        }
    }

    public static rc7 a(nr7 nr7Var) {
        a aVar = new a(nr7Var);
        nr7Var.add(aVar);
        return aVar;
    }
}
