package p5;
/* compiled from: BasicCertificateChainCleaner.java */
/* loaded from: classes.dex */
public final class a extends a2.a {

    /* renamed from: a  reason: collision with root package name */
    public final d f4091a;

    public a(d dVar) {
        this.f4091a = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof a) && ((a) obj).f4091a.equals(this.f4091a)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082 A[SYNTHETIC] */
    @Override // a2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List h(java.lang.String r10, java.util.List r11) {
        /*
            r9 = this;
            java.util.ArrayDeque r10 = new java.util.ArrayDeque
            r10.<init>(r11)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.Object r0 = r10.removeFirst()
            r11.add(r0)
            r0 = 0
            r1 = 0
            r2 = 0
        L14:
            r3 = 9
            if (r1 >= r3) goto La5
            int r3 = r11.size()
            r4 = 1
            int r3 = r3 - r4
            java.lang.Object r3 = r11.get(r3)
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3
            p5.d r5 = r9.f4091a
            java.security.cert.X509Certificate r5 = r5.a(r3)
            if (r5 == 0) goto L58
            int r2 = r11.size()
            if (r2 > r4) goto L38
            boolean r2 = r3.equals(r5)
            if (r2 != 0) goto L3b
        L38:
            r11.add(r5)
        L3b:
            java.security.Principal r2 = r5.getIssuerDN()
            java.security.Principal r3 = r5.getSubjectDN()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L4b
        L49:
            r2 = 0
            goto L53
        L4b:
            java.security.PublicKey r2 = r5.getPublicKey()     // Catch: java.security.GeneralSecurityException -> L49
            r5.verify(r2)     // Catch: java.security.GeneralSecurityException -> L49
            r2 = 1
        L53:
            if (r2 == 0) goto L56
            return r11
        L56:
            r2 = 1
            goto L88
        L58:
            java.util.Iterator r5 = r10.iterator()
        L5c:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L8b
            java.lang.Object r6 = r5.next()
            java.security.cert.X509Certificate r6 = (java.security.cert.X509Certificate) r6
            java.security.Principal r7 = r3.getIssuerDN()
            java.security.Principal r8 = r6.getSubjectDN()
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L78
        L76:
            r7 = 0
            goto L80
        L78:
            java.security.PublicKey r7 = r6.getPublicKey()     // Catch: java.security.GeneralSecurityException -> L76
            r3.verify(r7)     // Catch: java.security.GeneralSecurityException -> L76
            r7 = 1
        L80:
            if (r7 == 0) goto L5c
            r5.remove()
            r11.add(r6)
        L88:
            int r1 = r1 + 1
            goto L14
        L8b:
            if (r2 == 0) goto L8e
            return r11
        L8e:
            javax.net.ssl.SSLPeerUnverifiedException r10 = new javax.net.ssl.SSLPeerUnverifiedException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "Failed to find a trusted cert that signed "
            r11.append(r0)
            r11.append(r3)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        La5:
            javax.net.ssl.SSLPeerUnverifiedException r10 = new javax.net.ssl.SSLPeerUnverifiedException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Certificate chain too long: "
            r0.append(r1)
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p5.a.h(java.lang.String, java.util.List):java.util.List");
    }

    public final int hashCode() {
        return this.f4091a.hashCode();
    }
}
