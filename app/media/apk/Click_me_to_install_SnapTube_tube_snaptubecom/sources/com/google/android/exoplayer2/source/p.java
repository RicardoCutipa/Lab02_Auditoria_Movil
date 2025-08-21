package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.a;
import o.dg;
import o.ju;
import o.mc7;
import o.r78;
import o.t44;
/* loaded from: classes2.dex */
public final class p extends com.google.android.exoplayer2.source.a {
    public final DataSpec f;
    public final a.InterfaceC0227a g;
    public final Format h;
    public final long i;
    public final t44 j;
    public final boolean k;
    public final com.google.android.exoplayer2.k l;
    public final Object m;
    public r78 n;

    /* loaded from: classes2.dex */
    public static final class b {
        public final a.InterfaceC0227a a;
        public t44 b = new com.google.android.exoplayer2.upstream.f();
        public boolean c;
        public boolean d;
        public Object e;

        public b(a.InterfaceC0227a interfaceC0227a) {
            this.a = (a.InterfaceC0227a) ju.e(interfaceC0227a);
        }

        public p a(Uri uri, Format format, long j) {
            this.d = true;
            return new p(uri, this.a, format, j, this.b, this.c, this.e);
        }
    }

    @Override // com.google.android.exoplayer2.source.g
    public void g(f fVar) {
        ((o) fVar).l();
    }

    @Override // com.google.android.exoplayer2.source.g
    public f l(g.a aVar, dg dgVar, long j) {
        return new o(this.f, this.g, this.n, this.h, this.i, this.j, o(aVar), this.k);
    }

    @Override // com.google.android.exoplayer2.source.g
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // com.google.android.exoplayer2.source.a
    public void t(r78 r78Var) {
        this.n = r78Var;
        u(this.l);
    }

    @Override // com.google.android.exoplayer2.source.a
    public void v() {
    }

    public p(Uri uri, a.InterfaceC0227a interfaceC0227a, Format format, long j, t44 t44Var, boolean z, Object obj) {
        this.g = interfaceC0227a;
        this.h = format;
        this.i = j;
        this.j = t44Var;
        this.k = z;
        this.m = obj;
        this.f = new DataSpec(uri, 1);
        this.l = new mc7(j, true, false, false, null, obj);
    }
}
