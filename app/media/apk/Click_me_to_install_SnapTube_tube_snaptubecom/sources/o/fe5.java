package o;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mbridge.msdk.foundation.download.Command;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import o.di6;
import o.ig0;
/* loaded from: classes2.dex */
public class fe5 extends v20 implements HttpDataSource {
    public static final byte[] r;
    public final ig0.a e;
    public final HttpDataSource.c f;
    public final String g;
    public final gf0 h;
    public final HttpDataSource.c i;
    public DataSpec j;
    public gk6 k;
    public InputStream l;
    public boolean m;
    public long n;

    /* renamed from: o  reason: collision with root package name */
    public long f562o;
    public long p;
    public long q;

    static {
        c82.a("goog.exo.okhttp");
        r = new byte[4096];
    }

    public fe5(ig0.a aVar, String str, gf0 gf0Var, HttpDataSource.c cVar) {
        super(true);
        this.e = (ig0.a) ju.e(aVar);
        this.g = str;
        this.h = gf0Var;
        this.i = cVar;
        this.f = new HttpDataSource.c();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(DataSpec dataSpec) {
        this.j = dataSpec;
        long j = 0;
        this.q = 0L;
        this.p = 0L;
        e(dataSpec);
        try {
            gk6 execute = FirebasePerfOkHttpClient.execute(this.e.a(h(dataSpec)));
            this.k = execute;
            hk6 hk6Var = (hk6) ju.e(execute.a());
            this.l = hk6Var.byteStream();
            int f = execute.f();
            if (!execute.isSuccessful()) {
                Map f2 = execute.t().f();
                g();
                HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(f, execute.v(), f2, dataSpec);
                if (f == 416) {
                    invalidResponseCodeException.initCause(new DataSourceException(0));
                }
                throw invalidResponseCodeException;
            }
            fp4 contentType = hk6Var.contentType();
            if (contentType != null) {
                contentType.toString();
            }
            if (f == 200) {
                long j2 = dataSpec.f;
                if (j2 != 0) {
                    j = j2;
                }
            }
            this.n = j;
            long j3 = dataSpec.g;
            long j4 = -1;
            if (j3 != -1) {
                this.f562o = j3;
            } else {
                long contentLength = hk6Var.contentLength();
                if (contentLength != -1) {
                    j4 = contentLength - this.n;
                }
                this.f562o = j4;
            }
            this.m = true;
            f(dataSpec);
            return this.f562o;
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect", e, dataSpec, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() {
        if (this.m) {
            this.m = false;
            d();
            g();
        }
    }

    public final void g() {
        gk6 gk6Var = this.k;
        if (gk6Var != null) {
            ((hk6) ju.e(gk6Var.a())).close();
            this.k = null;
        }
        this.l = null;
    }

    @Override // o.v20, com.google.android.exoplayer2.upstream.a
    public Map getResponseHeaders() {
        gk6 gk6Var = this.k;
        if (gk6Var == null) {
            return Collections.emptyMap();
        }
        return gk6Var.t().f();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Uri getUri() {
        gk6 gk6Var = this.k;
        if (gk6Var == null) {
            return null;
        }
        return Uri.parse(gk6Var.Z().k().toString());
    }

    public final di6 h(DataSpec dataSpec) {
        long j = dataSpec.f;
        long j2 = dataSpec.g;
        m73 m = m73.m(dataSpec.a.toString());
        if (m != null) {
            di6.a t = new di6.a().t(m);
            gf0 gf0Var = this.h;
            if (gf0Var != null) {
                t.c(gf0Var);
            }
            HashMap hashMap = new HashMap();
            HttpDataSource.c cVar = this.i;
            if (cVar != null) {
                hashMap.putAll(cVar.a());
            }
            hashMap.putAll(this.f.a());
            hashMap.putAll(dataSpec.d);
            for (Map.Entry entry : hashMap.entrySet()) {
                t.h((String) entry.getKey(), (String) entry.getValue());
            }
            if (j != 0 || j2 != -1) {
                String str = "bytes=" + j + "-";
                if (j2 != -1) {
                    str = str + ((j + j2) - 1);
                }
                t.a(Command.HTTP_HEADER_RANGE, str);
            }
            String str2 = this.g;
            if (str2 != null) {
                t.a("User-Agent", str2);
            }
            if (!dataSpec.d(1)) {
                t.a(HttpHeader.KEY_ACCEPT_ENCODING, "identity");
            }
            byte[] bArr = dataSpec.c;
            fi6 fi6Var = null;
            if (bArr != null) {
                fi6Var = fi6.create((fp4) null, bArr);
            } else if (dataSpec.b == 2) {
                fi6Var = fi6.create((fp4) null, ni8.f);
            }
            t.j(dataSpec.a(), fi6Var);
            return t.b();
        }
        throw new HttpDataSource.HttpDataSourceException("Malformed URL", dataSpec, 1);
    }

    public final int i(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f562o;
        if (j != -1) {
            long j2 = j - this.q;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = ((InputStream) ni8.j(this.l)).read(bArr, i, i2);
        if (read == -1) {
            if (this.f562o == -1) {
                return -1;
            }
            throw new EOFException();
        }
        this.q += read;
        c(read);
        return read;
    }

    public final void j() {
        byte[] bArr;
        if (this.p == this.n) {
            return;
        }
        while (true) {
            long j = this.p;
            long j2 = this.n;
            if (j != j2) {
                long j3 = j2 - j;
                int read = ((InputStream) ni8.j(this.l)).read(r, 0, (int) Math.min(j3, bArr.length));
                if (!Thread.currentThread().isInterrupted()) {
                    if (read != -1) {
                        this.p += read;
                        c(read);
                    } else {
                        throw new EOFException();
                    }
                } else {
                    throw new InterruptedIOException();
                }
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public int read(byte[] bArr, int i, int i2) {
        try {
            j();
            return i(bArr, i, i2);
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException(e, (DataSpec) ju.e(this.j), 2);
        }
    }
}
