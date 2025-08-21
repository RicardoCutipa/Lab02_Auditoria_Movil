package o;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
/* loaded from: classes5.dex */
public final class hc5 extends ProxySelector {
    public static final hc5 a = new hc5();

    @Override // java.net.ProxySelector
    public List select(URI uri) {
        if (uri != null) {
            return uu0.d(Proxy.NO_PROXY);
        }
        throw new IllegalArgumentException("uri must not be null".toString());
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }
}
