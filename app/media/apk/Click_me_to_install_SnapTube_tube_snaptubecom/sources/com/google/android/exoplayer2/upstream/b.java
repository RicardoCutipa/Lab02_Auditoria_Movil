package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import o.ga4;
import o.ju;
import o.ni8;
import o.r78;
import o.rc1;
/* loaded from: classes2.dex */
public final class b implements a {
    public final Context a;
    public final List b = new ArrayList();
    public final a c;
    public a d;
    public a e;
    public a f;
    public a g;
    public a h;
    public a i;
    public a j;
    public a k;

    public b(Context context, a aVar) {
        this.a = context.getApplicationContext();
        this.c = (a) ju.e(aVar);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(DataSpec dataSpec) {
        boolean z;
        if (this.k == null) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        String scheme = dataSpec.a.getScheme();
        if (ni8.n0(dataSpec.a)) {
            String path = dataSpec.a.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                this.k = d();
            } else {
                this.k = g();
            }
        } else if ("asset".equals(scheme)) {
            this.k = d();
        } else if ("content".equals(scheme)) {
            this.k = e();
        } else if ("rtmp".equals(scheme)) {
            this.k = i();
        } else if ("udp".equals(scheme)) {
            this.k = j();
        } else if ("data".equals(scheme)) {
            this.k = f();
        } else if (com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(scheme)) {
            this.k = h();
        } else {
            this.k = this.c;
        }
        return this.k.a(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void b(r78 r78Var) {
        this.c.b(r78Var);
        this.b.add(r78Var);
        k(this.d, r78Var);
        k(this.e, r78Var);
        k(this.f, r78Var);
        k(this.g, r78Var);
        k(this.h, r78Var);
        k(this.i, r78Var);
        k(this.j, r78Var);
    }

    public final void c(a aVar) {
        for (int i = 0; i < this.b.size(); i++) {
            aVar.b((r78) this.b.get(i));
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() {
        a aVar = this.k;
        if (aVar != null) {
            try {
                aVar.close();
            } finally {
                this.k = null;
            }
        }
    }

    public final a d() {
        if (this.e == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.a);
            this.e = assetDataSource;
            c(assetDataSource);
        }
        return this.e;
    }

    public final a e() {
        if (this.f == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.a);
            this.f = contentDataSource;
            c(contentDataSource);
        }
        return this.f;
    }

    public final a f() {
        if (this.i == null) {
            rc1 rc1Var = new rc1();
            this.i = rc1Var;
            c(rc1Var);
        }
        return this.i;
    }

    public final a g() {
        if (this.d == null) {
            FileDataSource fileDataSource = new FileDataSource();
            this.d = fileDataSource;
            c(fileDataSource);
        }
        return this.d;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Map getResponseHeaders() {
        a aVar = this.k;
        if (aVar == null) {
            return Collections.emptyMap();
        }
        return aVar.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Uri getUri() {
        a aVar = this.k;
        if (aVar == null) {
            return null;
        }
        return aVar.getUri();
    }

    public final a h() {
        if (this.j == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.a);
            this.j = rawResourceDataSource;
            c(rawResourceDataSource);
        }
        return this.j;
    }

    public final a i() {
        if (this.g == null) {
            try {
                a aVar = (a) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.g = aVar;
                c(aVar);
            } catch (ClassNotFoundException unused) {
                ga4.i("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.g == null) {
                this.g = this.c;
            }
        }
        return this.g;
    }

    public final a j() {
        if (this.h == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.h = udpDataSource;
            c(udpDataSource);
        }
        return this.h;
    }

    public final void k(a aVar, r78 r78Var) {
        if (aVar != null) {
            aVar.b(r78Var);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public int read(byte[] bArr, int i, int i2) {
        return ((a) ju.e(this.k)).read(bArr, i, i2);
    }
}
