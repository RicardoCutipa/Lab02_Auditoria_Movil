package o;

import java.io.Closeable;
import java.io.Flushable;
/* loaded from: classes5.dex */
public interface zc7 extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    void s(qd0 qd0Var, long j);

    l38 timeout();
}
