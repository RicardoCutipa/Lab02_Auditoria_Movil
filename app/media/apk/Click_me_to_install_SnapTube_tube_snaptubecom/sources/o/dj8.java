package o;

import android.os.Build;
import android.util.Log;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import o.ee5;
import o.p21;
import okhttp3.TlsVersion;
/* loaded from: classes.dex */
public class dj8 {
    public static void a(ee5.a aVar) {
        if (Build.VERSION.SDK_INT > 22) {
            return;
        }
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
            sSLContext.init(null, null, null);
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    p21 a = new p21.a(p21.i).j(TlsVersion.TLS_1_2).a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(a);
                    arrayList.add(p21.j);
                    arrayList.add(p21.k);
                    aVar.l0(new l48(sSLContext.getSocketFactory()), (X509TrustManager) trustManager).f(arrayList);
                    return;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (Exception e) {
            Log.e("okhttp-ssl", "", e);
        }
    }
}
