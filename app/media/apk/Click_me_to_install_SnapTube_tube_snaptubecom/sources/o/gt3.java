package o;

import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* loaded from: classes5.dex */
public class gt3 extends cr5 {
    public static final a d = new a(null);
    public static final boolean e;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final gt3 a() {
            if (b()) {
                return new gt3();
            }
            return null;
        }

        public final boolean b() {
            return gt3.e;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
        if (r0.intValue() >= 9) goto L8;
     */
    static {
        /*
            o.gt3$a r0 = new o.gt3$a
            r1 = 0
            r0.<init>(r1)
            o.gt3.d = r0
            java.lang.String r0 = "java.specification.version"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            if (r0 != 0) goto L12
            r0 = r1
            goto L16
        L12:
            java.lang.Integer r0 = o.vq7.m(r0)
        L16:
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L24
            int r0 = r0.intValue()
            r1 = 9
            if (r0 < r1) goto L2c
        L22:
            r2 = 1
            goto L2c
        L24:
            java.lang.Class<javax.net.ssl.SSLSocket> r0 = javax.net.ssl.SSLSocket.class
            java.lang.String r4 = "getApplicationProtocol"
            r0.getMethod(r4, r1)     // Catch: java.lang.NoSuchMethodException -> L2c
            goto L22
        L2c:
            o.gt3.e = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.gt3.<clinit>():void");
    }

    @Override // o.cr5
    public void e(SSLSocket sSLSocket, String str, List list) {
        cr3.f(sSLSocket, "sslSocket");
        cr3.f(list, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        Object[] array = cr5.a.b(list).toArray(new String[0]);
        if (array != null) {
            sSLParameters.setApplicationProtocols((String[]) array);
            sSLSocket.setSSLParameters(sSLParameters);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @Override // o.cr5
    public String h(SSLSocket sSLSocket) {
        String applicationProtocol;
        boolean a2;
        cr3.f(sSLSocket, "sslSocket");
        try {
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
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
