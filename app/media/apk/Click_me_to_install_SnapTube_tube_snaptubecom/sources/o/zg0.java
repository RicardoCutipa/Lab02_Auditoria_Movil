package o;

import java.util.concurrent.Future;
/* loaded from: classes5.dex */
public final class zg0 extends ah0 {
    public final Future a;

    public zg0(Future future) {
        this.a = future;
    }

    @Override // o.bh0
    public void a(Throwable th) {
        if (th != null) {
            this.a.cancel(false);
        }
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return dd8.a;
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.a + ']';
    }
}
