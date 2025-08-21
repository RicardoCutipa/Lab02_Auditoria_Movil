package o;

import android.os.Handler;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mbridge.msdk.foundation.download.Command;
import com.mobiuspace.youtube.ump.UmpException;
import com.mobiuspace.youtube.ump.proto.MediaHeader;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.mtdownload.impl.StopRequestException;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import o.qc8;
/* loaded from: classes4.dex */
public class p18 extends com.wandoujia.mtdownload.d implements Callable {
    public static final ExecutorService r = bt1.a();
    public Future l;
    public boolean m;
    public long n;

    /* renamed from: o  reason: collision with root package name */
    public long f626o;
    public long p;
    public final boolean q;

    /* loaded from: classes4.dex */
    public class a implements qc8.a {
        public a() {
        }

        @Override // o.qc8.a
        public void a(String str) {
            p18.this.c = str;
            p18.this.H();
        }

        @Override // o.qc8.a
        public void b(MediaHeader mediaHeader) {
            String i = og8.i(p18.this.c, "range");
            Long l = mediaHeader.content_length;
            if ("0-".equals(i) && l.longValue() > 0) {
                p18.this.v(l.longValue());
                p18.this.p(l.longValue());
            }
        }
    }

    public p18(long j, Handler handler, String str, String str2, long j2, long j3, boolean z) {
        super(j, handler, str, str2, j2, j3);
        this.l = null;
        this.q = z;
    }

    public final void F(HttpURLConnection httpURLConnection) {
        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 4.2.1; en-us; Nexus 5 Build/JOP40D) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.166 Mobile Safari/535.19");
        Map f = f();
        if (f != null) {
            for (Map.Entry entry : f.entrySet()) {
                for (String str : (List) entry.getValue()) {
                    if (TextUtils.equals("User-Agent", (CharSequence) entry.getKey())) {
                        httpURLConnection.setRequestProperty("User-Agent", str);
                    } else {
                        httpURLConnection.addRequestProperty((String) entry.getKey(), str);
                    }
                }
            }
        }
        httpURLConnection.setRequestProperty(HttpHeader.KEY_ACCEPT_ENCODING, "identity");
        String e = e();
        if (!TextUtils.isEmpty(e)) {
            httpURLConnection.addRequestProperty("If-Match", e);
        }
        if (!this.q && !tc8.g(this.c)) {
            Pair I = I();
            if (((Long) I.first).longValue() >= 0) {
                httpURLConnection.addRequestProperty(Command.HTTP_HEADER_RANGE, "bytes=" + I.first + "-" + I.second);
            } else if (this.e != 0) {
                throw new RuntimeException("Invalid start: " + this.e);
            }
        }
    }

    public final String G(String str) {
        if (!this.q && !tc8.g(str)) {
            return str;
        }
        Pair I = I();
        if (((Long) I.first).longValue() < 0) {
            if (tc8.g(str)) {
                return og8.p(str, "range", "0-");
            }
            return str;
        }
        return og8.p(str, "range", I.first + "-" + I.second);
    }

    public final void H() {
        boolean z;
        if (g() > 0) {
            z = true;
        } else {
            z = false;
        }
        try {
            String G = G(this.c);
            this.c = G;
            if (tc8.g(G)) {
                this.c += "&rn=" + h();
            }
            URL url = new URL(this.c);
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i < 5) {
                    HttpURLConnection httpURLConnection = null;
                    try {
                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
                        try {
                            httpURLConnection2.setInstanceFollowRedirects(false);
                            httpURLConnection2.setConnectTimeout(10000);
                            httpURLConnection2.setReadTimeout(20000);
                            F(httpURLConnection2);
                            if (tc8.g(this.c)) {
                                httpURLConnection2.setRequestMethod(FirebasePerformance.HttpMethod.POST);
                                httpURLConnection2.setDoOutput(true);
                                OutputStream outputStream = httpURLConnection2.getOutputStream();
                                outputStream.write(tc8.c());
                                outputStream.flush();
                                outputStream.close();
                            }
                            int responseCode = httpURLConnection2.getResponseCode();
                            if (responseCode != 200) {
                                if (responseCode != 206) {
                                    if (responseCode != 307) {
                                        if (responseCode != 403) {
                                            if (responseCode != 412) {
                                                if (responseCode != 416) {
                                                    if (responseCode != 500) {
                                                        if (responseCode != 503) {
                                                            switch (responseCode) {
                                                                case MRAID_ERROR_VALUE:
                                                                case INVALID_IFA_STATUS_VALUE:
                                                                case 303:
                                                                    break;
                                                                default:
                                                                    try {
                                                                        try {
                                                                            StopRequestException.throwUnhandledHttpError(responseCode, httpURLConnection2.getResponseMessage());
                                                                            httpURLConnection2.disconnect();
                                                                            i = i2;
                                                                            continue;
                                                                        } finally {
                                                                            httpURLConnection2.disconnect();
                                                                        }
                                                                    } catch (IOException e) {
                                                                        if (!(e instanceof StopRequestException)) {
                                                                            if ((e instanceof ProtocolException) && e.getMessage().startsWith("Unexpected status line")) {
                                                                                throw new StopRequestException(494, e);
                                                                            }
                                                                            throw new StopRequestException(495, e);
                                                                        }
                                                                        throw ((StopRequestException) e);
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            M(httpURLConnection2);
                                                            throw new StopRequestException((int) PglCryptUtils.COMPRESS_FAILED, httpURLConnection2.getResponseMessage());
                                                        }
                                                    } else {
                                                        throw new StopRequestException(500, httpURLConnection2.getResponseMessage());
                                                    }
                                                } else {
                                                    throw new StopRequestException(489, "Requested range not satisfiable");
                                                }
                                            } else {
                                                throw new StopRequestException(489, "Precondition failed");
                                            }
                                        } else {
                                            throw new StopRequestException(403, httpURLConnection2.getResponseMessage());
                                        }
                                    }
                                    URL url2 = new URL(url, httpURLConnection2.getHeaderField("Location"));
                                    httpURLConnection2.disconnect();
                                    i = i2;
                                    url = url2;
                                } else if (z) {
                                    P(httpURLConnection2);
                                    return;
                                } else {
                                    throw new StopRequestException(489, "Expected OK, but received partial");
                                }
                            } else {
                                boolean e2 = tc8.e(httpURLConnection2.getContentType());
                                if (z && !this.q && !e2) {
                                    throw new StopRequestException(489, "Expected partial, but received OK");
                                }
                                L(httpURLConnection2);
                                P(httpURLConnection2);
                                return;
                            }
                        } catch (IOException unused) {
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw new StopRequestException(498, "Failed to establish connection");
                        }
                    } catch (IOException unused2) {
                    }
                } else {
                    throw new StopRequestException(497, "Too many redirects");
                }
            }
        } catch (MalformedURLException e3) {
            throw new StopRequestException(400, e3);
        }
    }

    public final Pair I() {
        long g = g();
        if (g > 0) {
            return new Pair(Long.valueOf(this.e), Long.valueOf((this.e + g) - 1));
        }
        return new Pair(-1L, -1L);
    }

    public final int J(int i) {
        if (i != -2) {
            if (i != -1) {
                return Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE;
            }
            return 602;
        }
        return 601;
    }

    public final void K() {
        o(this.n);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void L(java.net.HttpURLConnection r6) {
        /*
            r5 = this;
            java.lang.String r0 = "ETag"
            java.lang.String r0 = r6.getHeaderField(r0)
            r5.t(r0)
            java.lang.String r0 = "Content-Length"
            java.lang.String r6 = r6.getHeaderField(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r1 = 0
            if (r0 != 0) goto L21
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Exception -> L20
            long r3 = r6.longValue()     // Catch: java.lang.Exception -> L20
            goto L22
        L20:
        L21:
            r3 = r1
        L22:
            int r6 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r6 <= 0) goto L2c
            r5.v(r3)
            r5.p(r3)
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.p18.L(java.net.HttpURLConnection):void");
    }

    public final void N() {
        try {
            H();
            n();
        } catch (StopRequestException e) {
            m(e);
        } catch (Exception e2) {
            m(new StopRequestException(491, e2));
        }
    }

    public final void O(InputStream inputStream, RandomAccessFile randomAccessFile, FileDescriptor fileDescriptor, String str) {
        qc8 qc8Var;
        int e;
        byte[] bArr = new byte[65536];
        if (tc8.e(str)) {
            qc8Var = new qc8(new rp7(inputStream));
            qc8Var.l(new a());
        } else {
            qc8Var = null;
        }
        while (true) {
            synchronized (this) {
                try {
                    if (this.m || (g() > 0 && this.n >= g())) {
                        break;
                    }
                    if (qc8Var != null) {
                        try {
                            e = qc8Var.e(bArr, 0, 65536);
                        } catch (UmpException e2) {
                            throw new StopRequestException(J(e2.getErrorCode()), e2);
                        } catch (IOException e3) {
                            throw new StopRequestException(495, "Failed to reading response: " + e3, e3);
                        }
                    } else {
                        e = inputStream.read(bArr);
                    }
                    if (e != -1) {
                        try {
                            randomAccessFile.write(bArr, 0, e);
                            this.n += e;
                            vb6 a2 = ns1.a();
                            if (a2 != null) {
                                a2.a(e * 8);
                            }
                            Q(fileDescriptor);
                        } catch (IOException e4) {
                            if (this.h != null) {
                                this.h.log("write error | e=" + e4 + " | parentExist=" + new File(this.d).getParentFile().exists() + " | path=" + this.d);
                            }
                            if (e4.toString().contains("ENOSPC")) {
                                throw new StopRequestException(198, "failed to write file", e4);
                            }
                            throw new StopRequestException(492, "failed to write file", e4);
                        }
                    } else {
                        return;
                    }
                } finally {
                }
            }
        }
    }

    public final void P(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        Closeable closeable;
        FileDescriptor fileDescriptor = null;
        try {
            try {
                try {
                    inputStream = httpURLConnection.getInputStream();
                } catch (Throwable th) {
                    th = th;
                    inputStream = null;
                    closeable = null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (this.e > 0 && !new File(this.d).exists()) {
                    throw new StopRequestException(499, "can't resume downloading since file does not exist");
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.d, "rw");
                try {
                    randomAccessFile.seek(this.e);
                    FileDescriptor fd = randomAccessFile.getFD();
                    O(inputStream, randomAccessFile, fd, httpURLConnection.getContentType());
                    if (fd != null) {
                        try {
                            fd.sync();
                            K();
                        } catch (SyncFailedException unused) {
                        }
                    }
                    ri8.a(inputStream);
                    ri8.a(randomAccessFile);
                } catch (IOException e) {
                    e = e;
                    if (this.h != null) {
                        this.h.log("create error | e=" + e.toString() + " | parentExist=" + new File(this.d).getParentFile().exists() + " | path=" + this.d);
                    }
                    throw new StopRequestException(492, "failed to create file", e);
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
                closeable = null;
                if (0 != 0) {
                    try {
                        fileDescriptor.sync();
                        K();
                    } catch (SyncFailedException unused2) {
                    }
                }
                ri8.a(inputStream);
                ri8.a(closeable);
                throw th;
            }
        } catch (IOException e3) {
            throw new StopRequestException(495, e3);
        }
    }

    public final void Q(FileDescriptor fileDescriptor) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.n - this.f626o;
        long j2 = elapsedRealtime - this.p;
        if (j > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH || j2 > 550) {
            K();
            this.f626o = this.n;
            this.p = elapsedRealtime;
        }
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        if (this.m) {
            return "";
        }
        N();
        return "";
    }

    @Override // com.wandoujia.mtdownload.d
    public boolean j() {
        if (this.l != null) {
            return true;
        }
        return false;
    }

    @Override // com.wandoujia.mtdownload.d
    public void q() {
        try {
            Future future = this.l;
            if (future != null) {
                future.get();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.wandoujia.mtdownload.d
    public void r() {
        if (this.l == null) {
            this.l = r.submit(this);
        }
    }

    @Override // com.wandoujia.mtdownload.d
    public void s() {
        synchronized (this) {
            this.m = true;
        }
    }

    public final void M(HttpURLConnection httpURLConnection) {
    }
}
