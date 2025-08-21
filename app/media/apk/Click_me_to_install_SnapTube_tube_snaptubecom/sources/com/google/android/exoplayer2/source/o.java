package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.f;
import com.google.android.exoplayer2.source.h;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o.ar6;
import o.bo7;
import o.i17;
import o.ju;
import o.ni8;
import o.on4;
import o.r78;
import o.t44;
import o.yp2;
import o.ys4;
/* loaded from: classes2.dex */
public final class o implements f, Loader.b {
    public final DataSpec a;
    public final a.InterfaceC0227a b;
    public final r78 c;
    public final t44 d;
    public final h.a e;
    public final TrackGroupArray f;
    public final long h;
    public final Format j;
    public final boolean k;
    public boolean l;
    public boolean m;
    public byte[] n;

    /* renamed from: o  reason: collision with root package name */
    public int f214o;
    public final ArrayList g = new ArrayList();
    public final Loader i = new Loader("Loader:SingleSampleMediaPeriod");

    /* loaded from: classes2.dex */
    public final class b implements ar6 {
        public int a;
        public boolean b;

        public b() {
        }

        public final void a() {
            if (!this.b) {
                o.this.e.l(ys4.h(o.this.j.i), o.this.j, 0, null, 0L);
                this.b = true;
            }
        }

        public void b() {
            if (this.a == 2) {
                this.a = 1;
            }
        }

        @Override // o.ar6
        public int c(yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z) {
            a();
            int i = this.a;
            if (i == 2) {
                decoderInputBuffer.a(4);
                return -4;
            } else if (!z && i != 0) {
                o oVar = o.this;
                if (oVar.m) {
                    if (oVar.n != null) {
                        decoderInputBuffer.a(1);
                        decoderInputBuffer.e = 0L;
                        if (decoderInputBuffer.o()) {
                            return -4;
                        }
                        decoderInputBuffer.l(o.this.f214o);
                        ByteBuffer byteBuffer = decoderInputBuffer.c;
                        o oVar2 = o.this;
                        byteBuffer.put(oVar2.n, 0, oVar2.f214o);
                    } else {
                        decoderInputBuffer.a(4);
                    }
                    this.a = 2;
                    return -4;
                }
                return -3;
            } else {
                yp2Var.c = o.this.j;
                this.a = 1;
                return -5;
            }
        }

        @Override // o.ar6
        public boolean isReady() {
            return o.this.m;
        }

        @Override // o.ar6
        public void maybeThrowError() {
            o oVar = o.this;
            if (!oVar.k) {
                oVar.i.maybeThrowError();
            }
        }

        @Override // o.ar6
        public int skipData(long j) {
            a();
            if (j > 0 && this.a != 2) {
                this.a = 2;
                return 1;
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements Loader.e {
        public final DataSpec a;
        public final bo7 b;
        public byte[] c;

        public c(DataSpec dataSpec, com.google.android.exoplayer2.upstream.a aVar) {
            this.a = dataSpec;
            this.b = new bo7(aVar);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void cancelLoad() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void load() {
            this.b.f();
            try {
                this.b.a(this.a);
                int i = 0;
                while (i != -1) {
                    int c = (int) this.b.c();
                    byte[] bArr = this.c;
                    if (bArr == null) {
                        this.c = new byte[1024];
                    } else if (c == bArr.length) {
                        this.c = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    bo7 bo7Var = this.b;
                    byte[] bArr2 = this.c;
                    i = bo7Var.read(bArr2, c, bArr2.length - c);
                }
                ni8.n(this.b);
            } catch (Throwable th) {
                ni8.n(this.b);
                throw th;
            }
        }
    }

    public o(DataSpec dataSpec, a.InterfaceC0227a interfaceC0227a, r78 r78Var, Format format, long j, t44 t44Var, h.a aVar, boolean z) {
        this.a = dataSpec;
        this.b = interfaceC0227a;
        this.c = r78Var;
        this.j = format;
        this.h = j;
        this.d = t44Var;
        this.e = aVar;
        this.k = z;
        this.f = new TrackGroupArray(new TrackGroup(format));
        aVar.I();
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean continueLoading(long j) {
        if (!this.m && !this.i.i() && !this.i.h()) {
            com.google.android.exoplayer2.upstream.a createDataSource = this.b.createDataSource();
            r78 r78Var = this.c;
            if (r78Var != null) {
                createDataSource.b(r78Var);
            }
            this.e.G(this.a, 1, -1, this.j, 0, null, 0L, this.h, this.i.m(new c(this.a, createDataSource), this, this.d.b(1)));
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.f
    public /* synthetic */ List d(List list) {
        return on4.a(this, list);
    }

    @Override // com.google.android.exoplayer2.source.f
    public void discardBuffer(long j, boolean z) {
    }

    @Override // com.google.android.exoplayer2.source.f
    public void f(f.a aVar, long j) {
        aVar.i(this);
    }

    @Override // com.google.android.exoplayer2.source.f
    public long g(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, ar6[] ar6VarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < cVarArr.length; i++) {
            ar6 ar6Var = ar6VarArr[i];
            if (ar6Var != null && (cVarArr[i] == null || !zArr[i])) {
                this.g.remove(ar6Var);
                ar6VarArr[i] = null;
            }
            if (ar6VarArr[i] == null && cVarArr[i] != null) {
                b bVar = new b();
                this.g.add(bVar);
                ar6VarArr[i] = bVar;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getBufferedPositionUs() {
        if (this.m) {
            return Long.MIN_VALUE;
        }
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getNextLoadPositionUs() {
        if (!this.m && !this.i.i()) {
            return 0L;
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.f
    public TrackGroupArray getTrackGroups() {
        return this.f;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: h */
    public void b(c cVar, long j, long j2, boolean z) {
        this.e.x(cVar.a, cVar.b.d(), cVar.b.e(), 1, -1, null, 0, null, 0L, this.h, j, j2, cVar.b.c());
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean isLoading() {
        return this.i.i();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: j */
    public void e(c cVar, long j, long j2) {
        this.f214o = (int) cVar.b.c();
        this.n = (byte[]) ju.e(cVar.c);
        this.m = true;
        this.e.A(cVar.a, cVar.b.d(), cVar.b.e(), 1, -1, this.j, 0, null, 0L, this.h, j, j2, this.f214o);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: k */
    public Loader.c i(c cVar, long j, long j2, IOException iOException, int i) {
        boolean z;
        Loader.c cVar2;
        long c2 = this.d.c(1, j2, iOException, i);
        int i2 = (c2 > C.TIME_UNSET ? 1 : (c2 == C.TIME_UNSET ? 0 : -1));
        if (i2 != 0 && i < this.d.b(1)) {
            z = false;
        } else {
            z = true;
        }
        if (this.k && z) {
            this.m = true;
            cVar2 = Loader.f;
        } else if (i2 != 0) {
            cVar2 = Loader.g(false, c2);
        } else {
            cVar2 = Loader.g;
        }
        this.e.D(cVar.a, cVar.b.d(), cVar.b.e(), 1, -1, this.j, 0, null, 0L, this.h, j, j2, cVar.b.c(), iOException, !cVar2.c());
        return cVar2;
    }

    public void l() {
        this.i.k();
        this.e.J();
    }

    @Override // com.google.android.exoplayer2.source.f
    public void maybeThrowPrepareError() {
    }

    @Override // com.google.android.exoplayer2.source.f
    public long readDiscontinuity() {
        if (!this.l) {
            this.e.L();
            this.l = true;
            return C.TIME_UNSET;
        }
        return C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public void reevaluateBuffer(long j) {
    }

    @Override // com.google.android.exoplayer2.source.f
    public long seekToUs(long j) {
        for (int i = 0; i < this.g.size(); i++) {
            ((b) this.g.get(i)).b();
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.f
    public long a(long j, i17 i17Var) {
        return j;
    }
}
