package o;

import com.google.android.exoplayer2.k;
import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class mc7 extends com.google.android.exoplayer2.k {
    public static final Object m = new Object();
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final Object k;
    public final Object l;

    public mc7(long j, boolean z, boolean z2, boolean z3, Object obj, Object obj2) {
        this(j, j, 0L, 0L, z, z2, z3, obj, obj2);
    }

    @Override // com.google.android.exoplayer2.k
    public int b(Object obj) {
        if (m.equals(obj)) {
            return 0;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.k
    public k.b g(int i, k.b bVar, boolean z) {
        Object obj;
        ju.c(i, 0, 1);
        if (z) {
            obj = m;
        } else {
            obj = null;
        }
        return bVar.p(null, obj, 0, this.d, -this.f);
    }

    @Override // com.google.android.exoplayer2.k
    public int i() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.k
    public Object m(int i) {
        ju.c(i, 0, 1);
        return m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
        if (r1 > r3) goto L7;
     */
    @Override // com.google.android.exoplayer2.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.exoplayer2.k.c o(int r23, com.google.android.exoplayer2.k.c r24, long r25) {
        /*
            r22 = this;
            r0 = r22
            r1 = 0
            r2 = 1
            r3 = r23
            o.ju.c(r3, r1, r2)
            long r1 = r0.g
            boolean r12 = r0.i
            if (r12 == 0) goto L29
            r3 = 0
            int r5 = (r25 > r3 ? 1 : (r25 == r3 ? 0 : -1))
            if (r5 == 0) goto L29
            long r3 = r0.e
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L22
        L20:
            r14 = r5
            goto L2a
        L22:
            long r1 = r1 + r25
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 <= 0) goto L29
            goto L20
        L29:
            r14 = r1
        L2a:
            java.lang.Object r4 = com.google.android.exoplayer2.k.c.n
            java.lang.Object r5 = r0.k
            java.lang.Object r6 = r0.l
            long r7 = r0.b
            long r9 = r0.c
            boolean r11 = r0.h
            boolean r13 = r0.j
            long r1 = r0.e
            r16 = r1
            r19 = 0
            long r1 = r0.f
            r20 = r1
            r18 = 0
            r3 = r24
            com.google.android.exoplayer2.k$c r1 = r3.e(r4, r5, r6, r7, r9, r11, r12, r13, r14, r16, r18, r19, r20)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o.mc7.o(int, com.google.android.exoplayer2.k$c, long):com.google.android.exoplayer2.k$c");
    }

    @Override // com.google.android.exoplayer2.k
    public int p() {
        return 1;
    }

    public mc7(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, Object obj, Object obj2) {
        this(C.TIME_UNSET, C.TIME_UNSET, j, j2, j3, j4, z, z2, z3, obj, obj2);
    }

    public mc7(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, Object obj, Object obj2) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.l = obj;
        this.k = obj2;
    }
}
