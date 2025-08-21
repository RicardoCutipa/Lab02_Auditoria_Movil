package o;

import java.util.concurrent.CancellationException;
/* loaded from: classes5.dex */
public abstract class d62 {
    public static final CancellationException a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }
}
