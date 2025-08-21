package okhttp3;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.b;
import o.cr3;
import o.i14;
import o.nf1;
import o.oo0;
import o.si8;
import o.tu2;
import o.vu0;
import o.wu0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class Handshake {
    public static final Companion e = new Companion(null);
    public final TlsVersion a;
    public final oo0 b;
    public final List c;
    public final i14 d;

    /* loaded from: classes5.dex */
    public static final class Companion {
        public Companion() {
        }

        public final Handshake a(SSLSession sSLSession) {
            boolean a;
            final List j;
            cr3.f(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite != null) {
                if (cr3.a(cipherSuite, "TLS_NULL_WITH_NULL_NULL")) {
                    a = true;
                } else {
                    a = cr3.a(cipherSuite, "SSL_NULL_WITH_NULL_NULL");
                }
                if (!a) {
                    oo0 b = oo0.b.b(cipherSuite);
                    String protocol = sSLSession.getProtocol();
                    if (protocol != null) {
                        if (!cr3.a("NONE", protocol)) {
                            TlsVersion a2 = TlsVersion.Companion.a(protocol);
                            try {
                                j = c(sSLSession.getPeerCertificates());
                            } catch (SSLPeerUnverifiedException unused) {
                                j = vu0.j();
                            }
                            return new Handshake(a2, b, c(sSLSession.getLocalCertificates()), new tu2() { // from class: okhttp3.Handshake$Companion$handshake$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }

                                @Override // o.tu2
                                @NotNull
                                public final List<Certificate> invoke() {
                                    return j;
                                }
                            });
                        }
                        throw new IOException("tlsVersion == NONE");
                    }
                    throw new IllegalStateException("tlsVersion == null".toString());
                }
                throw new IOException(cr3.o("cipherSuite == ", cipherSuite));
            }
            throw new IllegalStateException("cipherSuite == null".toString());
        }

        public final Handshake b(TlsVersion tlsVersion, oo0 oo0Var, List list, List list2) {
            cr3.f(tlsVersion, "tlsVersion");
            cr3.f(oo0Var, "cipherSuite");
            cr3.f(list, "peerCertificates");
            cr3.f(list2, "localCertificates");
            final List V = si8.V(list);
            return new Handshake(tlsVersion, oo0Var, si8.V(list2), new tu2() { // from class: okhttp3.Handshake$Companion$get$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final List<Certificate> invoke() {
                    return V;
                }
            });
        }

        public final List c(Certificate[] certificateArr) {
            if (certificateArr != null) {
                return si8.w(Arrays.copyOf(certificateArr, certificateArr.length));
            }
            return vu0.j();
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public Handshake(TlsVersion tlsVersion, oo0 oo0Var, List list, final tu2 tu2Var) {
        cr3.f(tlsVersion, "tlsVersion");
        cr3.f(oo0Var, "cipherSuite");
        cr3.f(list, "localCertificates");
        cr3.f(tu2Var, "peerCertificatesFn");
        this.a = tlsVersion;
        this.b = oo0Var;
        this.c = list;
        this.d = b.b(new tu2() { // from class: okhttp3.Handshake$peerCertificates$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final List<Certificate> invoke() {
                try {
                    return (List) tu2.this.invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return vu0.j();
                }
            }
        });
    }

    public final oo0 a() {
        return this.b;
    }

    public final String b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        cr3.e(type, "type");
        return type;
    }

    public final List c() {
        return this.c;
    }

    public final List d() {
        return (List) this.d.getValue();
    }

    public final TlsVersion e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Handshake) {
            Handshake handshake = (Handshake) obj;
            if (handshake.a == this.a && cr3.a(handshake.b, this.b) && cr3.a(handshake.d(), d()) && cr3.a(handshake.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + d().hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        List<Certificate> d = d();
        ArrayList arrayList = new ArrayList(wu0.t(d, 10));
        for (Certificate certificate : d) {
            arrayList.add(b(certificate));
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{tlsVersion=");
        sb.append(this.a);
        sb.append(" cipherSuite=");
        sb.append(this.b);
        sb.append(" peerCertificates=");
        sb.append(obj);
        sb.append(" localCertificates=");
        List<Certificate> list = this.c;
        ArrayList arrayList2 = new ArrayList(wu0.t(list, 10));
        for (Certificate certificate2 : list) {
            arrayList2.add(b(certificate2));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
