package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.f;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;
import o.ar6;
import o.i17;
import o.ju;
import o.ni8;
import o.on4;
import o.yp2;
import o.ys4;
/* loaded from: classes2.dex */
public final class b implements f, f.a {
    public final f a;
    public f.a b;
    public a[] c = new a[0];
    public long d;
    public long e;
    public long f;

    /* loaded from: classes2.dex */
    public final class a implements ar6 {
        public final ar6 a;
        public boolean b;

        public a(ar6 ar6Var) {
            this.a = ar6Var;
        }

        public void a() {
            this.b = false;
        }

        @Override // o.ar6
        public int c(yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z) {
            if (b.this.c()) {
                return -3;
            }
            if (this.b) {
                decoderInputBuffer.j(4);
                return -4;
            }
            int c = this.a.c(yp2Var, decoderInputBuffer, z);
            if (c == -5) {
                Format format = (Format) ju.e(yp2Var.c);
                int i = format.y;
                if (i != 0 || format.z != 0) {
                    b bVar = b.this;
                    int i2 = 0;
                    if (bVar.e != 0) {
                        i = 0;
                    }
                    if (bVar.f == Long.MIN_VALUE) {
                        i2 = format.z;
                    }
                    yp2Var.c = format.h(i, i2);
                }
                return -5;
            }
            b bVar2 = b.this;
            long j = bVar2.f;
            if (j != Long.MIN_VALUE && ((c == -4 && decoderInputBuffer.e >= j) || (c == -3 && bVar2.getBufferedPositionUs() == Long.MIN_VALUE && !decoderInputBuffer.d))) {
                decoderInputBuffer.b();
                decoderInputBuffer.j(4);
                this.b = true;
                return -4;
            }
            return c;
        }

        @Override // o.ar6
        public boolean isReady() {
            if (!b.this.c() && this.a.isReady()) {
                return true;
            }
            return false;
        }

        @Override // o.ar6
        public void maybeThrowError() {
            this.a.maybeThrowError();
        }

        @Override // o.ar6
        public int skipData(long j) {
            if (b.this.c()) {
                return -3;
            }
            return this.a.skipData(j);
        }
    }

    public b(f fVar, boolean z, long j, long j2) {
        long j3;
        this.a = fVar;
        if (z) {
            j3 = j;
        } else {
            j3 = C.TIME_UNSET;
        }
        this.d = j3;
        this.e = j;
        this.f = j2;
    }

    public static boolean k(long j, com.google.android.exoplayer2.trackselection.c[] cVarArr) {
        if (j != 0) {
            for (com.google.android.exoplayer2.trackselection.c cVar : cVarArr) {
                if (cVar != null && !ys4.l(cVar.getSelectedFormat().i)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.f
    public long a(long j, i17 i17Var) {
        long j2 = this.e;
        if (j == j2) {
            return j2;
        }
        return this.a.a(j, b(j, i17Var));
    }

    public final i17 b(long j, i17 i17Var) {
        long j2;
        long s = ni8.s(i17Var.a, 0L, j - this.e);
        long j3 = i17Var.b;
        long j4 = this.f;
        if (j4 == Long.MIN_VALUE) {
            j2 = Long.MAX_VALUE;
        } else {
            j2 = j4 - j;
        }
        long s2 = ni8.s(j3, 0L, j2);
        if (s == i17Var.a && s2 == i17Var.b) {
            return i17Var;
        }
        return new i17(s, s2);
    }

    public boolean c() {
        if (this.d != C.TIME_UNSET) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean continueLoading(long j) {
        return this.a.continueLoading(j);
    }

    @Override // com.google.android.exoplayer2.source.f
    public /* synthetic */ List d(List list) {
        return on4.a(this, list);
    }

    @Override // com.google.android.exoplayer2.source.f
    public void discardBuffer(long j, boolean z) {
        this.a.discardBuffer(j, z);
    }

    @Override // com.google.android.exoplayer2.source.f
    public void f(f.a aVar, long j) {
        this.b = aVar;
        this.a.f(this, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
        if (r2 > r4) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    @Override // com.google.android.exoplayer2.source.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long g(com.google.android.exoplayer2.trackselection.c[] r13, boolean[] r14, o.ar6[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            com.google.android.exoplayer2.source.b$a[] r2 = new com.google.android.exoplayer2.source.b.a[r2]
            r0.c = r2
            int r2 = r1.length
            o.ar6[] r9 = new o.ar6[r2]
            r10 = 0
            r2 = 0
        Lc:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L21
            com.google.android.exoplayer2.source.b$a[] r3 = r0.c
            r4 = r1[r2]
            com.google.android.exoplayer2.source.b$a r4 = (com.google.android.exoplayer2.source.b.a) r4
            r3[r2] = r4
            if (r4 == 0) goto L1c
            o.ar6 r11 = r4.a
        L1c:
            r9[r2] = r11
            int r2 = r2 + 1
            goto Lc
        L21:
            com.google.android.exoplayer2.source.f r2 = r0.a
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.g(r3, r4, r5, r6, r7)
            boolean r4 = r12.c()
            if (r4 == 0) goto L43
            long r4 = r0.e
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L43
            r6 = r13
            boolean r4 = k(r4, r13)
            if (r4 == 0) goto L43
            r4 = r2
            goto L48
        L43:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L48:
            r0.d = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L63
            long r4 = r0.e
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L61
            long r4 = r0.f
            r6 = -9223372036854775808
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 == 0) goto L63
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L61
            goto L63
        L61:
            r4 = 0
            goto L64
        L63:
            r4 = 1
        L64:
            o.ju.g(r4)
        L67:
            int r4 = r1.length
            if (r10 >= r4) goto L8d
            r4 = r9[r10]
            if (r4 != 0) goto L73
            com.google.android.exoplayer2.source.b$a[] r4 = r0.c
            r4[r10] = r11
            goto L84
        L73:
            com.google.android.exoplayer2.source.b$a[] r5 = r0.c
            r6 = r5[r10]
            if (r6 == 0) goto L7d
            o.ar6 r6 = r6.a
            if (r6 == r4) goto L84
        L7d:
            com.google.android.exoplayer2.source.b$a r6 = new com.google.android.exoplayer2.source.b$a
            r6.<init>(r4)
            r5[r10] = r6
        L84:
            com.google.android.exoplayer2.source.b$a[] r4 = r0.c
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L67
        L8d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.b.g(com.google.android.exoplayer2.trackselection.c[], boolean[], o.ar6[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.a.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j = this.f;
            if (j == Long.MIN_VALUE || bufferedPositionUs < j) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.a.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j = this.f;
            if (j == Long.MIN_VALUE || nextLoadPositionUs < j) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.f
    public TrackGroupArray getTrackGroups() {
        return this.a.getTrackGroups();
    }

    @Override // com.google.android.exoplayer2.source.f.a
    public void i(f fVar) {
        ((f.a) ju.e(this.b)).i(this);
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.n.a
    /* renamed from: j */
    public void e(f fVar) {
        ((f.a) ju.e(this.b)).e(this);
    }

    @Override // com.google.android.exoplayer2.source.f
    public void maybeThrowPrepareError() {
        this.a.maybeThrowPrepareError();
    }

    @Override // com.google.android.exoplayer2.source.f
    public long readDiscontinuity() {
        boolean z;
        if (c()) {
            long j = this.d;
            this.d = C.TIME_UNSET;
            long readDiscontinuity = readDiscontinuity();
            if (readDiscontinuity != C.TIME_UNSET) {
                return readDiscontinuity;
            }
            return j;
        }
        long readDiscontinuity2 = this.a.readDiscontinuity();
        if (readDiscontinuity2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        boolean z2 = false;
        if (readDiscontinuity2 >= this.e) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        long j2 = this.f;
        ju.g((j2 == Long.MIN_VALUE || readDiscontinuity2 <= j2) ? true : true);
        return readDiscontinuity2;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public void reevaluateBuffer(long j) {
        this.a.reevaluateBuffer(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (r0 > r7) goto L18;
     */
    @Override // com.google.android.exoplayer2.source.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long seekToUs(long r7) {
        /*
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.d = r0
            com.google.android.exoplayer2.source.b$a[] r0 = r6.c
            int r1 = r0.length
            r2 = 0
            r3 = 0
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.a()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.google.android.exoplayer2.source.f r0 = r6.a
            long r0 = r0.seekToUs(r7)
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 == 0) goto L34
            long r7 = r6.e
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 < 0) goto L35
            long r7 = r6.f
            r3 = -9223372036854775808
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L34
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 > 0) goto L35
        L34:
            r2 = 1
        L35:
            o.ju.g(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.b.seekToUs(long):long");
    }
}
