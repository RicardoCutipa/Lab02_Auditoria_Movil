package o;

import java.io.Closeable;
import kotlin.coroutines.CoroutineContext;
/* loaded from: classes.dex */
public final class au0 implements Closeable, c61 {
    public final CoroutineContext a;

    public au0(CoroutineContext coroutineContext) {
        cr3.f(coroutineContext, "context");
        this.a = coroutineContext;
    }

    @Override // o.c61
    public CoroutineContext Z() {
        return this.a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        vt3.d(Z(), null, 1, null);
    }
}
