package g5;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
/* compiled from: CertificatePinner.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: c  reason: collision with root package name */
    public static final e f1586c = new e(new LinkedHashSet(new ArrayList()), null);

    /* renamed from: a  reason: collision with root package name */
    public final Set<a> f1587a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final a2.a f1588b;

    /* compiled from: CertificatePinner.java */
    /* loaded from: classes.dex */
    public static final class a {
        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            ((a) obj).getClass();
            throw null;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            new StringBuilder().append((String) null);
            throw null;
        }
    }

    public e(Set<a> set, @Nullable a2.a aVar) {
        this.f1587a = set;
        this.f1588b = aVar;
    }

    public static String b(X509Certificate x509Certificate) {
        if (x509Certificate instanceof X509Certificate) {
            StringBuilder c6 = c.b.c("sha256/");
            try {
                c6.append(q5.g.l(MessageDigest.getInstance("SHA-256").digest(q5.g.l(x509Certificate.getPublicKey().getEncoded()).f4142a)).f());
                return c6.toString();
            } catch (NoSuchAlgorithmException e) {
                throw new AssertionError(e);
            }
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str, List<Certificate> list) {
        List emptyList = Collections.emptyList();
        Iterator<a> it = this.f1587a.iterator();
        if (!it.hasNext()) {
            if (emptyList.isEmpty()) {
                return;
            }
            a2.a aVar = this.f1588b;
            if (aVar != 0) {
                list = aVar.h(str, list);
            }
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i6);
                if (emptyList.size() > 0) {
                    ((a) emptyList.get(0)).getClass();
                    throw null;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Certificate pinning failure!");
            sb.append("\n  Peer certificate chain:");
            int size2 = list.size();
            for (int i7 = 0; i7 < size2; i7++) {
                X509Certificate x509Certificate2 = (X509Certificate) list.get(i7);
                sb.append("\n    ");
                sb.append(b(x509Certificate2));
                sb.append(": ");
                sb.append(x509Certificate2.getSubjectDN().getName());
            }
            sb.append("\n  Pinned certificates for ");
            sb.append(str);
            sb.append(":");
            int size3 = emptyList.size();
            for (int i8 = 0; i8 < size3; i8++) {
                sb.append("\n    ");
                sb.append((a) emptyList.get(i8));
            }
            throw new SSLPeerUnverifiedException(sb.toString());
        }
        it.next().getClass();
        throw null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (h5.c.j(this.f1588b, eVar.f1588b) && this.f1587a.equals(eVar.f1587a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        a2.a aVar = this.f1588b;
        if (aVar != null) {
            i6 = aVar.hashCode();
        } else {
            i6 = 0;
        }
        return this.f1587a.hashCode() + (i6 * 31);
    }
}
