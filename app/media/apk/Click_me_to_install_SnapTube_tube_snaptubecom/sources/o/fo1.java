package o;

import java.util.concurrent.Future;
/* loaded from: classes5.dex */
public final class fo1 implements go1 {
    public final Future a;

    public fo1(Future future) {
        this.a = future;
    }

    @Override // o.go1
    public void dispose() {
        this.a.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
