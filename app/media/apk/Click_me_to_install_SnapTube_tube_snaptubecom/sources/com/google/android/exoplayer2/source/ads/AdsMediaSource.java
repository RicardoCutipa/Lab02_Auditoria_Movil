package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.ads.a;
import com.google.android.exoplayer2.source.e;
import com.google.android.exoplayer2.source.f;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import o.dg;
import o.ee;
import o.ju;
import o.lc7;
import o.r78;
import o.so4;
/* loaded from: classes2.dex */
public final class AdsMediaSource extends com.google.android.exoplayer2.source.c {
    public static final g.a s = new g.a(new Object());
    public final g i;
    public final so4 j;
    public final com.google.android.exoplayer2.source.ads.a k;
    public final a.InterfaceC0215a l;

    /* renamed from: o  reason: collision with root package name */
    public c f204o;
    public k p;
    public AdPlaybackState q;
    public final Handler m = new Handler(Looper.getMainLooper());
    public final k.b n = new k.b();
    public a[][] r = new a[0];

    /* loaded from: classes2.dex */
    public static final class AdLoadException extends IOException {
        public static final int TYPE_AD = 0;
        public static final int TYPE_AD_GROUP = 1;
        public static final int TYPE_ALL_ADS = 2;
        public static final int TYPE_UNEXPECTED = 3;
        public final int type;

        @Documented
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes2.dex */
        public @interface Type {
        }

        public AdLoadException(int i, Exception exc) {
            super(exc);
            this.type = i;
        }

        public static AdLoadException createForAd(Exception exc) {
            return new AdLoadException(0, exc);
        }

        public static AdLoadException createForAdGroup(Exception exc, int i) {
            return new AdLoadException(1, new IOException("Failed to load ad group " + i, exc));
        }

        public static AdLoadException createForAllAds(Exception exc) {
            return new AdLoadException(2, exc);
        }

        public static AdLoadException createForUnexpected(RuntimeException runtimeException) {
            return new AdLoadException(3, runtimeException);
        }

        public RuntimeException getRuntimeExceptionForUnexpected() {
            boolean z;
            if (this.type == 3) {
                z = true;
            } else {
                z = false;
            }
            ju.g(z);
            return (RuntimeException) ju.e(getCause());
        }
    }

    /* loaded from: classes2.dex */
    public final class a {
        public final g a;
        public final List b = new ArrayList();
        public k c;

        public a(g gVar) {
            this.a = gVar;
        }

        public f a(Uri uri, g.a aVar, dg dgVar, long j) {
            e eVar = new e(this.a, aVar, dgVar, j);
            eVar.l(new b(uri, aVar.b, aVar.c));
            this.b.add(eVar);
            k kVar = this.c;
            if (kVar != null) {
                eVar.b(new g.a(kVar.m(0), aVar.d));
            }
            return eVar;
        }

        public long b() {
            k kVar = this.c;
            if (kVar == null) {
                return C.TIME_UNSET;
            }
            return kVar.f(0, AdsMediaSource.this.n).i();
        }

        public void c(k kVar) {
            boolean z = true;
            if (kVar.i() != 1) {
                z = false;
            }
            ju.a(z);
            if (this.c == null) {
                Object m = kVar.m(0);
                for (int i = 0; i < this.b.size(); i++) {
                    e eVar = (e) this.b.get(i);
                    eVar.b(new g.a(m, eVar.b.d));
                }
            }
            this.c = kVar;
        }

        public boolean d() {
            return this.b.isEmpty();
        }

        public void e(e eVar) {
            this.b.remove(eVar);
            eVar.k();
        }
    }

    /* loaded from: classes2.dex */
    public final class b implements e.a {
        public final Uri a;
        public final int b;
        public final int c;

        public b(Uri uri, int i, int i2) {
            this.a = uri;
            this.b = i;
            this.c = i2;
        }

        @Override // com.google.android.exoplayer2.source.e.a
        public void a(g.a aVar, final IOException iOException) {
            AdsMediaSource.this.o(aVar).E(new DataSpec(this.a), this.a, Collections.emptyMap(), 6, -1L, 0L, 0L, AdLoadException.createForAd(iOException), true);
            AdsMediaSource.this.m.post(new Runnable() { // from class: o.re
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.b.this.c(iOException);
                }
            });
        }

        public final /* synthetic */ void c(IOException iOException) {
            AdsMediaSource.this.k.handlePrepareError(this.b, this.c, iOException);
        }
    }

    /* loaded from: classes2.dex */
    public final class c implements a.b {
        public final Handler a = new Handler();
        public volatile boolean b;

        public c() {
        }

        @Override // com.google.android.exoplayer2.source.ads.a.b
        public void a(final AdPlaybackState adPlaybackState) {
            if (this.b) {
                return;
            }
            this.a.post(new Runnable() { // from class: o.se
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.c.this.d(adPlaybackState);
                }
            });
        }

        @Override // com.google.android.exoplayer2.source.ads.a.b
        public void b(AdLoadException adLoadException, DataSpec dataSpec) {
            if (this.b) {
                return;
            }
            AdsMediaSource.this.o(null).E(dataSpec, dataSpec.a, Collections.emptyMap(), 6, SystemClock.elapsedRealtime(), 0L, 0L, adLoadException, true);
        }

        public final /* synthetic */ void d(AdPlaybackState adPlaybackState) {
            if (!this.b) {
                AdsMediaSource.this.Q(adPlaybackState);
            }
        }

        public void e() {
            this.b = true;
            this.a.removeCallbacksAndMessages(null);
        }

        @Override // com.google.android.exoplayer2.source.ads.a.b
        public /* synthetic */ void onAdClicked() {
            ee.a(this);
        }

        @Override // com.google.android.exoplayer2.source.ads.a.b
        public /* synthetic */ void onAdTapped() {
            ee.b(this);
        }
    }

    public AdsMediaSource(g gVar, so4 so4Var, com.google.android.exoplayer2.source.ads.a aVar, a.InterfaceC0215a interfaceC0215a) {
        this.i = gVar;
        this.j = so4Var;
        this.k = aVar;
        this.l = interfaceC0215a;
        aVar.setSupportedContentTypes(so4Var.getSupportedTypes());
    }

    public final long[][] M() {
        long b2;
        long[][] jArr = new long[this.r.length];
        int i = 0;
        while (true) {
            a[][] aVarArr = this.r;
            if (i < aVarArr.length) {
                jArr[i] = new long[aVarArr[i].length];
                int i2 = 0;
                while (true) {
                    a[] aVarArr2 = this.r[i];
                    if (i2 < aVarArr2.length) {
                        a aVar = aVarArr2[i2];
                        long[] jArr2 = jArr[i];
                        if (aVar == null) {
                            b2 = C.TIME_UNSET;
                        } else {
                            b2 = aVar.b();
                        }
                        jArr2[i2] = b2;
                        i2++;
                    }
                }
                i++;
            } else {
                return jArr;
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.c
    /* renamed from: N */
    public g.a x(g.a aVar, g.a aVar2) {
        if (!aVar.b()) {
            return aVar2;
        }
        return aVar;
    }

    public final /* synthetic */ void O(c cVar) {
        this.k.b(cVar, this.l);
    }

    public final void P() {
        k kVar = this.p;
        AdPlaybackState adPlaybackState = this.q;
        if (adPlaybackState != null && kVar != null) {
            AdPlaybackState e = adPlaybackState.e(M());
            this.q = e;
            if (e.a != 0) {
                kVar = new lc7(kVar, this.q);
            }
            u(kVar);
        }
    }

    public final void Q(AdPlaybackState adPlaybackState) {
        if (this.q == null) {
            a[][] aVarArr = new a[adPlaybackState.a];
            this.r = aVarArr;
            Arrays.fill(aVarArr, new a[0]);
        }
        this.q = adPlaybackState;
        P();
    }

    @Override // com.google.android.exoplayer2.source.c
    /* renamed from: R */
    public void B(g.a aVar, g gVar, k kVar) {
        if (aVar.b()) {
            int i = aVar.b;
            ((a) ju.e(this.r[i][aVar.c])).c(kVar);
        } else {
            boolean z = true;
            if (kVar.i() != 1) {
                z = false;
            }
            ju.a(z);
            this.p = kVar;
        }
        P();
    }

    @Override // com.google.android.exoplayer2.source.g
    public void g(f fVar) {
        e eVar = (e) fVar;
        g.a aVar = eVar.b;
        if (aVar.b()) {
            a aVar2 = (a) ju.e(this.r[aVar.b][aVar.c]);
            aVar2.e(eVar);
            if (aVar2.d()) {
                D(aVar);
                this.r[aVar.b][aVar.c] = null;
                return;
            }
            return;
        }
        eVar.k();
    }

    @Override // com.google.android.exoplayer2.source.g
    public f l(g.a aVar, dg dgVar, long j) {
        a aVar2;
        AdPlaybackState adPlaybackState = (AdPlaybackState) ju.e(this.q);
        if (adPlaybackState.a > 0 && aVar.b()) {
            int i = aVar.b;
            int i2 = aVar.c;
            Uri uri = (Uri) ju.e(adPlaybackState.c[i].b[i2]);
            a[][] aVarArr = this.r;
            a[] aVarArr2 = aVarArr[i];
            if (aVarArr2.length <= i2) {
                aVarArr[i] = (a[]) Arrays.copyOf(aVarArr2, i2 + 1);
            }
            a aVar3 = this.r[i][i2];
            if (aVar3 == null) {
                g createMediaSource = this.j.createMediaSource(uri);
                aVar2 = new a(createMediaSource);
                this.r[i][i2] = aVar2;
                C(aVar, createMediaSource);
            } else {
                aVar2 = aVar3;
            }
            return aVar2.a(uri, aVar, dgVar, j);
        }
        e eVar = new e(this.i, aVar, dgVar, j);
        eVar.b(aVar);
        return eVar;
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    public void t(r78 r78Var) {
        super.t(r78Var);
        final c cVar = new c();
        this.f204o = cVar;
        C(s, this.i);
        this.m.post(new Runnable() { // from class: o.pe
            @Override // java.lang.Runnable
            public final void run() {
                AdsMediaSource.this.O(cVar);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    public void v() {
        super.v();
        ((c) ju.e(this.f204o)).e();
        this.f204o = null;
        this.p = null;
        this.q = null;
        this.r = new a[0];
        Handler handler = this.m;
        final com.google.android.exoplayer2.source.ads.a aVar = this.k;
        Objects.requireNonNull(aVar);
        handler.post(new Runnable() { // from class: o.qe
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.exoplayer2.source.ads.a.this.stop();
            }
        });
    }
}
