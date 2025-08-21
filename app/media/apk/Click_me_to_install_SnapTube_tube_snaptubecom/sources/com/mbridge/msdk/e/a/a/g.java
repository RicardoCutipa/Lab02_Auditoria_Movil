package com.mbridge.msdk.e.a.a;

import android.text.TextUtils;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mbridge.msdk.e.a.p;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
/* loaded from: classes2.dex */
public final class g extends com.mbridge.msdk.e.a.a.a {
    private final b a;
    private final SSLSocketFactory b;

    /* loaded from: classes2.dex */
    public static class a extends FilterInputStream {
        private final HttpURLConnection a;

        public a(HttpURLConnection httpURLConnection) {
            super(g.b(httpURLConnection));
            this.a = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            super.close();
            this.a.disconnect();
        }
    }

    /* loaded from: classes2.dex */
    public interface b extends k {
    }

    public g() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputStream b(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    private g(b bVar) {
        this(bVar, null);
    }

    @Override // com.mbridge.msdk.e.a.a.a
    public final f a(p<?> pVar, Map<String, String> map) throws IOException {
        String i;
        SSLSocketFactory sSLSocketFactory;
        if (pVar.g() == 0) {
            i = pVar.i();
            if (TextUtils.isEmpty(i)) {
                i = "";
            } else {
                byte[] o2 = pVar.o();
                if (o2 != null && o2.length != 0) {
                    i = i.endsWith("?") ? i + new String(o2) : i + "?" + new String(o2);
                }
            }
        } else {
            i = pVar.i();
        }
        HashMap hashMap = new HashMap();
        hashMap.putAll(map);
        hashMap.putAll(pVar.d());
        b bVar = this.a;
        if (bVar != null) {
            String a2 = bVar.a(i);
            if (a2 == null) {
                throw new IOException("URL blocked by rewriter: " + i);
            }
            i = a2;
        }
        URL url = new URL(i);
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int s = pVar.s();
        httpURLConnection.setConnectTimeout(s);
        httpURLConnection.setReadTimeout(s);
        boolean z = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        if ("https".equals(url.getProtocol()) && (sSLSocketFactory = this.b) != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
        }
        try {
            for (String str : hashMap.keySet()) {
                httpURLConnection.setRequestProperty(str, (String) hashMap.get(str));
            }
            switch (pVar.g()) {
                case 0:
                    httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.GET);
                    break;
                case 1:
                    httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.POST);
                    a(httpURLConnection, pVar);
                    break;
                case 2:
                    httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.PUT);
                    a(httpURLConnection, pVar);
                    break;
                case 3:
                    httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.DELETE);
                    break;
                case 4:
                    httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.HEAD);
                    break;
                case 5:
                    httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.OPTIONS);
                    break;
                case 6:
                    httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.TRACE);
                    break;
                case 7:
                    httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.PATCH);
                    a(httpURLConnection, pVar);
                    break;
                default:
                    throw new IllegalStateException("Unknown method type.");
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != -1) {
                if (pVar.g() != 4 && ((100 > responseCode || responseCode >= 200) && responseCode != 204 && responseCode != 304)) {
                    try {
                        return new f(responseCode, a(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new a(httpURLConnection));
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        if (!z) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                f fVar = new f(responseCode, a(httpURLConnection.getHeaderFields()));
                httpURLConnection.disconnect();
                return fVar;
            }
            throw new IOException("Could not retrieve response code from HttpUrlConnection.");
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private g(b bVar, SSLSocketFactory sSLSocketFactory) {
        this.a = bVar;
        this.b = sSLSocketFactory;
    }

    private static List<com.mbridge.msdk.e.a.i> a(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                for (String str : entry.getValue()) {
                    arrayList.add(new com.mbridge.msdk.e.a.i(entry.getKey(), str));
                }
            }
        }
        return arrayList;
    }

    private void a(HttpURLConnection httpURLConnection, p<?> pVar) throws IOException {
        byte[] o2 = pVar.o();
        if (o2 != null) {
            a(httpURLConnection, pVar, o2);
        }
    }

    private void a(HttpURLConnection httpURLConnection, p<?> pVar, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
            httpURLConnection.setRequestProperty("Content-Type", pVar.n());
        }
        int length = bArr.length;
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        dataOutputStream.write(bArr);
        dataOutputStream.close();
    }
}
