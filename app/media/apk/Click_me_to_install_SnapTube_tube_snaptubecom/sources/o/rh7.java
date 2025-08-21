package o;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
/* loaded from: classes5.dex */
public final class rh7 extends av {
    public final Socket m;

    public rh7(Socket socket) {
        cr3.f(socket, "socket");
        this.m = socket;
    }

    @Override // o.av
    public IOException v(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(PubnativeInsightCrashModel.ERROR_TIMEOUT);
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // o.av
    public void z() {
        Logger logger;
        Logger logger2;
        try {
            this.m.close();
        } catch (AssertionError e) {
            if (se5.e(e)) {
                logger2 = te5.a;
                logger2.log(Level.WARNING, cr3.o("Failed to close timed out socket ", this.m), (Throwable) e);
                return;
            }
            throw e;
        } catch (Exception e2) {
            logger = te5.a;
            logger.log(Level.WARNING, cr3.o("Failed to close timed out socket ", this.m), (Throwable) e2);
        }
    }
}
