package o;

import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* loaded from: classes5.dex */
public final class ah implements qh7 {
    public static final a a = new a(null);

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final qh7 a() {
            if (b()) {
                return new ah();
            }
            return null;
        }

        public final boolean b() {
            if (cr5.a.h() && Build.VERSION.SDK_INT >= 29) {
                return true;
            }
            return false;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.qh7
    public boolean a(SSLSocket sSLSocket) {
        boolean isSupportedSocket;
        cr3.f(sSLSocket, "sslSocket");
        isSupportedSocket = SSLSockets.isSupportedSocket(sSLSocket);
        return isSupportedSocket;
    }

    @Override // o.qh7
    public String b(SSLSocket sSLSocket) {
        String applicationProtocol;
        boolean a2;
        cr3.f(sSLSocket, "sslSocket");
        applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null) {
            a2 = true;
        } else {
            a2 = cr3.a(applicationProtocol, "");
        }
        if (a2) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // o.qh7
    public void c(SSLSocket sSLSocket, String str, List list) {
        cr3.f(sSLSocket, "sslSocket");
        cr3.f(list, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            Object[] array = cr5.a.b(list).toArray(new String[0]);
            if (array != null) {
                sSLParameters.setApplicationProtocols((String[]) array);
                sSLSocket.setSSLParameters(sSLParameters);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }

    @Override // o.qh7
    public boolean isSupported() {
        return a.b();
    }
}
