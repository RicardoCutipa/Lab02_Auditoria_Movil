package g5;

import java.io.Closeable;
import javax.annotation.Nullable;
/* compiled from: ResponseBody.java */
/* loaded from: classes.dex */
public abstract class d0 implements Closeable {
    public abstract long a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        h5.c.d(u());
    }

    @Nullable
    public abstract s m();

    public abstract q5.f u();
}
