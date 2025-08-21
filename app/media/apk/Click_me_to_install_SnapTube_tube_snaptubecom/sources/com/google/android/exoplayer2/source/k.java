package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.j;
import com.google.android.exoplayer2.upstream.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.List;
import o.ac2;
import o.dg;
import o.ju;
import o.mc7;
import o.nx1;
import o.r78;
import o.ro4;
import o.so4;
import o.t44;
import o.wf1;
/* loaded from: classes2.dex */
public final class k extends com.google.android.exoplayer2.source.a implements j.c {
    public final Uri f;
    public final a.InterfaceC0227a g;
    public final ac2 h;
    public final com.google.android.exoplayer2.drm.a i;
    public final t44 j;
    public final String k;
    public final int l;
    public final Object m;
    public long n = C.TIME_UNSET;

    /* renamed from: o  reason: collision with root package name */
    public boolean f212o;
    public boolean p;
    public r78 q;

    /* loaded from: classes2.dex */
    public static final class a implements so4 {
        public final a.InterfaceC0227a a;
        public ac2 b;
        public String c;
        public Object d;
        public com.google.android.exoplayer2.drm.a e;
        public t44 f;
        public int g;
        public boolean h;

        public a(a.InterfaceC0227a interfaceC0227a) {
            this(interfaceC0227a, new wf1());
        }

        @Override // o.so4
        public /* synthetic */ so4 a(List list) {
            return ro4.a(this, list);
        }

        @Override // o.so4
        /* renamed from: c */
        public k createMediaSource(Uri uri) {
            this.h = true;
            return new k(uri, this.a, this.b, this.e, this.f, this.c, this.g, this.d);
        }

        public a d(int i) {
            ju.g(!this.h);
            this.g = i;
            return this;
        }

        public a e(String str) {
            ju.g(!this.h);
            this.c = str;
            return this;
        }

        @Override // o.so4
        /* renamed from: f */
        public a b(com.google.android.exoplayer2.drm.a aVar) {
            ju.g(!this.h);
            if (aVar == null) {
                aVar = nx1.d();
            }
            this.e = aVar;
            return this;
        }

        @Override // o.so4
        public int[] getSupportedTypes() {
            return new int[]{3};
        }

        public a(a.InterfaceC0227a interfaceC0227a, ac2 ac2Var) {
            this.a = interfaceC0227a;
            this.b = ac2Var;
            this.e = nx1.d();
            this.f = new com.google.android.exoplayer2.upstream.f();
            this.g = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
        }
    }

    public k(Uri uri, a.InterfaceC0227a interfaceC0227a, ac2 ac2Var, com.google.android.exoplayer2.drm.a aVar, t44 t44Var, String str, int i, Object obj) {
        this.f = uri;
        this.g = interfaceC0227a;
        this.h = ac2Var;
        this.i = aVar;
        this.j = t44Var;
        this.k = str;
        this.l = i;
        this.m = obj;
    }

    @Override // com.google.android.exoplayer2.source.g
    public void g(f fVar) {
        ((j) fVar).O();
    }

    @Override // com.google.android.exoplayer2.source.j.c
    public void k(long j, boolean z, boolean z2) {
        if (j == C.TIME_UNSET) {
            j = this.n;
        }
        if (this.n == j && this.f212o == z && this.p == z2) {
            return;
        }
        w(j, z, z2);
    }

    @Override // com.google.android.exoplayer2.source.g
    public f l(g.a aVar, dg dgVar, long j) {
        com.google.android.exoplayer2.upstream.a createDataSource = this.g.createDataSource();
        r78 r78Var = this.q;
        if (r78Var != null) {
            createDataSource.b(r78Var);
        }
        return new j(this.f, createDataSource, this.h.createExtractors(), this.i, this.j, o(aVar), this, dgVar, this.k, this.l);
    }

    @Override // com.google.android.exoplayer2.source.g
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // com.google.android.exoplayer2.source.a
    public void t(r78 r78Var) {
        this.q = r78Var;
        this.i.prepare();
        w(this.n, this.f212o, this.p);
    }

    @Override // com.google.android.exoplayer2.source.a
    public void v() {
        this.i.release();
    }

    public final void w(long j, boolean z, boolean z2) {
        this.n = j;
        this.f212o = z;
        this.p = z2;
        u(new mc7(this.n, this.f212o, false, this.p, null, this.m));
    }
}
