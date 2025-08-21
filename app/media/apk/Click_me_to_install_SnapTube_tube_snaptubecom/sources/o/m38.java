package o;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.TimeoutKt;
/* loaded from: classes5.dex */
public final class m38 extends fv6 implements Runnable {
    public final long d;

    public m38(long j, Continuation continuation) {
        super(continuation.getContext(), continuation);
        this.d = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        O(TimeoutKt.a(this.d, this));
    }

    @Override // o.g0, o.xt3
    public String y0() {
        return super.y0() + "(timeMillis=" + this.d + ')';
    }
}
