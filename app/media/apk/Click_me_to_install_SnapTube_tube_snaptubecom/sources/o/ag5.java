package o;

import java.util.concurrent.Callable;
import rx.c;
import rx.internal.producers.SingleDelayedProducer;
/* loaded from: classes5.dex */
public final class ag5 implements c.a {
    public final Callable a;

    public ag5(Callable callable) {
        this.a = callable;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(nr7Var);
        nr7Var.setProducer(singleDelayedProducer);
        try {
            singleDelayedProducer.setValue(this.a.call());
        } catch (Throwable th) {
            b62.f(th, nr7Var);
        }
    }
}
