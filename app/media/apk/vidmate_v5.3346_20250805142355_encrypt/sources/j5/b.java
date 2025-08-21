package j5;

import g5.f;
import g5.h;
import g5.u;
import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
/* compiled from: ConnectionSpecSelector.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final List<h> f2100a;

    /* renamed from: b  reason: collision with root package name */
    public int f2101b = 0;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2102c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2103d;

    public b(List<h> list) {
        this.f2100a = list;
    }

    public final h a(SSLSocket sSLSocket) {
        h hVar;
        boolean z5;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        int i6 = this.f2101b;
        int size = this.f2100a.size();
        while (true) {
            if (i6 < size) {
                hVar = this.f2100a.get(i6);
                if (hVar.a(sSLSocket)) {
                    this.f2101b = i6 + 1;
                    break;
                }
                i6++;
            } else {
                hVar = null;
                break;
            }
        }
        if (hVar != null) {
            int i7 = this.f2101b;
            while (true) {
                if (i7 < this.f2100a.size()) {
                    if (this.f2100a.get(i7).a(sSLSocket)) {
                        z5 = true;
                        break;
                    }
                    i7++;
                } else {
                    z5 = false;
                    break;
                }
            }
            this.f2102c = z5;
            u.a aVar = h5.a.f1845a;
            boolean z6 = this.f2103d;
            aVar.getClass();
            if (hVar.f1628c != null) {
                enabledCipherSuites = h5.c.o(g5.f.f1592b, sSLSocket.getEnabledCipherSuites(), hVar.f1628c);
            } else {
                enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            }
            if (hVar.f1629d != null) {
                enabledProtocols = h5.c.o(h5.c.f1860o, sSLSocket.getEnabledProtocols(), hVar.f1629d);
            } else {
                enabledProtocols = sSLSocket.getEnabledProtocols();
            }
            String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
            f.a aVar2 = g5.f.f1592b;
            byte[] bArr = h5.c.f1847a;
            int length = supportedCipherSuites.length;
            int i8 = 0;
            while (true) {
                if (i8 < length) {
                    if (aVar2.compare(supportedCipherSuites[i8], "TLS_FALLBACK_SCSV") == 0) {
                        break;
                    }
                    i8++;
                } else {
                    i8 = -1;
                    break;
                }
            }
            if (z6 && i8 != -1) {
                String str = supportedCipherSuites[i8];
                int length2 = enabledCipherSuites.length + 1;
                String[] strArr = new String[length2];
                System.arraycopy(enabledCipherSuites, 0, strArr, 0, enabledCipherSuites.length);
                strArr[length2 - 1] = str;
                enabledCipherSuites = strArr;
            }
            h.a aVar3 = new h.a(hVar);
            aVar3.b(enabledCipherSuites);
            aVar3.d(enabledProtocols);
            h hVar2 = new h(aVar3);
            String[] strArr2 = hVar2.f1629d;
            if (strArr2 != null) {
                sSLSocket.setEnabledProtocols(strArr2);
            }
            String[] strArr3 = hVar2.f1628c;
            if (strArr3 != null) {
                sSLSocket.setEnabledCipherSuites(strArr3);
            }
            return hVar;
        }
        StringBuilder c6 = c.b.c("Unable to find acceptable protocols. isFallback=");
        c6.append(this.f2103d);
        c6.append(", modes=");
        c6.append(this.f2100a);
        c6.append(", supported protocols=");
        c6.append(Arrays.toString(sSLSocket.getEnabledProtocols()));
        throw new UnknownServiceException(c6.toString());
    }
}
