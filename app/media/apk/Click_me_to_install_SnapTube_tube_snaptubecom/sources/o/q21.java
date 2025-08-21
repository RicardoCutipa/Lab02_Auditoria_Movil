package o;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
/* loaded from: classes5.dex */
public final class q21 {
    public final List a;
    public int b;
    public boolean c;
    public boolean d;

    public q21(List list) {
        cr3.f(list, "connectionSpecs");
        this.a = list;
    }

    public final p21 a(SSLSocket sSLSocket) {
        p21 p21Var;
        cr3.f(sSLSocket, "sslSocket");
        int i = this.b;
        int size = this.a.size();
        while (true) {
            if (i < size) {
                int i2 = i + 1;
                p21Var = (p21) this.a.get(i);
                if (p21Var.e(sSLSocket)) {
                    this.b = i2;
                    break;
                }
                i = i2;
            } else {
                p21Var = null;
                break;
            }
        }
        if (p21Var != null) {
            this.c = c(sSLSocket);
            p21Var.c(sSLSocket, this.d);
            return p21Var;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unable to find acceptable protocols. isFallback=");
        sb.append(this.d);
        sb.append(", modes=");
        sb.append(this.a);
        sb.append(", supported protocols=");
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        cr3.c(enabledProtocols);
        String arrays = Arrays.toString(enabledProtocols);
        cr3.e(arrays, "toString(this)");
        sb.append(arrays);
        throw new UnknownServiceException(sb.toString());
    }

    public final boolean b(IOException iOException) {
        cr3.f(iOException, "e");
        this.d = true;
        if (this.c && !(iOException instanceof ProtocolException) && !(iOException instanceof InterruptedIOException) && ((!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException) && (iOException instanceof SSLException))) {
            return true;
        }
        return false;
    }

    public final boolean c(SSLSocket sSLSocket) {
        int i = this.b;
        int size = this.a.size();
        while (i < size) {
            int i2 = i + 1;
            if (((p21) this.a.get(i)).e(sSLSocket)) {
                return true;
            }
            i = i2;
        }
        return false;
    }
}
