package rx.internal.operators;

import java.util.concurrent.atomic.AtomicInteger;
import o.l21;
import o.nr7;
import o.pr7;
import o.w3;
import rx.c;
/* loaded from: classes5.dex */
public final class OnSubscribeAutoConnect<T> extends AtomicInteger implements c.a {
    final w3 connection;
    final int numberOfSubscribers;
    final l21 source;

    public OnSubscribeAutoConnect(l21 l21Var, int i, w3 w3Var) {
        if (i > 0) {
            this.source = l21Var;
            this.numberOfSubscribers = i;
            this.connection = w3Var;
            return;
        }
        throw new IllegalArgumentException("numberOfSubscribers > 0 required");
    }

    @Override // o.w3
    public void call(nr7 nr7Var) {
        this.source.R0(pr7.c(nr7Var));
        if (incrementAndGet() == this.numberOfSubscribers) {
            this.source.Z0(this.connection);
        }
    }
}
