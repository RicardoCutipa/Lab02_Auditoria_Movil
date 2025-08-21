package com.pgl.ssdk;

import android.content.Context;
import com.google.firebase.perf.FirebasePerformance;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.util.Locale;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes3.dex */
public abstract class m0 {
    private Context a;
    private String b;
    private int d;
    private int e;
    private byte[] f;
    public String c = "";
    private int g = -1;
    private byte[] h = null;
    private int i = 10000;
    private int j = 2;
    private int k = 0;
    private boolean l = false;
    private boolean m = true;
    private HttpURLConnection n = null;

    /* renamed from: o  reason: collision with root package name */
    private Runnable f350o = new a();

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!m0.this.a() && m0.this.k < m0.this.j) {
                m0.c(m0.this);
                o0.a(this);
            }
        }
    }

    public m0(Context context, String str) {
        str = (str == null || str.length() <= 0) ? "" : "";
        this.a = context;
        this.b = str;
    }

    public static /* synthetic */ int c(m0 m0Var) {
        int i = m0Var.k;
        m0Var.k = i + 1;
        return i;
    }

    public abstract boolean a(int i, byte[] bArr);

    private void a(int i) throws ProtocolException {
        this.n.setRequestMethod(i != 1 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? FirebasePerformance.HttpMethod.GET : FirebasePerformance.HttpMethod.TRACE : FirebasePerformance.HttpMethod.HEAD : FirebasePerformance.HttpMethod.DELETE : FirebasePerformance.HttpMethod.PUT : FirebasePerformance.HttpMethod.POST);
    }

    private void b(int i) {
        String str = i != 1 ? i != 2 ? "" : "application/octet-stream" : "application/json; charset=utf-8";
        if (str.length() > 0) {
            this.n.addRequestProperty("Content-Type", str);
        }
        HttpURLConnection httpURLConnection = this.n;
        httpURLConnection.addRequestProperty(HttpHeader.KEY_COOKIE, "sessionid=" + this.b);
        try {
            String language = Locale.getDefault().getLanguage();
            if (language.equalsIgnoreCase("zh")) {
                HttpURLConnection httpURLConnection2 = this.n;
                httpURLConnection2.addRequestProperty(HttpHeader.KEY_ACCEPT_LANGUAGE, Locale.getDefault().toString() + RequestTimeModel.DELIMITER + language + ";q=0.9");
                return;
            }
            HttpURLConnection httpURLConnection3 = this.n;
            httpURLConnection3.addRequestProperty(HttpHeader.KEY_ACCEPT_LANGUAGE, Locale.getDefault().toString() + RequestTimeModel.DELIMITER + language + ";q=0.9,en-US;q=0.6,en;q=0.4");
        } catch (Throwable unused) {
        }
    }

    private byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr, 0, 1024);
            if (read > 0) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007d, code lost:
        if (r1 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0084, code lost:
        if (r1 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0087, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008a, code lost:
        r1 = r4.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008c, code lost:
        if (r1 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
        if (r1 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0095, code lost:
        r1.disconnect();
        r4.n = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009a, code lost:
        if (r2 == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009c, code lost:
        a(r4.g, r4.h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a() {
        /*
            r4 = this;
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L1d
            java.lang.String r2 = r4.c     // Catch: java.lang.Throwable -> L1d
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1d
            boolean r2 = r4.m     // Catch: java.lang.Throwable -> L1d
            if (r2 == 0) goto L20
            java.net.Proxy r2 = java.net.Proxy.NO_PROXY     // Catch: java.lang.Throwable -> L1d
            java.net.URLConnection r1 = r1.openConnection(r2)     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r1 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r1)     // Catch: java.lang.Throwable -> L1d
            java.net.URLConnection r1 = (java.net.URLConnection) r1     // Catch: java.lang.Throwable -> L1d
            java.net.HttpURLConnection r1 = (java.net.HttpURLConnection) r1     // Catch: java.lang.Throwable -> L1d
            r4.n = r1     // Catch: java.lang.Throwable -> L1d
            goto L2e
        L1d:
            goto L8f
        L20:
            java.net.URLConnection r1 = r1.openConnection()     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r1 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r1)     // Catch: java.lang.Throwable -> L1d
            java.net.URLConnection r1 = (java.net.URLConnection) r1     // Catch: java.lang.Throwable -> L1d
            java.net.HttpURLConnection r1 = (java.net.HttpURLConnection) r1     // Catch: java.lang.Throwable -> L1d
            r4.n = r1     // Catch: java.lang.Throwable -> L1d
        L2e:
            java.net.HttpURLConnection r1 = r4.n     // Catch: java.lang.Throwable -> L1d
            int r2 = r4.i     // Catch: java.lang.Throwable -> L1d
            r1.setConnectTimeout(r2)     // Catch: java.lang.Throwable -> L1d
            java.net.HttpURLConnection r1 = r4.n     // Catch: java.lang.Throwable -> L1d
            int r2 = r4.i     // Catch: java.lang.Throwable -> L1d
            r1.setReadTimeout(r2)     // Catch: java.lang.Throwable -> L1d
            int r1 = r4.d     // Catch: java.lang.Throwable -> L1d
            r4.a(r1)     // Catch: java.lang.Throwable -> L1d
            int r1 = r4.e     // Catch: java.lang.Throwable -> L1d
            r4.b(r1)     // Catch: java.lang.Throwable -> L1d
            byte[] r1 = r4.f     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            if (r1 == 0) goto L64
            int r1 = r1.length     // Catch: java.lang.Throwable -> L1d
            if (r1 <= 0) goto L64
            java.net.HttpURLConnection r1 = r4.n     // Catch: java.lang.Throwable -> L1d
            r1.setDoOutput(r2)     // Catch: java.lang.Throwable -> L1d
            java.net.HttpURLConnection r1 = r4.n     // Catch: java.lang.Throwable -> L1d
            java.io.OutputStream r1 = r1.getOutputStream()     // Catch: java.lang.Throwable -> L1d
            byte[] r3 = r4.f     // Catch: java.lang.Throwable -> L1d
            r1.write(r3)     // Catch: java.lang.Throwable -> L1d
            r1.flush()     // Catch: java.lang.Throwable -> L1d
            r1.close()     // Catch: java.lang.Throwable -> L1d
        L64:
            java.net.HttpURLConnection r1 = r4.n     // Catch: java.lang.Throwable -> L1d
            r1.connect()     // Catch: java.lang.Throwable -> L1d
            java.net.HttpURLConnection r1 = r4.n     // Catch: java.lang.Throwable -> L82
            int r1 = r1.getResponseCode()     // Catch: java.lang.Throwable -> L82
            r4.g = r1     // Catch: java.lang.Throwable -> L82
            java.net.HttpURLConnection r1 = r4.n     // Catch: java.lang.Throwable -> L82
            java.io.InputStream r1 = r1.getInputStream()     // Catch: java.lang.Throwable -> L82
            byte[] r3 = r4.a(r1)     // Catch: java.lang.Throwable -> L80
            r4.h = r3     // Catch: java.lang.Throwable -> L80
            if (r1 == 0) goto L8a
            goto L87
        L80:
            goto L84
        L82:
            r1 = r0
        L84:
            if (r1 != 0) goto L87
            goto L8a
        L87:
            r1.close()     // Catch: java.lang.Throwable -> L1d
        L8a:
            java.net.HttpURLConnection r1 = r4.n
            if (r1 == 0) goto L9a
            goto L95
        L8f:
            java.net.HttpURLConnection r1 = r4.n
            r2 = 0
            if (r1 != 0) goto L95
            goto L9a
        L95:
            r1.disconnect()
            r4.n = r0
        L9a:
            if (r2 == 0) goto La3
            int r0 = r4.g
            byte[] r1 = r4.h
            r4.a(r0, r1)
        La3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.m0.a():boolean");
    }

    private void b(int i, int i2, byte[] bArr) {
        this.d = i;
        this.e = i2;
        this.f = bArr;
    }

    public void a(int i, int i2, byte[] bArr) {
        b(i, i2, bArr);
        o0.a(this.f350o);
    }
}
