package d4;

import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: BasicIntQueueDisposable.java */
/* loaded from: classes.dex */
public abstract class b<T> extends AtomicInteger implements c4.b<T> {
    @Override // c4.f
    public final boolean offer(T t6) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
