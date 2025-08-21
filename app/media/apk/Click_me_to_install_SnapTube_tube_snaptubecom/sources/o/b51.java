package o;

import kotlin.coroutines.CoroutineContext;
/* loaded from: classes5.dex */
public final class b51 implements c61 {
    public final CoroutineContext a;

    public b51(CoroutineContext coroutineContext) {
        this.a = coroutineContext;
    }

    @Override // o.c61
    public CoroutineContext Z() {
        return this.a;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + Z() + ')';
    }
}
