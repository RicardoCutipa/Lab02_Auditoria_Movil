package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.cache.Cache;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.Map;
import o.dz7;
import o.f41;
import o.h41;
import o.nf0;
import o.r78;
import o.rf0;
import o.sc1;
/* loaded from: classes2.dex */
public final class CacheDataSource implements com.google.android.exoplayer2.upstream.a {
    public final Cache a;
    public final com.google.android.exoplayer2.upstream.a b;
    public final com.google.android.exoplayer2.upstream.a c;
    public final com.google.android.exoplayer2.upstream.a d;
    public final nf0 e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public com.google.android.exoplayer2.upstream.a i;
    public boolean j;
    public Uri k;
    public Uri l;
    public int m;
    public byte[] n;

    /* renamed from: o  reason: collision with root package name */
    public Map f228o;
    public int p;
    public String q;
    public long r;
    public long s;
    public rf0 t;
    public boolean u;
    public boolean v;
    public long w;
    public long x;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface CacheIgnoredReason {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Flags {
    }

    /* loaded from: classes2.dex */
    public interface a {
    }

    public CacheDataSource(Cache cache, com.google.android.exoplayer2.upstream.a aVar) {
        this(cache, aVar, 0);
    }

    public static Uri d(Cache cache, String str, Uri uri) {
        Uri b = f41.b(cache.getContentMetadata(str));
        if (b != null) {
            return b;
        }
        return uri;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(DataSpec dataSpec) {
        boolean z;
        try {
            String a2 = this.e.a(dataSpec);
            this.q = a2;
            Uri uri = dataSpec.a;
            this.k = uri;
            this.l = d(this.a, a2, uri);
            this.m = dataSpec.b;
            this.n = dataSpec.c;
            this.f228o = dataSpec.d;
            this.p = dataSpec.i;
            this.r = dataSpec.f;
            int n = n(dataSpec);
            if (n != -1) {
                z = true;
            } else {
                z = false;
            }
            this.v = z;
            if (z) {
                k(n);
            }
            long j = dataSpec.g;
            if (j == -1 && !this.v) {
                long a3 = f41.a(this.a.getContentMetadata(this.q));
                this.s = a3;
                if (a3 != -1) {
                    long j2 = a3 - dataSpec.f;
                    this.s = j2;
                    if (j2 <= 0) {
                        throw new DataSourceException(0);
                    }
                }
                l(false);
                return this.s;
            }
            this.s = j;
            l(false);
            return this.s;
        } catch (Throwable th) {
            e(th);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void b(r78 r78Var) {
        this.b.b(r78Var);
        this.d.b(r78Var);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.exoplayer2.upstream.a, o.rf0] */
    public final void c() {
        com.google.android.exoplayer2.upstream.a aVar = this.i;
        if (aVar == null) {
            return;
        }
        try {
            aVar.close();
        } finally {
            this.i = null;
            this.j = false;
            rf0 rf0Var = this.t;
            if (rf0Var != null) {
                this.a.b(rf0Var);
                this.t = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() {
        this.k = null;
        this.l = null;
        this.m = 1;
        this.n = null;
        this.f228o = Collections.emptyMap();
        this.p = 0;
        this.r = 0L;
        this.q = null;
        j();
        try {
            c();
        } catch (Throwable th) {
            e(th);
            throw th;
        }
    }

    public final void e(Throwable th) {
        if (g() || (th instanceof Cache.CacheException)) {
            this.u = true;
        }
    }

    public final boolean f() {
        if (this.i == this.d) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        if (this.i == this.b) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Map getResponseHeaders() {
        if (h()) {
            return this.d.getResponseHeaders();
        }
        return Collections.emptyMap();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Uri getUri() {
        return this.l;
    }

    public final boolean h() {
        return !g();
    }

    public final boolean i() {
        if (this.i == this.c) {
            return true;
        }
        return false;
    }

    public final void j() {
    }

    public final void k(int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(boolean r22) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CacheDataSource.l(boolean):void");
    }

    public final void m() {
        this.s = 0L;
        if (i()) {
            h41 h41Var = new h41();
            h41.g(h41Var, this.r);
            this.a.c(this.q, h41Var);
        }
    }

    public final int n(DataSpec dataSpec) {
        if (this.g && this.u) {
            return 0;
        }
        if (this.h && dataSpec.g == -1) {
            return 1;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (this.s == 0) {
            return -1;
        }
        try {
            if (this.r >= this.x) {
                l(true);
            }
            int read = this.i.read(bArr, i, i2);
            if (read != -1) {
                if (g()) {
                    this.w += read;
                }
                long j = read;
                this.r += j;
                long j2 = this.s;
                if (j2 != -1) {
                    this.s = j2 - j;
                }
            } else if (this.j) {
                m();
            } else {
                long j3 = this.s;
                if (j3 <= 0) {
                    if (j3 == -1) {
                    }
                }
                c();
                l(false);
                return read(bArr, i, i2);
            }
            return read;
        } catch (IOException e) {
            if (this.j && c.h(e)) {
                m();
                return -1;
            }
            e(e);
            throw e;
        } catch (Throwable th) {
            e(th);
            throw th;
        }
    }

    public CacheDataSource(Cache cache, com.google.android.exoplayer2.upstream.a aVar, int i) {
        this(cache, aVar, new FileDataSource(), new CacheDataSink(cache, 5242880L), i, null);
    }

    public CacheDataSource(Cache cache, com.google.android.exoplayer2.upstream.a aVar, com.google.android.exoplayer2.upstream.a aVar2, sc1 sc1Var, int i, a aVar3) {
        this(cache, aVar, aVar2, sc1Var, i, aVar3, null);
    }

    public CacheDataSource(Cache cache, com.google.android.exoplayer2.upstream.a aVar, com.google.android.exoplayer2.upstream.a aVar2, sc1 sc1Var, int i, a aVar3, nf0 nf0Var) {
        this.f228o = Collections.emptyMap();
        this.a = cache;
        this.b = aVar2;
        this.e = nf0Var == null ? c.a : nf0Var;
        this.f = (i & 1) != 0;
        this.g = (i & 2) != 0;
        this.h = (i & 4) != 0;
        this.d = aVar;
        if (sc1Var != null) {
            this.c = new dz7(aVar, sc1Var);
        } else {
            this.c = null;
        }
    }
}
