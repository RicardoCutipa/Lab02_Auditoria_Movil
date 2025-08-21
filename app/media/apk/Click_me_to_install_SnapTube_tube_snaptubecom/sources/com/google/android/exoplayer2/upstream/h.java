package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.Loader;
import java.io.InputStream;
import java.util.Map;
import o.bo7;
import o.ju;
import o.ni8;
import o.uc1;
/* loaded from: classes2.dex */
public final class h implements Loader.e {
    public final DataSpec a;
    public final int b;
    public final bo7 c;
    public final a d;
    public volatile Object e;

    /* loaded from: classes2.dex */
    public interface a {
        Object parse(Uri uri, InputStream inputStream);
    }

    public h(com.google.android.exoplayer2.upstream.a aVar, Uri uri, int i, a aVar2) {
        this(aVar, new DataSpec(uri, 1), i, aVar2);
    }

    public static Object e(com.google.android.exoplayer2.upstream.a aVar, a aVar2, DataSpec dataSpec, int i) {
        h hVar = new h(aVar, dataSpec, i, aVar2);
        hVar.load();
        return ju.e(hVar.c());
    }

    public long a() {
        return this.c.c();
    }

    public Map b() {
        return this.c.e();
    }

    public final Object c() {
        return this.e;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void cancelLoad() {
    }

    public Uri d() {
        return this.c.d();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void load() {
        this.c.f();
        uc1 uc1Var = new uc1(this.c, this.a);
        try {
            uc1Var.b();
            this.e = this.d.parse((Uri) ju.e(this.c.getUri()), uc1Var);
        } finally {
            ni8.o(uc1Var);
        }
    }

    public h(com.google.android.exoplayer2.upstream.a aVar, DataSpec dataSpec, int i, a aVar2) {
        this.c = new bo7(aVar);
        this.a = dataSpec;
        this.b = i;
        this.d = aVar2;
    }
}
