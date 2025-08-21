package o;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.snaptube.ads.base.CoroutineKt;
import com.snaptube.ads.selfbuild.net.AdServerResponseException;
import com.snaptube.util.ProductionEnv;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.inject.Inject;
import net.pubnative.library.utils.SystemUtils;
import net.pubnative.mediation.exception.AdException;
import net.pubnative.mediation.exception.AdSingleRequestException;
import o.di6;
/* loaded from: classes3.dex */
public class dg7 {
    public static final String g = "dg7";
    public static int h = 4000;
    public g a = null;
    public Handler b = null;
    public String c = null;
    @Inject
    gg3 d;
    @Inject
    ae e;
    @Inject
    qa f;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ boolean c;

        public a(Context context, String str, boolean z) {
            this.a = context;
            this.b = str;
            this.c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            dg7.this.k();
            String webViewUserAgent = SystemUtils.getWebViewUserAgent(this.a);
            if (!TextUtils.isEmpty(webViewUserAgent)) {
                dg7.this.h(this.b, webViewUserAgent, this.c);
            } else {
                dg7.this.i(new AdSingleRequestException("unknown", 3));
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements kg0 {
        public b() {
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
            dg7.this.i(new AdSingleRequestException(iOException, 5));
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            String str;
            if (gk6Var.isSuccessful()) {
                if (gk6Var.a() != null) {
                    str = gk6Var.a().string();
                } else {
                    str = "";
                }
                dg7.this.j(str);
                return;
            }
            dg7 dg7Var = dg7.this;
            dg7Var.i(new AdServerResponseException("SnaptubeHttpRequest - Error: invalid status code: " + gk6Var.f(), gk6Var.f()));
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dg7 dg7Var = dg7.this;
            g gVar = dg7Var.a;
            if (gVar != null) {
                gVar.a(dg7Var);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Runnable {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            dg7 dg7Var = dg7.this;
            g gVar = dg7Var.a;
            if (gVar != null) {
                gVar.b(dg7Var, this.a);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class e implements Runnable {
        public final /* synthetic */ AdException a;

        public e(AdException adException) {
            this.a = adException;
        }

        @Override // java.lang.Runnable
        public void run() {
            dg7 dg7Var = dg7.this;
            g gVar = dg7Var.a;
            if (gVar != null) {
                gVar.c(dg7Var, this.a);
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface f {
        void n0(dg7 dg7Var);
    }

    /* loaded from: classes3.dex */
    public interface g {
        void a(dg7 dg7Var);

        void b(dg7 dg7Var, String str);

        void c(dg7 dg7Var, AdException adException);
    }

    public dg7(Context context) {
        ((f) fb1.a(context.getApplicationContext())).n0(this);
    }

    public final String c(String str, boolean z) {
        if (z) {
            try {
                return g().a(str, null);
            } catch (Throwable th) {
                ProductionEnv.logException("IllegalCharactersUrlException", th);
                return str;
            }
        }
        return str;
    }

    public void d(String str, String str2) {
        String str3 = g;
        ProductionEnv.v(str3, "doRequest: " + str);
        qa qaVar = this.f;
        if (qaVar != null && qaVar.b()) {
            try {
                f(str, str2);
                return;
            } catch (Exception e2) {
                String str4 = g;
                ProductionEnv.w(str4, "Failed to use AdNetworkProvider, falling back to HttpURLConnection: " + e2);
            }
        }
        e(str, str2);
    }

    public final void e(String str, String str2) {
        String str3;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            httpURLConnection.setRequestProperty("User-Agent", str2);
            httpURLConnection.setRequestProperty("x-requested-with-version", vv7.y());
            c8.d().a(httpURLConnection);
            if (TextUtils.isEmpty(this.c)) {
                str3 = FirebasePerformance.HttpMethod.GET;
            } else {
                str3 = FirebasePerformance.HttpMethod.POST;
            }
            httpURLConnection.setRequestMethod(str3);
            httpURLConnection.setConnectTimeout(h);
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            if (!TextUtils.isEmpty(this.c)) {
                m(this.c, httpURLConnection.getOutputStream());
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                c8.d().e(str, httpURLConnection.getHeaderFields());
                String p = p(httpURLConnection.getInputStream());
                if (p == null) {
                    p = "";
                }
                j(p);
                return;
            }
            i(new AdServerResponseException("SnaptubeHttpRequest - Error: invalid status code: " + responseCode, responseCode));
        } catch (Exception e2) {
            i(new AdSingleRequestException(e2, 5));
        }
    }

    public final void f(String str, String str2) {
        ProductionEnv.d(g, "doRequestWithOkHttp");
        ee5 a2 = this.f.a();
        di6.a a3 = new di6.a().s(str).a("User-Agent", str2).a("x-requested-with-version", vv7.y());
        if (!TextUtils.isEmpty(this.c)) {
            a3.k(fi6.create(fp4.h("application/json; charset=utf-8"), this.c));
        } else {
            a3.d();
        }
        FirebasePerfOkHttpClient.enqueue(a2.a(a3.b()), new b());
    }

    public ae g() {
        return this.e;
    }

    public final void h(final String str, final String str2, final boolean z) {
        ProductionEnv.v(g, "initiateRequest");
        CoroutineKt.a(new Runnable() { // from class: o.cg7
            @Override // java.lang.Runnable
            public final void run() {
                dg7.this.l(str, z, str2);
            }
        });
    }

    public void i(AdException adException) {
        String str = g;
        ProductionEnv.v(str, "invokeFail: " + adException);
        this.b.post(new e(adException));
    }

    public void j(String str) {
        ProductionEnv.v(g, "invokeFinish");
        this.b.post(new d(str));
    }

    public void k() {
        ProductionEnv.v(g, "invokeStart");
        this.b.post(new c());
    }

    public final /* synthetic */ void l(String str, boolean z, String str2) {
        d(c(str, z), str2);
    }

    public void m(String str, OutputStream outputStream) {
        String str2;
        StringBuilder sb;
        BufferedWriter bufferedWriter;
        if (outputStream != null && !TextUtils.isEmpty(str)) {
            ProductionEnv.v(g, "outputRequestBody");
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(str);
                bufferedWriter.flush();
                try {
                    bufferedWriter.close();
                } catch (IOException e3) {
                    e = e3;
                    str2 = g;
                    sb = new StringBuilder();
                    sb.append("outputRequestBody - Error:");
                    sb.append(e);
                    ProductionEnv.errorLog(str2, sb.toString());
                }
            } catch (IOException e4) {
                e = e4;
                bufferedWriter2 = bufferedWriter;
                String str3 = g;
                ProductionEnv.errorLog(str3, "outputRequestBody - Error:" + e);
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.close();
                    } catch (IOException e5) {
                        e = e5;
                        str2 = g;
                        sb = new StringBuilder();
                        sb.append("outputRequestBody - Error:");
                        sb.append(e);
                        ProductionEnv.errorLog(str2, sb.toString());
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.close();
                    } catch (IOException e6) {
                        String str4 = g;
                        ProductionEnv.errorLog(str4, "outputRequestBody - Error:" + e6);
                    }
                }
                throw th;
            }
        }
    }

    public void n(Context context, String str, g gVar) {
        o(context, str, gVar, true);
    }

    public void o(Context context, String str, g gVar, boolean z) {
        String str2 = g;
        ProductionEnv.v(str2, "start: " + str);
        this.a = gVar;
        this.b = new Handler(Looper.getMainLooper());
        if (this.a == null) {
            ProductionEnv.w(str2, "Warning: null listener specified");
        }
        if (TextUtils.isEmpty(str)) {
            AdSingleRequestException adSingleRequestException = new AdSingleRequestException("SnaptubeHttpRequest - Error: null or empty url, dropping call " + str, 3);
            this.d.logException(adSingleRequestException);
            i(adSingleRequestException);
        } else if (z35.B(context)) {
            this.b.post(new a(context, str, z));
        } else {
            i(new AdSingleRequestException("network_error", 3));
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0024: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:9:0x0024 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String p(java.io.InputStream r6) {
        /*
            r5 = this;
            java.lang.String r0 = "stringFromInputString - Error:"
            java.lang.String r1 = o.dg7.g
            java.lang.String r2 = "stringFromInputString"
            com.snaptube.util.ProductionEnv.v(r1, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 0
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L44
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L44
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L44
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L44
        L19:
            java.lang.String r6 = r3.readLine()     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L26
            if (r6 == 0) goto L28
            r1.append(r6)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L26
            goto L19
        L23:
            r6 = move-exception
            r2 = r3
            goto L7d
        L26:
            r6 = move-exception
            goto L46
        L28:
            r3.close()     // Catch: java.io.IOException -> L2c
            goto L76
        L2c:
            r6 = move-exception
            java.lang.String r3 = o.dg7.g
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            r4.append(r6)
            java.lang.String r6 = r4.toString()
            com.snaptube.util.ProductionEnv.errorLog(r3, r6)
            goto L76
        L42:
            r6 = move-exception
            goto L7d
        L44:
            r6 = move-exception
            r3 = r2
        L46:
            java.lang.String r1 = o.dg7.g     // Catch: java.lang.Throwable -> L23
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
            r4.<init>()     // Catch: java.lang.Throwable -> L23
            r4.append(r0)     // Catch: java.lang.Throwable -> L23
            r4.append(r6)     // Catch: java.lang.Throwable -> L23
            java.lang.String r6 = r4.toString()     // Catch: java.lang.Throwable -> L23
            com.snaptube.util.ProductionEnv.errorLog(r1, r6)     // Catch: java.lang.Throwable -> L23
            if (r3 == 0) goto L75
            r3.close()     // Catch: java.io.IOException -> L60
            goto L75
        L60:
            r6 = move-exception
            java.lang.String r1 = o.dg7.g
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            com.snaptube.util.ProductionEnv.errorLog(r1, r6)
        L75:
            r1 = r2
        L76:
            if (r1 == 0) goto L7c
            java.lang.String r2 = r1.toString()
        L7c:
            return r2
        L7d:
            if (r2 == 0) goto L98
            r2.close()     // Catch: java.io.IOException -> L83
            goto L98
        L83:
            r1 = move-exception
            java.lang.String r2 = o.dg7.g
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            com.snaptube.util.ProductionEnv.errorLog(r2, r0)
        L98:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: o.dg7.p(java.io.InputStream):java.lang.String");
    }
}
