package q5;

import java.io.Closeable;
import java.io.Flushable;
/* compiled from: Sink.java */
/* loaded from: classes.dex */
public interface v extends Closeable, Flushable {
    x c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void d(d dVar, long j6);

    void flush();
}
