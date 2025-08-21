package o;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public class l extends ProxySelector {
    public static final List d = Collections.singletonList(Proxy.NO_PROXY);
    public final ProxySelector a = ProxySelector.getDefault();
    public final String b;
    public final int c;

    public l(String str, int i) {
        this.b = str;
        this.c = i;
    }

    public static void a(String str, int i) {
        ProxySelector.setDefault(new l(str, i));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.a.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List select(URI uri) {
        if (uri != null) {
            if (this.b.equalsIgnoreCase(uri.getHost()) && this.c == uri.getPort()) {
                return d;
            }
            return this.a.select(uri);
        }
        throw new IllegalArgumentException("URI can't be null");
    }
}
