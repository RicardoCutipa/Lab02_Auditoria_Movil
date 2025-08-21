package o;

import java.io.Closeable;
/* loaded from: classes5.dex */
public interface bi7 extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    long read(qd0 qd0Var, long j);

    l38 timeout();
}
