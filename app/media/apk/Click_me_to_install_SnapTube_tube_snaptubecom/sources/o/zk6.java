package o;

import kotlinx.coroutines.CoroutineDispatcher;
/* loaded from: classes5.dex */
public final class zk6 implements Runnable {
    public final CoroutineDispatcher a;
    public final jh0 b;

    public zk6(CoroutineDispatcher coroutineDispatcher, jh0 jh0Var) {
        this.a = coroutineDispatcher;
        this.b = jh0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.B(this.a, dd8.a);
    }
}
