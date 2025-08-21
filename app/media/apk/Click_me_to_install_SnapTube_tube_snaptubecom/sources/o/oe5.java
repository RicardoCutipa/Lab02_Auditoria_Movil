package o;

import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.util.ProductionEnv;
import java.io.IOException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import o.di6;
import o.ee5;
import o.p21;
import okhttp3.TlsVersion;
/* loaded from: classes4.dex */
public class oe5 {
    public static void a(ee5.a aVar) {
        if (vv7.a(22)) {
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
                    p21 a2 = new p21.a(p21.i).j(TlsVersion.TLS_1_2).a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(a2);
                    arrayList.add(p21.j);
                    arrayList.add(p21.k);
                    aVar.l0(new k48(sSLContext.getSocketFactory()), (X509TrustManager) trustManager).f(arrayList);
                    return;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
    }

    public static void b(ee5 ee5Var, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        FirebasePerfOkHttpClient.enqueue(ee5Var.a(new di6.a().s(str).b()), a.a);
    }

    /* loaded from: classes4.dex */
    public static class a implements kg0 {
        public static final kg0 a = new a();

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            gk6Var.close();
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
        }
    }

    /* loaded from: classes4.dex */
    public static class b implements kg0 {
        public static final kg0 a = new b();

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            gk6Var.a().bytes().hashCode();
            gk6Var.close();
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
        }
    }
}
