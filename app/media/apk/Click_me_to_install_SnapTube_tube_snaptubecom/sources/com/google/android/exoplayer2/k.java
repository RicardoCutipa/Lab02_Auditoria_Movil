package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.vungle.ads.internal.protos.Sdk;
import o.ju;
import o.ni8;
/* loaded from: classes2.dex */
public abstract class k {
    public static final k a = new a();

    /* loaded from: classes2.dex */
    public class a extends k {
        @Override // com.google.android.exoplayer2.k
        public int b(Object obj) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.k
        public b g(int i, b bVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.k
        public int i() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.k
        public Object m(int i) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.k
        public c o(int i, c cVar, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.k
        public int p() {
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public Object a;
        public Object b;
        public int c;
        public long d;
        public long e;
        public AdPlaybackState f = AdPlaybackState.f;

        public int a(int i) {
            return this.f.c[i].a;
        }

        public long b(int i, int i2) {
            AdPlaybackState.a aVar = this.f.c[i];
            if (aVar.a != -1) {
                return aVar.d[i2];
            }
            return com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
        }

        public int c() {
            return this.f.a;
        }

        public int d(long j) {
            return this.f.a(j, this.d);
        }

        public int e(long j) {
            return this.f.b(j, this.d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            if (ni8.e(this.a, bVar.a) && ni8.e(this.b, bVar.b) && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e && ni8.e(this.f, bVar.f)) {
                return true;
            }
            return false;
        }

        public long f(int i) {
            return this.f.b[i];
        }

        public long g() {
            return this.f.d;
        }

        public long h() {
            return C.b(this.d);
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            Object obj = this.a;
            int i = 0;
            if (obj == null) {
                hashCode = 0;
            } else {
                hashCode = obj.hashCode();
            }
            int i2 = (Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + hashCode) * 31;
            Object obj2 = this.b;
            if (obj2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = obj2.hashCode();
            }
            long j = this.d;
            long j2 = this.e;
            int i3 = (((((((i2 + hashCode2) * 31) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            AdPlaybackState adPlaybackState = this.f;
            if (adPlaybackState != null) {
                i = adPlaybackState.hashCode();
            }
            return i3 + i;
        }

        public long i() {
            return this.d;
        }

        public int j(int i) {
            return this.f.c[i].c();
        }

        public int k(int i, int i2) {
            return this.f.c[i].d(i2);
        }

        public long l() {
            return C.b(this.e);
        }

        public long m() {
            return this.e;
        }

        public boolean n(int i) {
            return !this.f.c[i].e();
        }

        public boolean o(int i, int i2) {
            AdPlaybackState.a aVar = this.f.c[i];
            if (aVar.a != -1 && aVar.c[i2] != 0) {
                return true;
            }
            return false;
        }

        public b p(Object obj, Object obj2, int i, long j, long j2) {
            return q(obj, obj2, i, j, j2, AdPlaybackState.f);
        }

        public b q(Object obj, Object obj2, int i, long j, long j2, AdPlaybackState adPlaybackState) {
            this.a = obj;
            this.b = obj2;
            this.c = i;
            this.d = j;
            this.e = j2;
            this.f = adPlaybackState;
            return this;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c {
        public static final Object n = new Object();
        public Object a = n;
        public Object b;
        public Object c;
        public long d;
        public long e;
        public boolean f;
        public boolean g;
        public boolean h;
        public int i;
        public int j;
        public long k;
        public long l;
        public long m;

        public long a() {
            return C.b(this.k);
        }

        public long b() {
            return this.k;
        }

        public long c() {
            return C.b(this.l);
        }

        public long d() {
            return this.m;
        }

        public c e(Object obj, Object obj2, Object obj3, long j, long j2, boolean z, boolean z2, boolean z3, long j3, long j4, int i, int i2, long j5) {
            this.a = obj;
            this.b = obj2;
            this.c = obj3;
            this.d = j;
            this.e = j2;
            this.f = z;
            this.g = z2;
            this.h = z3;
            this.k = j3;
            this.l = j4;
            this.i = i;
            this.j = i2;
            this.m = j5;
            return this;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !c.class.equals(obj.getClass())) {
                return false;
            }
            c cVar = (c) obj;
            if (ni8.e(this.a, cVar.a) && ni8.e(this.b, cVar.b) && ni8.e(this.c, cVar.c) && this.d == cVar.d && this.e == cVar.e && this.f == cVar.f && this.g == cVar.g && this.h == cVar.h && this.k == cVar.k && this.l == cVar.l && this.i == cVar.i && this.j == cVar.j && this.m == cVar.m) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2 = (Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.a.hashCode()) * 31;
            Object obj = this.b;
            int i = 0;
            if (obj == null) {
                hashCode = 0;
            } else {
                hashCode = obj.hashCode();
            }
            int i2 = (hashCode2 + hashCode) * 31;
            Object obj2 = this.c;
            if (obj2 != null) {
                i = obj2.hashCode();
            }
            long j = this.d;
            long j2 = this.e;
            long j3 = this.k;
            long j4 = this.l;
            long j5 = this.m;
            return ((((((((((((((((((((i2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.i) * 31) + this.j) * 31) + ((int) (j5 ^ (j5 >>> 32)));
        }
    }

    public int a(boolean z) {
        if (q()) {
            return -1;
        }
        return 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z) {
        if (q()) {
            return -1;
        }
        return p() - 1;
    }

    public final int d(int i, b bVar, c cVar, int i2, boolean z) {
        int i3 = f(i, bVar).c;
        if (n(i3, cVar).j == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return n(e, cVar).i;
        }
        return i + 1;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == c(z)) {
                        return a(z);
                    }
                    return i + 1;
                }
                throw new IllegalStateException();
            }
            return i;
        } else if (i == c(z)) {
            return -1;
        } else {
            return i + 1;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (kVar.p() != p() || kVar.i() != i()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i = 0; i < p(); i++) {
            if (!n(i, cVar).equals(kVar.n(i, cVar2))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < i(); i2++) {
            if (!g(i2, bVar, true).equals(kVar.g(i2, bVar2, true))) {
                return false;
            }
        }
        return true;
    }

    public final b f(int i, b bVar) {
        return g(i, bVar, false);
    }

    public abstract b g(int i, b bVar, boolean z);

    public b h(Object obj, b bVar) {
        return g(b(obj), bVar, true);
    }

    public int hashCode() {
        c cVar = new c();
        b bVar = new b();
        int p = Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + p();
        for (int i = 0; i < p(); i++) {
            p = (p * 31) + n(i, cVar).hashCode();
        }
        int i2 = (p * 31) + i();
        for (int i3 = 0; i3 < i(); i3++) {
            i2 = (i2 * 31) + g(i3, bVar, true).hashCode();
        }
        return i2;
    }

    public abstract int i();

    public final Pair j(c cVar, b bVar, int i, long j) {
        return (Pair) ju.e(k(cVar, bVar, i, j, 0L));
    }

    public final Pair k(c cVar, b bVar, int i, long j, long j2) {
        ju.c(i, 0, p());
        o(i, cVar, j2);
        if (j == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
            j = cVar.b();
            if (j == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                return null;
            }
        }
        int i2 = cVar.i;
        long d = cVar.d() + j;
        long i3 = g(i2, bVar, true).i();
        while (i3 != com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET && d >= i3 && i2 < cVar.j) {
            d -= i3;
            i2++;
            i3 = g(i2, bVar, true).i();
        }
        return Pair.create(ju.e(bVar.b), Long.valueOf(d));
    }

    public int l(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == a(z)) {
                        return c(z);
                    }
                    return i - 1;
                }
                throw new IllegalStateException();
            }
            return i;
        } else if (i == a(z)) {
            return -1;
        } else {
            return i - 1;
        }
    }

    public abstract Object m(int i);

    public final c n(int i, c cVar) {
        return o(i, cVar, 0L);
    }

    public abstract c o(int i, c cVar, long j);

    public abstract int p();

    public final boolean q() {
        if (p() == 0) {
            return true;
        }
        return false;
    }

    public final boolean r(int i, b bVar, c cVar, int i2, boolean z) {
        if (d(i, bVar, cVar, i2, z) == -1) {
            return true;
        }
        return false;
    }
}
