package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.j58;
import o.nf1;
import o.tj0;
import o.tu2;
import o.vu0;
import o.wu0;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class CertificatePinner {
    public static final b c = new b(null);
    public static final CertificatePinner d = new a().a();
    public final Set a;
    public final tj0 b;

    /* loaded from: classes5.dex */
    public static final class a {
        public final List a = new ArrayList();

        public final CertificatePinner a() {
            return new CertificatePinner(CollectionsKt___CollectionsKt.O0(this.a), null, 2, null);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public final String a(Certificate certificate) {
            cr3.f(certificate, "certificate");
            if (certificate instanceof X509Certificate) {
                return cr3.o("sha256/", b((X509Certificate) certificate).base64());
            }
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
        }

        public final ByteString b(X509Certificate x509Certificate) {
            cr3.f(x509Certificate, "<this>");
            ByteString.a aVar = ByteString.Companion;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            cr3.e(encoded, "publicKey.encoded");
            return ByteString.a.h(aVar, encoded, 0, 0, 3, null).sha256();
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    public CertificatePinner(Set set, tj0 tj0Var) {
        cr3.f(set, "pins");
        this.a = set;
        this.b = tj0Var;
    }

    public final void a(final String str, final List list) {
        cr3.f(str, "hostname");
        cr3.f(list, "peerCertificates");
        b(str, new tu2() { // from class: okhttp3.CertificatePinner$check$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final List<X509Certificate> invoke() {
                tj0 d2 = CertificatePinner.this.d();
                List<Certificate> a2 = d2 == null ? null : d2.a(list, str);
                if (a2 == null) {
                    a2 = list;
                }
                ArrayList arrayList = new ArrayList(wu0.t(a2, 10));
                for (Certificate certificate : a2) {
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            }
        });
    }

    public final void b(String str, tu2 tu2Var) {
        cr3.f(str, "hostname");
        cr3.f(tu2Var, "cleanedPeerCertificatesFn");
        List<Object> c2 = c(str);
        if (c2.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) tu2Var.invoke();
        for (X509Certificate x509Certificate : list) {
            Iterator it2 = c2.iterator();
            if (it2.hasNext()) {
                j58.a(it2.next());
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb.append("\n    ");
            sb.append(c.a(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        for (Object obj : c2) {
            j58.a(obj);
            sb.append("\n    ");
            sb.append((Object) null);
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(sb2);
    }

    public final List c(String str) {
        cr3.f(str, "hostname");
        Set set = this.a;
        List j = vu0.j();
        Iterator it2 = set.iterator();
        if (!it2.hasNext()) {
            return j;
        }
        j58.a(it2.next());
        throw null;
    }

    public final tj0 d() {
        return this.b;
    }

    public final CertificatePinner e(tj0 tj0Var) {
        cr3.f(tj0Var, "certificateChainCleaner");
        if (cr3.a(this.b, tj0Var)) {
            return this;
        }
        return new CertificatePinner(this.a, tj0Var);
    }

    public boolean equals(Object obj) {
        if (obj instanceof CertificatePinner) {
            CertificatePinner certificatePinner = (CertificatePinner) obj;
            if (cr3.a(certificatePinner.a, this.a) && cr3.a(certificatePinner.b, this.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (1517 + this.a.hashCode()) * 41;
        tj0 tj0Var = this.b;
        if (tj0Var != null) {
            i = tj0Var.hashCode();
        } else {
            i = 0;
        }
        return hashCode + i;
    }

    public /* synthetic */ CertificatePinner(Set set, tj0 tj0Var, int i, nf1 nf1Var) {
        this(set, (i & 2) != 0 ? null : tj0Var);
    }
}
