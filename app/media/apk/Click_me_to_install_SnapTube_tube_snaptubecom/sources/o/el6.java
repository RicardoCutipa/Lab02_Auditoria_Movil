package o;

import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.DomainKey;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.List;
import o.iq3;
/* loaded from: classes5.dex */
public final class el6 implements iq3 {
    public static final a a = new a(null);

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final gk6 a(iq3.a aVar, di6 di6Var, String str, List list, boolean z) {
        String str2;
        Socket socket;
        InetAddress inetAddress;
        bp1 bp1Var = bp1.a;
        String a2 = bp1Var.a(str, list);
        di6 a3 = dp1.a(di6Var, a2);
        m73 k = a3.k();
        i53.a.c(aVar.call().hashCode(), a2);
        try {
            gk6 b = b(aVar, a3);
            bp1Var.g(str, a3.k().i());
            String i = a3.k().i();
            String d = a3.k().d();
            ProductionEnv.debugLog("RetryNewDomainInterceptor", "success -- host: " + i + ", path:" + d + " , isRetry:" + z);
            return b;
        } catch (IOException e) {
            n21 connection = aVar.connection();
            if (connection != null && (socket = connection.socket()) != null && (inetAddress = socket.getInetAddress()) != null) {
                str2 = inetAddress.getHostAddress();
            } else {
                str2 = null;
            }
            String str3 = str2;
            String i2 = k.i();
            String d2 = k.d();
            String simpleName = e.getClass().getSimpleName();
            String message = e.getMessage();
            ProductionEnv.debugLog("RetryNewDomainInterceptor", "failed -- host: " + i2 + ", path:" + d2 + " , hostAddress:" + str3 + ", error:" + simpleName + ", message:" + message + ", isRetry:" + z);
            boolean h = dp1.h(str3, e);
            String i3 = k.i();
            String d3 = k.d();
            StringBuilder sb = new StringBuilder();
            sb.append("host: ");
            sb.append(i3);
            sb.append(", path:");
            sb.append(d3);
            sb.append(" , domainPollution:");
            sb.append(h);
            sb.append(", isRetry:");
            sb.append(z);
            ProductionEnv.debugLog("RetryNewDomainInterceptor", sb.toString());
            if (h) {
                String d4 = dp1.a.d(k.i(), list);
                String i4 = k.i();
                String d5 = k.d();
                ProductionEnv.debugLog("RetryNewDomainInterceptor", "host: " + i4 + ", path:" + d5 + " , nextRemoteDomain:" + d4 + ", isRetry:" + z);
                if (d4 != null) {
                    bp1.a.g(str, d4);
                    fp1.b(d4, str3, k, e, list.toString(), z);
                    if (!z) {
                        return a(aVar, a3, str, list, true);
                    }
                }
            }
            throw e;
        }
    }

    public final gk6 b(iq3.a aVar, di6 di6Var) {
        return aVar.a(di6Var);
    }

    public final boolean c(String str) {
        for (DomainKey domainKey : DomainKey.values()) {
            if (TextUtils.equals(str, domainKey.getDefaultHost())) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(m73 m73Var) {
        return TextUtils.equals("/v2/onlineConfig", Uri.parse(m73Var.toString()).getPath());
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        Integer num;
        cr3.f(aVar, "chain");
        di6 request = aVar.request();
        m73 k = request.k();
        String i = k.i();
        if (c(i) && !d(k)) {
            dp1 dp1Var = dp1.a;
            List f = dp1Var.f(i);
            String d = k.d();
            if (f != null) {
                num = Integer.valueOf(f.size());
            } else {
                num = null;
            }
            ProductionEnv.debugLog("RetryNewDomainInterceptor", "intercept-host=" + i + ", path=" + d + ", remoteBackupDomainList=" + f + ", remoteBackupDomainList.size=" + num + "，url=" + k);
            if (f != null && !f.isEmpty()) {
                if (f.size() == 1) {
                    String str = (String) f.get(0);
                    di6 a2 = dp1.a(request, str);
                    String i2 = a2.k().i();
                    String d2 = a2.k().d();
                    m73 k2 = a2.k();
                    ProductionEnv.debugLog("RetryNewDomainInterceptor", "intercept-only-one-domain--host=" + i2 + ", path=" + d2 + "，url=" + k2);
                    i53.a.c(aVar.call().hashCode(), str);
                    return b(aVar, a2);
                }
                String g = dp1Var.g(i);
                if (g == null) {
                    return b(aVar, request);
                }
                gk6 a3 = a(aVar, request, g, f, false);
                if (a3 != null) {
                    return a3;
                }
                throw new IOException("RetryNewDomainInterceptor--response: null, host:" + i + ", url=" + k);
            }
            return b(aVar, request);
        }
        return b(aVar, request);
    }
}
