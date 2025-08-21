package o;

import android.os.Looper;
import com.snaptube.util.ProductionEnv;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.BasicHttpProcessor;
import org.apache.http.protocol.HttpContext;
/* loaded from: classes4.dex */
public final class ih extends s63 {
    public static final HttpRequestInterceptor c = new a();
    public RuntimeException b;

    /* loaded from: classes4.dex */
    public class a implements HttpRequestInterceptor {
        public void process(HttpRequest httpRequest, HttpContext httpContext) {
            if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
                throw new RuntimeException("This thread forbids HTTP requests");
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b extends DefaultHttpClient {
        public b(ClientConnectionManager clientConnectionManager, HttpParams httpParams) {
            super(clientConnectionManager, httpParams);
        }

        public HttpContext createHttpContext() {
            BasicHttpContext basicHttpContext = new BasicHttpContext();
            basicHttpContext.setAttribute("http.authscheme-registry", getAuthSchemes());
            basicHttpContext.setAttribute("http.cookiespec-registry", getCookieSpecs());
            basicHttpContext.setAttribute("http.auth.credentials-provider", getCredentialsProvider());
            return basicHttpContext;
        }

        public BasicHttpProcessor createHttpProcessor() {
            BasicHttpProcessor createHttpProcessor = super.createHttpProcessor();
            createHttpProcessor.addRequestInterceptor(ih.c);
            createHttpProcessor.addRequestInterceptor(new c());
            return createHttpProcessor;
        }
    }

    /* loaded from: classes4.dex */
    public class c implements HttpRequestInterceptor {
        public void process(HttpRequest httpRequest, HttpContext httpContext) {
            ih.c(ih.this);
        }

        public c() {
        }
    }

    /* loaded from: classes4.dex */
    public static class d {
    }

    public ih(ClientConnectionManager clientConnectionManager, HttpParams httpParams) {
        super(null);
        this.b = new IllegalStateException("AndroidHttpClient created and never closed");
        b(new b(clientConnectionManager, httpParams));
    }

    public static /* bridge */ /* synthetic */ d c(ih ihVar) {
        ihVar.getClass();
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0068, code lost:
        r14 = r10.invoke(android.net.SSLCertificateSocketFactory.class, 20000, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0077, code lost:
        if (r14 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x007b, code lost:
        if ((r14 instanceof org.apache.http.conn.scheme.SocketFactory) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x007f, code lost:
        r4 = (org.apache.http.conn.scheme.SocketFactory) r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static o.ih f(java.lang.String r13, android.content.Context r14) {
        /*
            r14 = 1
            java.lang.Class<android.net.SSLCertificateSocketFactory> r0 = android.net.SSLCertificateSocketFactory.class
            org.apache.http.params.BasicHttpParams r1 = new org.apache.http.params.BasicHttpParams
            r1.<init>()
            r2 = 0
            org.apache.http.params.HttpConnectionParams.setStaleCheckingEnabled(r1, r2)
            r3 = 20000(0x4e20, float:2.8026E-41)
            org.apache.http.params.HttpConnectionParams.setConnectionTimeout(r1, r3)
            r4 = 60000(0xea60, float:8.4078E-41)
            org.apache.http.params.HttpConnectionParams.setSoTimeout(r1, r4)
            r4 = 8192(0x2000, float:1.14794E-41)
            org.apache.http.params.HttpConnectionParams.setSocketBufferSize(r1, r4)
            org.apache.http.client.params.HttpClientParams.setRedirecting(r1, r2)
            org.apache.http.params.HttpProtocolParams.setUserAgent(r1, r13)
            org.apache.http.conn.scheme.SchemeRegistry r13 = new org.apache.http.conn.scheme.SchemeRegistry
            r13.<init>()
            org.apache.http.conn.scheme.Scheme r4 = new org.apache.http.conn.scheme.Scheme
            org.apache.http.conn.scheme.PlainSocketFactory r5 = org.apache.http.conn.scheme.PlainSocketFactory.getSocketFactory()
            r6 = 80
            java.lang.String r7 = "http"
            r4.<init>(r7, r5, r6)
            r13.register(r4)
            int r4 = android.os.Build.VERSION.SDK_INT
            int r5 = com.snaptube.premium.configs.Config.N()
            r6 = 443(0x1bb, float:6.21E-43)
            java.lang.String r7 = "https"
            if (r4 > r5) goto L51
            o.zv7 r0 = new o.zv7
            r0.<init>(r14, r3)
            org.apache.http.conn.scheme.Scheme r14 = new org.apache.http.conn.scheme.Scheme
            r14.<init>(r7, r0, r6)
            r13.register(r14)
            goto L94
        L51:
            r4 = 0
            java.lang.reflect.Method[] r5 = r0.getMethods()     // Catch: java.lang.Exception -> L81
            int r8 = r5.length     // Catch: java.lang.Exception -> L81
            r9 = 0
        L58:
            if (r9 >= r8) goto L8a
            r10 = r5[r9]     // Catch: java.lang.Exception -> L81
            java.lang.String r11 = r10.getName()     // Catch: java.lang.Exception -> L81
            java.lang.String r12 = "getHttpSocketFactory"
            boolean r11 = r11.equals(r12)     // Catch: java.lang.Exception -> L81
            if (r11 == 0) goto L83
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> L81
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L81
            r5[r2] = r3     // Catch: java.lang.Exception -> L81
            r5[r14] = r4     // Catch: java.lang.Exception -> L81
            java.lang.Object r14 = r10.invoke(r0, r5)     // Catch: java.lang.Exception -> L81
            if (r14 == 0) goto L8a
            boolean r0 = r14 instanceof org.apache.http.conn.scheme.SocketFactory     // Catch: java.lang.Exception -> L81
            if (r0 == 0) goto L8a
            org.apache.http.conn.scheme.SocketFactory r14 = (org.apache.http.conn.scheme.SocketFactory) r14     // Catch: java.lang.Exception -> L81
            r4 = r14
            goto L8a
        L81:
            r14 = move-exception
            goto L85
        L83:
            int r9 = r9 + r14
            goto L58
        L85:
            java.lang.String r0 = "AndroidHttpClientException"
            com.snaptube.util.ProductionEnv.logException(r0, r14)
        L8a:
            if (r4 == 0) goto L94
            org.apache.http.conn.scheme.Scheme r14 = new org.apache.http.conn.scheme.Scheme
            r14.<init>(r7, r4, r6)
            r13.register(r14)
        L94:
            org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager r14 = new org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager
            r14.<init>(r1, r13)
            o.ih r13 = new o.ih
            r13.<init>(r14, r1)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ih.f(java.lang.String, android.content.Context):o.ih");
    }

    public void e() {
        if (this.b != null) {
            try {
                getConnectionManager().shutdown();
            } catch (Exception unused) {
            }
            this.b = null;
        }
    }

    public void finalize() {
        super.finalize();
        RuntimeException runtimeException = this.b;
        if (runtimeException != null) {
            ProductionEnv.errorLog("AndroidHttpClient", "Leak found", runtimeException);
            this.b = null;
        }
    }
}
