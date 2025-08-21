package o;

import java.util.concurrent.CancellationException;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class tk0 {
    public static final void a(fd6 fd6Var, Throwable th) {
        CancellationException cancellationException = null;
        if (th != null) {
            if (th instanceof CancellationException) {
                cancellationException = (CancellationException) th;
            }
            if (cancellationException == null) {
                cancellationException = d62.a("Channel was consumed, consumer had failed", th);
            }
        }
        fd6Var.b(cancellationException);
    }
}
