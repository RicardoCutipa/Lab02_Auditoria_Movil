package o;

import java.util.List;
import javax.net.ssl.SSLSocket;
import o.ti1;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
/* loaded from: classes5.dex */
public final class kc0 implements qh7 {
    public static final b a = new b(null);
    public static final ti1.a b = new a();

    /* loaded from: classes5.dex */
    public static final class a implements ti1.a {
        @Override // o.ti1.a
        public boolean a(SSLSocket sSLSocket) {
            cr3.f(sSLSocket, "sslSocket");
            jc0.e.b();
            return false;
        }

        @Override // o.ti1.a
        public qh7 b(SSLSocket sSLSocket) {
            cr3.f(sSLSocket, "sslSocket");
            return new kc0();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public final ti1.a a() {
            return kc0.b;
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.qh7
    public boolean a(SSLSocket sSLSocket) {
        cr3.f(sSLSocket, "sslSocket");
        return false;
    }

    @Override // o.qh7
    public String b(SSLSocket sSLSocket) {
        boolean a2;
        cr3.f(sSLSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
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
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            Object[] array = cr5.a.b(list).toArray(new String[0]);
            if (array != null) {
                parameters.setApplicationProtocols((String[]) array);
                bCSSLSocket.setParameters(parameters);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
    }

    @Override // o.qh7
    public boolean isSupported() {
        return jc0.e.b();
    }
}
