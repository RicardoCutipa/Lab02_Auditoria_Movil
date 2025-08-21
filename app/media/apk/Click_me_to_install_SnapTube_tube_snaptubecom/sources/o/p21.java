package o;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.collections.CollectionsKt___CollectionsKt;
import okhttp3.TlsVersion;
/* loaded from: classes5.dex */
public final class p21 {
    public static final b e = new b(null);
    public static final oo0[] f;
    public static final oo0[] g;
    public static final p21 h;
    public static final p21 i;
    public static final p21 j;
    public static final p21 k;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    static {
        oo0 oo0Var = oo0.o1;
        oo0 oo0Var2 = oo0.p1;
        oo0 oo0Var3 = oo0.q1;
        oo0 oo0Var4 = oo0.a1;
        oo0 oo0Var5 = oo0.e1;
        oo0 oo0Var6 = oo0.b1;
        oo0 oo0Var7 = oo0.f1;
        oo0 oo0Var8 = oo0.l1;
        oo0 oo0Var9 = oo0.k1;
        oo0[] oo0VarArr = {oo0Var, oo0Var2, oo0Var3, oo0Var4, oo0Var5, oo0Var6, oo0Var7, oo0Var8, oo0Var9};
        f = oo0VarArr;
        oo0[] oo0VarArr2 = {oo0Var, oo0Var2, oo0Var3, oo0Var4, oo0Var5, oo0Var6, oo0Var7, oo0Var8, oo0Var9, oo0.L0, oo0.M0, oo0.j0, oo0.k0, oo0.H, oo0.L, oo0.l};
        g = oo0VarArr2;
        a c = new a(true).c((oo0[]) Arrays.copyOf(oo0VarArr, oo0VarArr.length));
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        h = c.j(tlsVersion, tlsVersion2).h(true).a();
        i = new a(true).c((oo0[]) Arrays.copyOf(oo0VarArr2, oo0VarArr2.length)).j(tlsVersion, tlsVersion2).h(true).a();
        j = new a(true).c((oo0[]) Arrays.copyOf(oo0VarArr2, oo0VarArr2.length)).j(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).h(true).a();
        k = new a(false).a();
    }

    public p21(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final void c(SSLSocket sSLSocket, boolean z) {
        cr3.f(sSLSocket, "sslSocket");
        p21 g2 = g(sSLSocket, z);
        if (g2.i() != null) {
            sSLSocket.setEnabledProtocols(g2.d);
        }
        if (g2.d() != null) {
            sSLSocket.setEnabledCipherSuites(g2.c);
        }
    }

    public final List d() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(oo0.b.b(str));
        }
        return CollectionsKt___CollectionsKt.J0(arrayList);
    }

    public final boolean e(SSLSocket sSLSocket) {
        cr3.f(sSLSocket, "socket");
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !si8.u(strArr, sSLSocket.getEnabledProtocols(), fx0.b())) {
            return false;
        }
        String[] strArr2 = this.c;
        if (strArr2 != null && !si8.u(strArr2, sSLSocket.getEnabledCipherSuites(), oo0.b.c())) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p21)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z = this.a;
        p21 p21Var = (p21) obj;
        if (z != p21Var.a) {
            return false;
        }
        if (z && (!Arrays.equals(this.c, p21Var.c) || !Arrays.equals(this.d, p21Var.d) || this.b != p21Var.b)) {
            return false;
        }
        return true;
    }

    public final boolean f() {
        return this.a;
    }

    public final p21 g(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        if (this.c != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            cr3.e(enabledCipherSuites2, "sslSocket.enabledCipherSuites");
            enabledCipherSuites = si8.E(enabledCipherSuites2, this.c, oo0.b.c());
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.d != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            cr3.e(enabledProtocols2, "sslSocket.enabledProtocols");
            enabledProtocols = si8.E(enabledProtocols2, this.d, fx0.b());
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        cr3.e(supportedCipherSuites, "supportedCipherSuites");
        int x = si8.x(supportedCipherSuites, "TLS_FALLBACK_SCSV", oo0.b.c());
        if (z && x != -1) {
            cr3.e(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[x];
            cr3.e(str, "supportedCipherSuites[indexOfFallbackScsv]");
            enabledCipherSuites = si8.o(enabledCipherSuites, str);
        }
        a aVar = new a(this);
        cr3.e(enabledCipherSuites, "cipherSuitesIntersection");
        a b2 = aVar.b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        cr3.e(enabledProtocols, "tlsVersionsIntersection");
        return b2.i((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length)).a();
    }

    public final boolean h() {
        return this.b;
    }

    public int hashCode() {
        int hashCode;
        if (this.a) {
            String[] strArr = this.c;
            int i2 = 0;
            if (strArr == null) {
                hashCode = 0;
            } else {
                hashCode = Arrays.hashCode(strArr);
            }
            int i3 = (527 + hashCode) * 31;
            String[] strArr2 = this.d;
            if (strArr2 != null) {
                i2 = Arrays.hashCode(strArr2);
            }
            return ((i3 + i2) * 31) + (!this.b ? 1 : 0);
        }
        return 17;
    }

    public final List i() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(TlsVersion.Companion.a(str));
        }
        return CollectionsKt___CollectionsKt.J0(arrayList);
    }

    public String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + ((Object) Objects.toString(d(), "[all enabled]")) + ", tlsVersions=" + ((Object) Objects.toString(i(), "[all enabled]")) + ", supportsTlsExtensions=" + this.b + ')';
    }

    /* loaded from: classes5.dex */
    public static final class a {
        public boolean a;
        public String[] b;
        public String[] c;
        public boolean d;

        public a(boolean z) {
            this.a = z;
        }

        public final p21 a() {
            return new p21(this.a, this.d, this.b, this.c);
        }

        public final a b(String... strArr) {
            boolean z;
            cr3.f(strArr, "cipherSuites");
            if (d()) {
                if (strArr.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    e((String[]) strArr.clone());
                    return this;
                }
                throw new IllegalArgumentException("At least one cipher suite is required".toString());
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        public final a c(oo0... oo0VarArr) {
            cr3.f(oo0VarArr, "cipherSuites");
            if (d()) {
                ArrayList arrayList = new ArrayList(oo0VarArr.length);
                for (oo0 oo0Var : oo0VarArr) {
                    arrayList.add(oo0Var.c());
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    return b((String[]) Arrays.copyOf(strArr, strArr.length));
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        public final boolean d() {
            return this.a;
        }

        public final void e(String[] strArr) {
            this.b = strArr;
        }

        public final void f(boolean z) {
            this.d = z;
        }

        public final void g(String[] strArr) {
            this.c = strArr;
        }

        public final a h(boolean z) {
            if (d()) {
                f(z);
                return this;
            }
            throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
        }

        public final a i(String... strArr) {
            boolean z;
            cr3.f(strArr, "tlsVersions");
            if (d()) {
                if (strArr.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    g((String[]) strArr.clone());
                    return this;
                }
                throw new IllegalArgumentException("At least one TLS version is required".toString());
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }

        public final a j(TlsVersion... tlsVersionArr) {
            cr3.f(tlsVersionArr, "tlsVersions");
            if (d()) {
                ArrayList arrayList = new ArrayList(tlsVersionArr.length);
                for (TlsVersion tlsVersion : tlsVersionArr) {
                    arrayList.add(tlsVersion.javaName());
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    return i((String[]) Arrays.copyOf(strArr, strArr.length));
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }

        public a(p21 p21Var) {
            cr3.f(p21Var, "connectionSpec");
            this.a = p21Var.f();
            this.b = p21Var.c;
            this.c = p21Var.d;
            this.d = p21Var.h();
        }
    }
}
