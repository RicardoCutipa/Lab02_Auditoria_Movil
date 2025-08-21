package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mbridge.msdk.foundation.download.Command;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import o.ga4;
import o.ju;
import o.ni8;
import o.v20;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes2.dex */
public class d extends v20 implements HttpDataSource {
    public static final Pattern t = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    public static final AtomicReference u = new AtomicReference();
    public final boolean e;
    public final int f;
    public final int g;
    public final String h;
    public final HttpDataSource.c i;
    public final HttpDataSource.c j;
    public DataSpec k;
    public HttpURLConnection l;
    public InputStream m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public int f229o;
    public long p;
    public long q;
    public long r;
    public long s;

    public d(String str, int i, int i2, boolean z, HttpDataSource.c cVar) {
        super(true);
        this.h = ju.d(str);
        this.j = new HttpDataSource.c();
        this.f = i;
        this.g = i2;
        this.e = z;
        this.i = cVar;
    }

    private void h() {
        HttpURLConnection httpURLConnection = this.l;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                ga4.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.l = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long i(java.net.HttpURLConnection r10) {
        /*
            java.lang.String r0 = "Content-Length"
            java.lang.String r0 = r10.getHeaderField(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r2 = "]"
            java.lang.String r3 = "DefaultHttpDataSource"
            if (r1 != 0) goto L2c
            long r4 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L15
            goto L2e
        L15:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "Unexpected Content-Length ["
            r1.append(r4)
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            o.ga4.c(r3, r1)
        L2c:
            r4 = -1
        L2e:
            java.lang.String r1 = "Content-Range"
            java.lang.String r10 = r10.getHeaderField(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            if (r1 != 0) goto La3
            java.util.regex.Pattern r1 = com.google.android.exoplayer2.upstream.d.t
            java.util.regex.Matcher r1 = r1.matcher(r10)
            boolean r6 = r1.find()
            if (r6 == 0) goto La3
            r6 = 2
            java.lang.String r6 = r1.group(r6)     // Catch: java.lang.NumberFormatException -> L8c
            long r6 = java.lang.Long.parseLong(r6)     // Catch: java.lang.NumberFormatException -> L8c
            r8 = 1
            java.lang.String r1 = r1.group(r8)     // Catch: java.lang.NumberFormatException -> L8c
            long r8 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L8c
            long r6 = r6 - r8
            r8 = 1
            long r6 = r6 + r8
            r8 = 0
            int r1 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r1 >= 0) goto L64
            r4 = r6
            goto La3
        L64:
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 == 0) goto La3
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L8c
            r1.<init>()     // Catch: java.lang.NumberFormatException -> L8c
            java.lang.String r8 = "Inconsistent headers ["
            r1.append(r8)     // Catch: java.lang.NumberFormatException -> L8c
            r1.append(r0)     // Catch: java.lang.NumberFormatException -> L8c
            java.lang.String r0 = "] ["
            r1.append(r0)     // Catch: java.lang.NumberFormatException -> L8c
            r1.append(r10)     // Catch: java.lang.NumberFormatException -> L8c
            r1.append(r2)     // Catch: java.lang.NumberFormatException -> L8c
            java.lang.String r0 = r1.toString()     // Catch: java.lang.NumberFormatException -> L8c
            o.ga4.i(r3, r0)     // Catch: java.lang.NumberFormatException -> L8c
            long r4 = java.lang.Math.max(r4, r6)     // Catch: java.lang.NumberFormatException -> L8c
            goto La3
        L8c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unexpected Content-Range ["
            r0.append(r1)
            r0.append(r10)
            r0.append(r2)
            java.lang.String r10 = r0.toString()
            o.ga4.c(r3, r10)
        La3:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.d.i(java.net.HttpURLConnection):long");
    }

    public static URL j(URL url, String str) {
        if (str != null) {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new ProtocolException("Unsupported protocol redirect: " + protocol);
            }
            return url2;
        }
        throw new ProtocolException("Null location redirect");
    }

    public static boolean k(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField(HttpConnection.CONTENT_ENCODING));
    }

    public static void n(HttpURLConnection httpURLConnection, long j) {
        int i = ni8.a;
        if (i != 19 && i != 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j <= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    private int p(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.q;
        if (j != -1) {
            long j2 = j - this.s;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.m.read(bArr, i, i2);
        if (read == -1) {
            if (this.q == -1) {
                return -1;
            }
            throw new EOFException();
        }
        this.s += read;
        c(read);
        return read;
    }

    private void q() {
        if (this.r == this.p) {
            return;
        }
        byte[] bArr = (byte[]) u.getAndSet(null);
        if (bArr == null) {
            bArr = new byte[4096];
        }
        while (true) {
            long j = this.r;
            long j2 = this.p;
            if (j != j2) {
                int read = this.m.read(bArr, 0, (int) Math.min(j2 - j, bArr.length));
                if (!Thread.currentThread().isInterrupted()) {
                    if (read != -1) {
                        this.r += read;
                        c(read);
                    } else {
                        throw new EOFException();
                    }
                } else {
                    throw new InterruptedIOException();
                }
            } else {
                u.set(bArr);
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(DataSpec dataSpec) {
        this.k = dataSpec;
        long j = 0;
        this.s = 0L;
        this.r = 0L;
        e(dataSpec);
        try {
            HttpURLConnection l = l(dataSpec);
            this.l = l;
            try {
                this.f229o = l.getResponseCode();
                String responseMessage = this.l.getResponseMessage();
                int i = this.f229o;
                if (i >= 200 && i <= 299) {
                    this.l.getContentType();
                    if (this.f229o == 200) {
                        long j2 = dataSpec.f;
                        if (j2 != 0) {
                            j = j2;
                        }
                    }
                    this.p = j;
                    boolean k = k(this.l);
                    if (!k) {
                        long j3 = dataSpec.g;
                        long j4 = -1;
                        if (j3 != -1) {
                            this.q = j3;
                        } else {
                            long i2 = i(this.l);
                            if (i2 != -1) {
                                j4 = i2 - this.p;
                            }
                            this.q = j4;
                        }
                    } else {
                        this.q = dataSpec.g;
                    }
                    try {
                        this.m = this.l.getInputStream();
                        if (k) {
                            this.m = new GZIPInputStream(this.m);
                        }
                        this.n = true;
                        f(dataSpec);
                        return this.q;
                    } catch (IOException e) {
                        h();
                        throw new HttpDataSource.HttpDataSourceException(e, dataSpec, 1);
                    }
                }
                Map<String, List<String>> headerFields = this.l.getHeaderFields();
                h();
                HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(this.f229o, responseMessage, headerFields, dataSpec);
                if (this.f229o == 416) {
                    invalidResponseCodeException.initCause(new DataSourceException(0));
                }
                throw invalidResponseCodeException;
            } catch (IOException e2) {
                h();
                throw new HttpDataSource.HttpDataSourceException("Unable to connect", e2, dataSpec, 1);
            }
        } catch (IOException e3) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect", e3, dataSpec, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() {
        try {
            if (this.m != null) {
                n(this.l, g());
                try {
                    this.m.close();
                } catch (IOException e) {
                    throw new HttpDataSource.HttpDataSourceException(e, this.k, 3);
                }
            }
        } finally {
            this.m = null;
            h();
            if (this.n) {
                this.n = false;
                d();
            }
        }
    }

    public final long g() {
        long j = this.q;
        if (j != -1) {
            return j - this.s;
        }
        return j;
    }

    @Override // o.v20, com.google.android.exoplayer2.upstream.a
    public Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.l;
        if (httpURLConnection == null) {
            return Collections.emptyMap();
        }
        return httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.l;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final HttpURLConnection l(DataSpec dataSpec) {
        HttpURLConnection m;
        DataSpec dataSpec2 = dataSpec;
        URL url = new URL(dataSpec2.a.toString());
        int i = dataSpec2.b;
        byte[] bArr = dataSpec2.c;
        long j = dataSpec2.f;
        long j2 = dataSpec2.g;
        boolean d = dataSpec2.d(1);
        if (!this.e) {
            return m(url, i, bArr, j, j2, d, true, dataSpec2.d);
        }
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i2 <= 20) {
                byte[] bArr2 = bArr;
                long j3 = j2;
                long j4 = j;
                m = m(url, i, bArr, j, j2, d, false, dataSpec2.d);
                int responseCode = m.getResponseCode();
                String headerField = m.getHeaderField("Location");
                if ((i != 1 && i != 3) || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308)) {
                    if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                        break;
                    }
                    m.disconnect();
                    url = j(url, headerField);
                    bArr2 = null;
                    i = 1;
                } else {
                    m.disconnect();
                    url = j(url, headerField);
                }
                i2 = i3;
                bArr = bArr2;
                j2 = j3;
                j = j4;
                dataSpec2 = dataSpec;
            } else {
                throw new NoRouteToHostException("Too many redirects: " + i3);
            }
        }
        return m;
    }

    public final HttpURLConnection m(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) {
        String str;
        boolean z3;
        HttpURLConnection o2 = o(url);
        o2.setConnectTimeout(this.f);
        o2.setReadTimeout(this.g);
        HashMap hashMap = new HashMap();
        HttpDataSource.c cVar = this.i;
        if (cVar != null) {
            hashMap.putAll(cVar.a());
        }
        hashMap.putAll(this.j.a());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            o2.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (j != 0 || j2 != -1) {
            String str2 = "bytes=" + j + "-";
            if (j2 != -1) {
                str2 = str2 + ((j + j2) - 1);
            }
            o2.setRequestProperty(Command.HTTP_HEADER_RANGE, str2);
        }
        o2.setRequestProperty("User-Agent", this.h);
        if (z) {
            str = "gzip";
        } else {
            str = "identity";
        }
        o2.setRequestProperty(HttpHeader.KEY_ACCEPT_ENCODING, str);
        o2.setInstanceFollowRedirects(z2);
        if (bArr != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        o2.setDoOutput(z3);
        o2.setRequestMethod(DataSpec.b(i));
        if (bArr != null) {
            o2.setFixedLengthStreamingMode(bArr.length);
            o2.connect();
            OutputStream outputStream = o2.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            o2.connect();
        }
        return o2;
    }

    public HttpURLConnection o(URL url) {
        return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public int read(byte[] bArr, int i, int i2) {
        try {
            q();
            return p(bArr, i, i2);
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException(e, this.k, 2);
        }
    }
}
