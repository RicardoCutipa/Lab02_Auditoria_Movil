package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import o.if0;
import o.nf0;
import o.sc1;
/* loaded from: classes2.dex */
public final class a implements a.InterfaceC0227a {
    public final Cache a;
    public final a.InterfaceC0227a b;
    public final a.InterfaceC0227a c;
    public final int d;
    public final sc1.a e;
    public final nf0 f;

    public a(Cache cache, a.InterfaceC0227a interfaceC0227a, int i) {
        this(cache, interfaceC0227a, new FileDataSource.a(), new if0(cache, 5242880L), i, null);
    }

    @Override // com.google.android.exoplayer2.upstream.a.InterfaceC0227a
    /* renamed from: a */
    public CacheDataSource createDataSource() {
        sc1 createDataSink;
        Cache cache = this.a;
        com.google.android.exoplayer2.upstream.a createDataSource = this.b.createDataSource();
        com.google.android.exoplayer2.upstream.a createDataSource2 = this.c.createDataSource();
        sc1.a aVar = this.e;
        if (aVar == null) {
            createDataSink = null;
        } else {
            createDataSink = aVar.createDataSink();
        }
        return new CacheDataSource(cache, createDataSource, createDataSource2, createDataSink, this.d, null, this.f);
    }

    public a(Cache cache, a.InterfaceC0227a interfaceC0227a, a.InterfaceC0227a interfaceC0227a2, sc1.a aVar, int i, CacheDataSource.a aVar2) {
        this(cache, interfaceC0227a, interfaceC0227a2, aVar, i, aVar2, null);
    }

    public a(Cache cache, a.InterfaceC0227a interfaceC0227a, a.InterfaceC0227a interfaceC0227a2, sc1.a aVar, int i, CacheDataSource.a aVar2, nf0 nf0Var) {
        this.a = cache;
        this.b = interfaceC0227a;
        this.c = interfaceC0227a2;
        this.e = aVar;
        this.d = i;
        this.f = nf0Var;
    }
}
