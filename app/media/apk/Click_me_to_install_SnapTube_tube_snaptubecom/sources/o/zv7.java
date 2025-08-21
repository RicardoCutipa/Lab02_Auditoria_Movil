package o;

import android.net.SSLCertificateSocketFactory;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Arrays;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import org.apache.http.conn.scheme.LayeredSocketFactory;
import org.apache.http.params.HttpParams;
/* loaded from: classes4.dex */
public class zv7 implements LayeredSocketFactory {
    public static final String c = "zv7";
    public final boolean a;
    public SSLCertificateSocketFactory b;

    public zv7() {
        this(false, 20000);
    }

    public final Socket a(Socket socket, String str) {
        String arrays;
        if (socket != null && (socket instanceof SSLSocket)) {
            SSLSocket sSLSocket = (SSLSocket) socket;
            if (this.a) {
                this.b.setTrustManagers(new TrustManager[]{new ii3()});
            }
            String[] supportedProtocols = sSLSocket.getSupportedProtocols();
            sSLSocket.setEnabledProtocols(supportedProtocols);
            String str2 = c;
            StringBuilder sb = new StringBuilder();
            sb.append("enabled supported protocols: ");
            if (supportedProtocols == null) {
                arrays = null;
            } else {
                arrays = Arrays.toString(supportedProtocols);
            }
            sb.append(arrays);
            ProductionEnv.debugLog(str2, sb.toString());
            if (!TextUtils.isEmpty(str)) {
                this.b.setHostname(sSLSocket, str);
            }
        }
        return socket;
    }

    @Override // org.apache.http.conn.scheme.SocketFactory
    public Socket connectSocket(Socket socket, String str, int i, InetAddress inetAddress, int i2, HttpParams httpParams) {
        String str2 = c;
        ProductionEnv.debugLog(str2, "createSocket socket: " + socket + " host: " + str + " port: " + i + " localPort: " + i2 + " params: " + httpParams);
        return a(this.b.createSocket(str, i, inetAddress, i2), str);
    }

    @Override // org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() {
        ProductionEnv.debugLog(c, "createSocket ### ");
        return a(this.b.createSocket(), null);
    }

    @Override // org.apache.http.conn.scheme.SocketFactory
    public boolean isSecure(Socket socket) {
        String str = c;
        ProductionEnv.debugLog(str, "isSecure socket: " + socket);
        if (socket instanceof SSLSocket) {
            return socket.isConnected();
        }
        return false;
    }

    public zv7(boolean z, int i) {
        this.a = z;
        this.b = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(i);
    }

    @Override // org.apache.http.conn.scheme.LayeredSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) {
        String str2 = c;
        ProductionEnv.debugLog(str2, "createSocket plainSocket: " + socket + ", host: " + str + ", port: " + i + ", autoClose: " + z);
        if (z) {
            socket.close();
        }
        return a(this.b.createSocket(InetAddress.getByName(str), i), str);
    }
}
