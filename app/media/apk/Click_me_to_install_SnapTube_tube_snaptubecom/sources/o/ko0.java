package o;

import android.os.Looper;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.h;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.upstream.Loader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public class ko0 implements ar6, com.google.android.exoplayer2.source.n, Loader.b, Loader.f {
    public final int a;
    public final int[] b;
    public final Format[] c;
    public final boolean[] d;
    public final lo0 e;
    public final n.a f;
    public final h.a g;
    public final t44 h;
    public final Loader i = new Loader("Loader:ChunkSampleStream");
    public final io0 j = new io0();
    public final ArrayList k;
    public final List l;
    public final com.google.android.exoplayer2.source.m m;
    public final com.google.android.exoplayer2.source.m[] n;

    /* renamed from: o  reason: collision with root package name */
    public final m50 f596o;
    public Format p;
    public b q;
    public long r;
    public long s;
    public int t;
    public long u;
    public boolean v;

    /* loaded from: classes2.dex */
    public interface b {
        void b(ko0 ko0Var);
    }

    public ko0(int i, int[] iArr, Format[] formatArr, lo0 lo0Var, n.a aVar, dg dgVar, long j, com.google.android.exoplayer2.drm.a aVar2, t44 t44Var, h.a aVar3) {
        int length;
        this.a = i;
        this.b = iArr;
        this.c = formatArr;
        this.e = lo0Var;
        this.f = aVar;
        this.g = aVar3;
        this.h = t44Var;
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.l = Collections.unmodifiableList(arrayList);
        int i2 = 0;
        if (iArr == null) {
            length = 0;
        } else {
            length = iArr.length;
        }
        this.n = new com.google.android.exoplayer2.source.m[length];
        this.d = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        com.google.android.exoplayer2.source.m[] mVarArr = new com.google.android.exoplayer2.source.m[i3];
        com.google.android.exoplayer2.source.m mVar = new com.google.android.exoplayer2.source.m(dgVar, (Looper) ju.e(Looper.myLooper()), aVar2);
        this.m = mVar;
        iArr2[0] = i;
        mVarArr[0] = mVar;
        while (i2 < length) {
            com.google.android.exoplayer2.source.m mVar2 = new com.google.android.exoplayer2.source.m(dgVar, (Looper) ju.e(Looper.myLooper()), nx1.d());
            this.n[i2] = mVar2;
            int i4 = i2 + 1;
            mVarArr[i4] = mVar2;
            iArr2[i4] = iArr[i2];
            i2 = i4;
        }
        this.f596o = new m50(iArr2, mVarArr);
        this.r = j;
        this.s = j;
    }

    private boolean s(go0 go0Var) {
        return go0Var instanceof k50;
    }

    public void A() {
        B(null);
    }

    public void B(b bVar) {
        this.q = bVar;
        this.m.J();
        for (com.google.android.exoplayer2.source.m mVar : this.n) {
            mVar.J();
        }
        this.i.l(this);
    }

    public void C(long j) {
        k50 k50Var;
        boolean z;
        boolean S;
        this.s = j;
        if (t()) {
            this.r = j;
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            k50Var = (k50) this.k.get(i2);
            int i3 = (k50Var.f > j ? 1 : (k50Var.f == j ? 0 : -1));
            if (i3 == 0 && k50Var.j == C.TIME_UNSET) {
                break;
            } else if (i3 > 0) {
                break;
            }
        }
        k50Var = null;
        if (k50Var != null) {
            S = this.m.R(k50Var.g(0));
            this.u = 0L;
        } else {
            com.google.android.exoplayer2.source.m mVar = this.m;
            if (j < getNextLoadPositionUs()) {
                z = true;
            } else {
                z = false;
            }
            S = mVar.S(j, z);
            this.u = this.s;
        }
        if (S) {
            this.t = z(this.m.x(), 0);
            com.google.android.exoplayer2.source.m[] mVarArr = this.n;
            int length = mVarArr.length;
            while (i < length) {
                mVarArr[i].S(j, true);
                i++;
            }
            return;
        }
        this.r = j;
        this.v = false;
        this.k.clear();
        this.t = 0;
        if (this.i.i()) {
            this.i.e();
            return;
        }
        this.i.f();
        this.m.O();
        com.google.android.exoplayer2.source.m[] mVarArr2 = this.n;
        int length2 = mVarArr2.length;
        while (i < length2) {
            mVarArr2[i].O();
            i++;
        }
    }

    public a D(long j, int i) {
        for (int i2 = 0; i2 < this.n.length; i2++) {
            if (this.b[i2] == i) {
                ju.g(!this.d[i2]);
                this.d[i2] = true;
                this.n[i2].S(j, true);
                return new a(this, this.n[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    public long a(long j, i17 i17Var) {
        return this.e.a(j, i17Var);
    }

    @Override // o.ar6
    public int c(yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (t()) {
            return -3;
        }
        u();
        return this.m.K(yp2Var, decoderInputBuffer, z, this.v, this.u);
    }

    @Override // com.google.android.exoplayer2.source.n
    public boolean continueLoading(long j) {
        List list;
        long j2;
        if (this.v || this.i.i() || this.i.h()) {
            return false;
        }
        boolean t = t();
        if (t) {
            list = Collections.emptyList();
            j2 = this.r;
        } else {
            list = this.l;
            j2 = q().g;
        }
        this.e.e(j, j2, list, this.j);
        io0 io0Var = this.j;
        boolean z = io0Var.b;
        go0 go0Var = io0Var.a;
        io0Var.a();
        if (z) {
            this.r = C.TIME_UNSET;
            this.v = true;
            return true;
        } else if (go0Var == null) {
            return false;
        } else {
            if (s(go0Var)) {
                k50 k50Var = (k50) go0Var;
                if (t) {
                    long j3 = k50Var.f;
                    long j4 = this.r;
                    if (j3 == j4) {
                        j4 = 0;
                    }
                    this.u = j4;
                    this.r = C.TIME_UNSET;
                }
                k50Var.i(this.f596o);
                this.k.add(k50Var);
            } else if (go0Var instanceof am3) {
                ((am3) go0Var).e(this.f596o);
            }
            this.g.G(go0Var.a, go0Var.b, this.a, go0Var.c, go0Var.d, go0Var.e, go0Var.f, go0Var.g, this.i.m(go0Var, this, this.h.b(go0Var.b)));
            return true;
        }
    }

    public void discardBuffer(long j, boolean z) {
        if (t()) {
            return;
        }
        int t = this.m.t();
        this.m.m(j, z, true);
        int t2 = this.m.t();
        if (t2 > t) {
            long u = this.m.u();
            int i = 0;
            while (true) {
                com.google.android.exoplayer2.source.m[] mVarArr = this.n;
                if (i >= mVarArr.length) {
                    break;
                }
                mVarArr[i].m(u, z, this.d[i]);
                i++;
            }
        }
        n(t2);
    }

    @Override // com.google.android.exoplayer2.source.n
    public long getBufferedPositionUs() {
        if (this.v) {
            return Long.MIN_VALUE;
        }
        if (t()) {
            return this.r;
        }
        long j = this.s;
        k50 q = q();
        if (!q.f()) {
            if (this.k.size() > 1) {
                ArrayList arrayList = this.k;
                q = (k50) arrayList.get(arrayList.size() - 2);
            } else {
                q = null;
            }
        }
        if (q != null) {
            j = Math.max(j, q.g);
        }
        return Math.max(j, this.m.v());
    }

    @Override // com.google.android.exoplayer2.source.n
    public long getNextLoadPositionUs() {
        if (t()) {
            return this.r;
        }
        if (this.v) {
            return Long.MIN_VALUE;
        }
        return q().g;
    }

    @Override // com.google.android.exoplayer2.source.n
    public boolean isLoading() {
        return this.i.i();
    }

    @Override // o.ar6
    public boolean isReady() {
        if (!t() && this.m.E(this.v)) {
            return true;
        }
        return false;
    }

    @Override // o.ar6
    public void maybeThrowError() {
        this.i.maybeThrowError();
        this.m.G();
        if (!this.i.i()) {
            this.e.maybeThrowError();
        }
    }

    public final void n(int i) {
        int min = Math.min(z(i, 0), this.t);
        if (min > 0) {
            ni8.C0(this.k, 0, min);
            this.t -= min;
        }
    }

    public final k50 o(int i) {
        k50 k50Var = (k50) this.k.get(i);
        ArrayList arrayList = this.k;
        ni8.C0(arrayList, i, arrayList.size());
        this.t = Math.max(this.t, this.k.size());
        int i2 = 0;
        this.m.q(k50Var.g(0));
        while (true) {
            com.google.android.exoplayer2.source.m[] mVarArr = this.n;
            if (i2 < mVarArr.length) {
                com.google.android.exoplayer2.source.m mVar = mVarArr[i2];
                i2++;
                mVar.q(k50Var.g(i2));
            } else {
                return k50Var;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.f
    public void onLoaderReleased() {
        this.m.M();
        for (com.google.android.exoplayer2.source.m mVar : this.n) {
            mVar.M();
        }
        b bVar = this.q;
        if (bVar != null) {
            bVar.b(this);
        }
    }

    public lo0 p() {
        return this.e;
    }

    public final k50 q() {
        ArrayList arrayList = this.k;
        return (k50) arrayList.get(arrayList.size() - 1);
    }

    public final boolean r(int i) {
        int x;
        k50 k50Var = (k50) this.k.get(i);
        if (this.m.x() > k50Var.g(0)) {
            return true;
        }
        int i2 = 0;
        do {
            com.google.android.exoplayer2.source.m[] mVarArr = this.n;
            if (i2 >= mVarArr.length) {
                return false;
            }
            x = mVarArr[i2].x();
            i2++;
        } while (x <= k50Var.g(i2));
        return true;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void reevaluateBuffer(long j) {
        int size;
        int preferredQueueSize;
        if (this.i.i() || this.i.h() || t() || (size = this.k.size()) <= (preferredQueueSize = this.e.getPreferredQueueSize(j, this.l))) {
            return;
        }
        while (true) {
            if (preferredQueueSize < size) {
                if (!r(preferredQueueSize)) {
                    break;
                }
                preferredQueueSize++;
            } else {
                preferredQueueSize = size;
                break;
            }
        }
        if (preferredQueueSize == size) {
            return;
        }
        long j2 = q().g;
        k50 o2 = o(preferredQueueSize);
        if (this.k.isEmpty()) {
            this.r = this.s;
        }
        this.v = false;
        this.g.N(this.a, o2.f, j2);
    }

    @Override // o.ar6
    public int skipData(long j) {
        int e;
        if (t()) {
            return 0;
        }
        if (this.v && j > this.m.v()) {
            e = this.m.f();
        } else {
            e = this.m.e(j);
        }
        u();
        return e;
    }

    public boolean t() {
        if (this.r != C.TIME_UNSET) {
            return true;
        }
        return false;
    }

    public final void u() {
        int z = z(this.m.x(), this.t - 1);
        while (true) {
            int i = this.t;
            if (i <= z) {
                this.t = i + 1;
                v(i);
            } else {
                return;
            }
        }
    }

    public final void v(int i) {
        k50 k50Var = (k50) this.k.get(i);
        Format format = k50Var.c;
        if (!format.equals(this.p)) {
            this.g.l(this.a, format, k50Var.d, k50Var.e, k50Var.f);
        }
        this.p = format;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: w */
    public void b(go0 go0Var, long j, long j2, boolean z) {
        this.g.x(go0Var.a, go0Var.d(), go0Var.c(), go0Var.b, this.a, go0Var.c, go0Var.d, go0Var.e, go0Var.f, go0Var.g, j, j2, go0Var.a());
        if (!z) {
            this.m.O();
            for (com.google.android.exoplayer2.source.m mVar : this.n) {
                mVar.O();
            }
            this.f.e(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: x */
    public void e(go0 go0Var, long j, long j2) {
        this.e.d(go0Var);
        this.g.A(go0Var.a, go0Var.d(), go0Var.c(), go0Var.b, this.a, go0Var.c, go0Var.d, go0Var.e, go0Var.f, go0Var.g, j, j2, go0Var.a());
        this.f.e(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.exoplayer2.upstream.Loader.c i(o.go0 r30, long r31, long r33, java.io.IOException r35, int r36) {
        /*
            r29 = this;
            r0 = r29
            r7 = r30
            long r25 = r30.a()
            boolean r8 = r29.s(r30)
            java.util.ArrayList r1 = r0.k
            int r1 = r1.size()
            r9 = 1
            int r10 = r1 + (-1)
            r1 = 0
            r11 = 0
            int r3 = (r25 > r1 ? 1 : (r25 == r1 ? 0 : -1))
            if (r3 == 0) goto L27
            if (r8 == 0) goto L27
            boolean r1 = r0.r(r10)
            if (r1 != 0) goto L25
            goto L27
        L25:
            r12 = 0
            goto L28
        L27:
            r12 = 1
        L28:
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r12 == 0) goto L3f
            o.t44 r1 = r0.h
            int r2 = r7.b
            r3 = r33
            r5 = r35
            r6 = r36
            long r1 = r1.a(r2, r3, r5, r6)
            r5 = r1
            goto L40
        L3f:
            r5 = r13
        L40:
            o.lo0 r1 = r0.e
            r2 = r30
            r3 = r12
            r4 = r35
            boolean r1 = r1.g(r2, r3, r4, r5)
            if (r1 == 0) goto L73
            if (r12 == 0) goto L6c
            com.google.android.exoplayer2.upstream.Loader$c r1 = com.google.android.exoplayer2.upstream.Loader.f
            if (r8 == 0) goto L74
            o.k50 r2 = r0.o(r10)
            if (r2 != r7) goto L5b
            r2 = 1
            goto L5c
        L5b:
            r2 = 0
        L5c:
            o.ju.g(r2)
            java.util.ArrayList r2 = r0.k
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L74
            long r2 = r0.s
            r0.r = r2
            goto L74
        L6c:
            java.lang.String r1 = "ChunkSampleStream"
            java.lang.String r2 = "Ignoring attempt to cancel non-cancelable load."
            o.ga4.i(r1, r2)
        L73:
            r1 = 0
        L74:
            if (r1 != 0) goto L91
            o.t44 r15 = r0.h
            int r1 = r7.b
            r16 = r1
            r17 = r33
            r19 = r35
            r20 = r36
            long r1 = r15.c(r16, r17, r19, r20)
            int r3 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r3 == 0) goto L8f
            com.google.android.exoplayer2.upstream.Loader$c r1 = com.google.android.exoplayer2.upstream.Loader.g(r11, r1)
            goto L91
        L8f:
            com.google.android.exoplayer2.upstream.Loader$c r1 = com.google.android.exoplayer2.upstream.Loader.g
        L91:
            boolean r2 = r1.c()
            r2 = r2 ^ r9
            r28 = r2
            com.google.android.exoplayer2.source.h$a r8 = r0.g
            com.google.android.exoplayer2.upstream.DataSpec r9 = r7.a
            android.net.Uri r10 = r30.d()
            java.util.Map r11 = r30.c()
            int r12 = r7.b
            int r13 = r0.a
            com.google.android.exoplayer2.Format r14 = r7.c
            int r15 = r7.d
            java.lang.Object r3 = r7.e
            r16 = r3
            long r3 = r7.f
            r17 = r3
            long r3 = r7.g
            r19 = r3
            r21 = r31
            r23 = r33
            r27 = r35
            r8.D(r9, r10, r11, r12, r13, r14, r15, r16, r17, r19, r21, r23, r25, r27, r28)
            if (r2 == 0) goto Lc8
            com.google.android.exoplayer2.source.n$a r2 = r0.f
            r2.e(r0)
        Lc8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ko0.i(o.go0, long, long, java.io.IOException, int):com.google.android.exoplayer2.upstream.Loader$c");
    }

    public final int z(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.k.size()) {
                return this.k.size() - 1;
            }
        } while (((k50) this.k.get(i2)).g(0) <= i);
        return i2 - 1;
    }

    /* loaded from: classes2.dex */
    public final class a implements ar6 {
        public final ko0 a;
        public final com.google.android.exoplayer2.source.m b;
        public final int c;
        public boolean d;

        public a(ko0 ko0Var, com.google.android.exoplayer2.source.m mVar, int i) {
            this.a = ko0Var;
            this.b = mVar;
            this.c = i;
        }

        private void a() {
            if (!this.d) {
                ko0.this.g.l(ko0.this.b[this.c], ko0.this.c[this.c], 0, null, ko0.this.s);
                this.d = true;
            }
        }

        public void b() {
            ju.g(ko0.this.d[this.c]);
            ko0.this.d[this.c] = false;
        }

        @Override // o.ar6
        public int c(yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z) {
            if (ko0.this.t()) {
                return -3;
            }
            a();
            com.google.android.exoplayer2.source.m mVar = this.b;
            ko0 ko0Var = ko0.this;
            return mVar.K(yp2Var, decoderInputBuffer, z, ko0Var.v, ko0Var.u);
        }

        @Override // o.ar6
        public boolean isReady() {
            if (!ko0.this.t() && this.b.E(ko0.this.v)) {
                return true;
            }
            return false;
        }

        @Override // o.ar6
        public int skipData(long j) {
            if (ko0.this.t()) {
                return 0;
            }
            a();
            if (ko0.this.v && j > this.b.v()) {
                return this.b.f();
            }
            return this.b.e(j);
        }

        @Override // o.ar6
        public void maybeThrowError() {
        }
    }
}
