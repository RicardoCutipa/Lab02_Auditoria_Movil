package o;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.mozilla.javascript.Token;
/* loaded from: classes5.dex */
public final class oo0 {
    public static final oo0 A;
    public static final oo0 A0;
    public static final oo0 B;
    public static final oo0 B0;
    public static final oo0 C;
    public static final oo0 C0;
    public static final oo0 D;
    public static final oo0 D0;
    public static final oo0 E;
    public static final oo0 E0;
    public static final oo0 F;
    public static final oo0 F0;
    public static final oo0 G;
    public static final oo0 G0;
    public static final oo0 H;
    public static final oo0 H0;
    public static final oo0 I;
    public static final oo0 I0;
    public static final oo0 J;
    public static final oo0 J0;
    public static final oo0 K;
    public static final oo0 K0;
    public static final oo0 L;
    public static final oo0 L0;
    public static final oo0 M;
    public static final oo0 M0;
    public static final oo0 N;
    public static final oo0 N0;
    public static final oo0 O;
    public static final oo0 O0;
    public static final oo0 P;
    public static final oo0 P0;
    public static final oo0 Q;
    public static final oo0 Q0;
    public static final oo0 R;
    public static final oo0 R0;
    public static final oo0 S;
    public static final oo0 S0;
    public static final oo0 T;
    public static final oo0 T0;
    public static final oo0 U;
    public static final oo0 U0;
    public static final oo0 V;
    public static final oo0 V0;
    public static final oo0 W;
    public static final oo0 W0;
    public static final oo0 X;
    public static final oo0 X0;
    public static final oo0 Y;
    public static final oo0 Y0;
    public static final oo0 Z;
    public static final oo0 Z0;
    public static final oo0 a0;
    public static final oo0 a1;
    public static final b b;
    public static final oo0 b0;
    public static final oo0 b1;
    public static final Comparator c;
    public static final oo0 c0;
    public static final oo0 c1;
    public static final Map d;
    public static final oo0 d0;
    public static final oo0 d1;
    public static final oo0 e;
    public static final oo0 e0;
    public static final oo0 e1;
    public static final oo0 f;
    public static final oo0 f0;
    public static final oo0 f1;
    public static final oo0 g;
    public static final oo0 g0;
    public static final oo0 g1;
    public static final oo0 h;
    public static final oo0 h0;
    public static final oo0 h1;
    public static final oo0 i;
    public static final oo0 i0;
    public static final oo0 i1;
    public static final oo0 j;
    public static final oo0 j0;
    public static final oo0 j1;
    public static final oo0 k;
    public static final oo0 k0;
    public static final oo0 k1;
    public static final oo0 l;
    public static final oo0 l0;
    public static final oo0 l1;
    public static final oo0 m;
    public static final oo0 m0;
    public static final oo0 m1;
    public static final oo0 n;
    public static final oo0 n0;
    public static final oo0 n1;

    /* renamed from: o  reason: collision with root package name */
    public static final oo0 f620o;
    public static final oo0 o0;
    public static final oo0 o1;
    public static final oo0 p;
    public static final oo0 p0;
    public static final oo0 p1;
    public static final oo0 q;
    public static final oo0 q0;
    public static final oo0 q1;
    public static final oo0 r;
    public static final oo0 r0;
    public static final oo0 r1;
    public static final oo0 s;
    public static final oo0 s0;
    public static final oo0 s1;
    public static final oo0 t;
    public static final oo0 t0;
    public static final oo0 u;
    public static final oo0 u0;
    public static final oo0 v;
    public static final oo0 v0;
    public static final oo0 w;
    public static final oo0 w0;
    public static final oo0 x;
    public static final oo0 x0;
    public static final oo0 y;
    public static final oo0 y0;
    public static final oo0 z;
    public static final oo0 z0;
    public final String a;

    /* loaded from: classes5.dex */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(String str, String str2) {
            cr3.f(str, "a");
            cr3.f(str2, "b");
            int min = Math.min(str.length(), str2.length());
            for (int i = 4; i < min; i++) {
                char charAt = str.charAt(i);
                char charAt2 = str2.charAt(i);
                if (charAt != charAt2) {
                    if (cr3.h(charAt, charAt2) < 0) {
                        return -1;
                    }
                    return 1;
                }
            }
            int length = str.length();
            int length2 = str2.length();
            if (length != length2) {
                if (length < length2) {
                    return -1;
                }
                return 1;
            }
            return 0;
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public final synchronized oo0 b(String str) {
            oo0 oo0Var;
            try {
                cr3.f(str, "javaName");
                oo0Var = (oo0) oo0.d.get(str);
                if (oo0Var == null) {
                    oo0Var = (oo0) oo0.d.get(e(str));
                    if (oo0Var == null) {
                        oo0Var = new oo0(str, null);
                    }
                    oo0.d.put(str, oo0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
            return oo0Var;
        }

        public final Comparator c() {
            return oo0.c;
        }

        public final oo0 d(String str, int i) {
            oo0 oo0Var = new oo0(str, null);
            oo0.d.put(str, oo0Var);
            return oo0Var;
        }

        public final String e(String str) {
            if (wq7.M(str, "TLS_", false, 2, null)) {
                String substring = str.substring(4);
                cr3.e(substring, "this as java.lang.String).substring(startIndex)");
                return cr3.o("SSL_", substring);
            } else if (wq7.M(str, "SSL_", false, 2, null)) {
                String substring2 = str.substring(4);
                cr3.e(substring2, "this as java.lang.String).substring(startIndex)");
                return cr3.o("TLS_", substring2);
            } else {
                return str;
            }
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    static {
        b bVar = new b(null);
        b = bVar;
        c = new a();
        d = new LinkedHashMap();
        e = bVar.d("SSL_RSA_WITH_NULL_MD5", 1);
        f = bVar.d("SSL_RSA_WITH_NULL_SHA", 2);
        g = bVar.d("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
        h = bVar.d("SSL_RSA_WITH_RC4_128_MD5", 4);
        i = bVar.d("SSL_RSA_WITH_RC4_128_SHA", 5);
        j = bVar.d("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
        k = bVar.d("SSL_RSA_WITH_DES_CBC_SHA", 9);
        l = bVar.d("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
        m = bVar.d("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
        n = bVar.d("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
        f620o = bVar.d("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
        p = bVar.d("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
        q = bVar.d("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
        r = bVar.d("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
        s = bVar.d("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
        t = bVar.d("SSL_DH_anon_WITH_RC4_128_MD5", 24);
        u = bVar.d("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
        v = bVar.d("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
        w = bVar.d("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
        x = bVar.d("TLS_KRB5_WITH_DES_CBC_SHA", 30);
        y = bVar.d("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
        z = bVar.d("TLS_KRB5_WITH_RC4_128_SHA", 32);
        A = bVar.d("TLS_KRB5_WITH_DES_CBC_MD5", 34);
        B = bVar.d("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
        C = bVar.d("TLS_KRB5_WITH_RC4_128_MD5", 36);
        D = bVar.d("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
        E = bVar.d("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
        F = bVar.d("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
        G = bVar.d("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
        H = bVar.d("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
        I = bVar.d("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
        J = bVar.d("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
        K = bVar.d("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
        L = bVar.d("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
        M = bVar.d("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
        N = bVar.d("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
        O = bVar.d("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
        P = bVar.d("TLS_RSA_WITH_NULL_SHA256", 59);
        Q = bVar.d("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
        R = bVar.d("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
        S = bVar.d("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
        T = bVar.d("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
        U = bVar.d("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
        V = bVar.d("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
        W = bVar.d("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
        X = bVar.d("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
        Y = bVar.d("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
        Z = bVar.d("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
        a0 = bVar.d("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
        b0 = bVar.d("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);
        c0 = bVar.d("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);
        d0 = bVar.d("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
        e0 = bVar.d("TLS_PSK_WITH_RC4_128_SHA", 138);
        f0 = bVar.d("TLS_PSK_WITH_3DES_EDE_CBC_SHA", Token.USE_STACK);
        g0 = bVar.d("TLS_PSK_WITH_AES_128_CBC_SHA", 140);
        h0 = bVar.d("TLS_PSK_WITH_AES_256_CBC_SHA", Token.SETELEM_OP);
        i0 = bVar.d("TLS_RSA_WITH_SEED_CBC_SHA", 150);
        j0 = bVar.d("TLS_RSA_WITH_AES_128_GCM_SHA256", Token.SETCONST);
        k0 = bVar.d("TLS_RSA_WITH_AES_256_GCM_SHA384", Token.SETCONSTVAR);
        l0 = bVar.d("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", Token.ARRAYCOMP);
        m0 = bVar.d("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", Token.LETEXPR);
        n0 = bVar.d("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", Token.COMMENT);
        o0 = bVar.d("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", Token.GENEXPR);
        p0 = bVar.d("TLS_DH_anon_WITH_AES_128_GCM_SHA256", Token.YIELD_STAR);
        q0 = bVar.d("TLS_DH_anon_WITH_AES_256_GCM_SHA384", Token.LAST_TOKEN);
        r0 = bVar.d("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
        s0 = bVar.d("TLS_FALLBACK_SCSV", 22016);
        t0 = bVar.d("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
        u0 = bVar.d("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
        v0 = bVar.d("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
        w0 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
        x0 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
        y0 = bVar.d("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
        z0 = bVar.d("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
        A0 = bVar.d("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
        B0 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
        C0 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
        D0 = bVar.d("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
        E0 = bVar.d("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
        F0 = bVar.d("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
        G0 = bVar.d("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
        H0 = bVar.d("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
        I0 = bVar.d("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
        J0 = bVar.d("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
        K0 = bVar.d("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
        L0 = bVar.d("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
        M0 = bVar.d("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
        N0 = bVar.d("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
        O0 = bVar.d("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
        P0 = bVar.d("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
        Q0 = bVar.d("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
        R0 = bVar.d("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
        S0 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
        T0 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
        U0 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
        V0 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
        W0 = bVar.d("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
        X0 = bVar.d("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
        Y0 = bVar.d("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
        Z0 = bVar.d("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
        a1 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
        b1 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
        c1 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
        d1 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
        e1 = bVar.d("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
        f1 = bVar.d("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
        g1 = bVar.d("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
        h1 = bVar.d("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
        i1 = bVar.d("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
        j1 = bVar.d("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
        k1 = bVar.d("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
        l1 = bVar.d("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
        m1 = bVar.d("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
        n1 = bVar.d("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
        o1 = bVar.d("TLS_AES_128_GCM_SHA256", 4865);
        p1 = bVar.d("TLS_AES_256_GCM_SHA384", 4866);
        q1 = bVar.d("TLS_CHACHA20_POLY1305_SHA256", 4867);
        r1 = bVar.d("TLS_AES_128_CCM_SHA256", 4868);
        s1 = bVar.d("TLS_AES_128_CCM_8_SHA256", 4869);
    }

    public /* synthetic */ oo0(String str, nf1 nf1Var) {
        this(str);
    }

    public final String c() {
        return this.a;
    }

    public String toString() {
        return this.a;
    }

    public oo0(String str) {
        this.a = str;
    }
}
