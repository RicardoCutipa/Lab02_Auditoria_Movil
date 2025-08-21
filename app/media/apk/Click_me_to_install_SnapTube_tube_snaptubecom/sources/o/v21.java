package o;

import java.util.List;
import javax.net.ssl.SSLSocket;
import o.ti1;
import org.conscrypt.Conscrypt;
/* loaded from: classes5.dex */
public final class v21 implements qh7 {
    public static final b a = new b(null);
    public static final ti1.a b = new a();

    /* loaded from: classes5.dex */
    public static final class a implements ti1.a {
        @Override // o.ti1.a
        public boolean a(SSLSocket sSLSocket) {
            cr3.f(sSLSocket, "sslSocket");
            if (u21.e.c() && Conscrypt.isConscrypt(sSLSocket)) {
                return true;
            }
            return false;
        }

        @Override // o.ti1.a
        public qh7 b(SSLSocket sSLSocket) {
            cr3.f(sSLSocket, "sslSocket");
            return new v21();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public final ti1.a a() {
            return v21.b;
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.qh7
    public boolean a(SSLSocket sSLSocket) {
        cr3.f(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // o.qh7
    public String b(SSLSocket sSLSocket) {
        cr3.f(sSLSocket, "sslSocket");
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // o.qh7
    public void c(SSLSocket sSLSocket, String str, List list) {
        cr3.f(sSLSocket, "sslSocket");
        cr3.f(list, "protocols");
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Object[] array = cr5.a.b(list).toArray(new String[0]);
            if (array != null) {
                Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
    }

    @Override // o.qh7
    public boolean isSupported() {
        return u21.e.c();
    }
}
