package g5;

import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
/* compiled from: Handshake.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final f0 f1655a;

    /* renamed from: b  reason: collision with root package name */
    public final f f1656b;

    /* renamed from: c  reason: collision with root package name */
    public final List<Certificate> f1657c;

    /* renamed from: d  reason: collision with root package name */
    public final List<Certificate> f1658d;

    public o(f0 f0Var, f fVar, List<Certificate> list, List<Certificate> list2) {
        this.f1655a = f0Var;
        this.f1656b = fVar;
        this.f1657c = list;
        this.f1658d = list2;
    }

    public static o a(SSLSession sSLSession) {
        Certificate[] certificateArr;
        List emptyList;
        List emptyList2;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite != null) {
            if (!"SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
                f a6 = f.a(cipherSuite);
                String protocol = sSLSession.getProtocol();
                if (protocol != null) {
                    if (!"NONE".equals(protocol)) {
                        f0 f6 = f0.f(protocol);
                        try {
                            certificateArr = sSLSession.getPeerCertificates();
                        } catch (SSLPeerUnverifiedException unused) {
                            certificateArr = null;
                        }
                        if (certificateArr != null) {
                            emptyList = h5.c.n(certificateArr);
                        } else {
                            emptyList = Collections.emptyList();
                        }
                        Certificate[] localCertificates = sSLSession.getLocalCertificates();
                        if (localCertificates != null) {
                            emptyList2 = h5.c.n(localCertificates);
                        } else {
                            emptyList2 = Collections.emptyList();
                        }
                        return new o(f6, a6, emptyList, emptyList2);
                    }
                    throw new IOException("tlsVersion == NONE");
                }
                throw new IllegalStateException("tlsVersion == null");
            }
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
        throw new IllegalStateException("cipherSuite == null");
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (!this.f1655a.equals(oVar.f1655a) || !this.f1656b.equals(oVar.f1656b) || !this.f1657c.equals(oVar.f1657c) || !this.f1658d.equals(oVar.f1658d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.f1656b.hashCode();
        int hashCode2 = this.f1657c.hashCode();
        return this.f1658d.hashCode() + ((hashCode2 + ((hashCode + ((this.f1655a.hashCode() + 527) * 31)) * 31)) * 31);
    }
}
