package o;

import android.content.Context;
import java.io.Closeable;
/* loaded from: classes2.dex */
public abstract class e98 implements Closeable {

    /* loaded from: classes2.dex */
    public interface a {
        a a(Context context);

        e98 build();
    }

    public abstract n52 a();

    public abstract d98 b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }
}
