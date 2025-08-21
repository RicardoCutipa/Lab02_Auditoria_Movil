package q5;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
/* compiled from: Okio.java */
/* loaded from: classes.dex */
public final class o extends c {

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ Socket f4159k;

    public o(Socket socket) {
        this.f4159k = socket;
    }

    @Override // q5.c
    public final IOException m(@Nullable IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // q5.c
    public final void n() {
        boolean z5;
        try {
            this.f4159k.close();
        } catch (AssertionError e) {
            if (e.getCause() != null && e.getMessage() != null && e.getMessage().contains("getsockname failed")) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                Logger logger = p.f4160a;
                Level level = Level.WARNING;
                StringBuilder c6 = c.b.c("Failed to close timed out socket ");
                c6.append(this.f4159k);
                logger.log(level, c6.toString(), (Throwable) e);
                return;
            }
            throw e;
        } catch (Exception e6) {
            Logger logger2 = p.f4160a;
            Level level2 = Level.WARNING;
            StringBuilder c7 = c.b.c("Failed to close timed out socket ");
            c7.append(this.f4159k);
            logger2.log(level2, c7.toString(), (Throwable) e6);
        }
    }
}
