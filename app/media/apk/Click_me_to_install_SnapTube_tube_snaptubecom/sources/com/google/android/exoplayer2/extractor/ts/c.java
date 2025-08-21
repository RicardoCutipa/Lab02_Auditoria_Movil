package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import o.ac2;
import o.em5;
import o.h17;
import o.mb2;
import o.tb2;
import o.y06;
/* loaded from: classes2.dex */
public final class c implements Extractor {
    public static final ac2 d = new ac2() { // from class: o.w1
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] e;
            e = com.google.android.exoplayer2.extractor.ts.c.e();
            return e;
        }
    };
    public final d a = new d();
    public final em5 b = new em5(16384);
    public boolean c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] e() {
        return new Extractor[]{new c()};
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
        r9.resetPeekPosition();
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
        if ((r4 - r3) < 8192) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
        return false;
     */
    @Override // com.google.android.exoplayer2.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(o.mb2 r9) {
        /*
            r8 = this;
            o.em5 r0 = new o.em5
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L9:
            byte[] r4 = r0.a
            r9.peekFully(r4, r2, r1)
            r0.M(r2)
            int r4 = r0.C()
            r5 = 4801587(0x494433, float:6.728456E-39)
            if (r4 == r5) goto L5f
            r9.resetPeekPosition()
            r9.advancePeekPosition(r3)
            r4 = r3
        L21:
            r1 = 0
        L22:
            byte[] r5 = r0.a
            r6 = 7
            r9.peekFully(r5, r2, r6)
            r0.M(r2)
            int r5 = r0.F()
            r6 = 44096(0xac40, float:6.1792E-41)
            if (r5 == r6) goto L49
            r6 = 44097(0xac41, float:6.1793E-41)
            if (r5 == r6) goto L49
            r9.resetPeekPosition()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.14794E-41)
            if (r1 < r5) goto L45
            return r2
        L45:
            r9.advancePeekPosition(r4)
            goto L21
        L49:
            r6 = 1
            int r1 = r1 + r6
            r7 = 4
            if (r1 < r7) goto L4f
            return r6
        L4f:
            byte[] r6 = r0.a
            int r5 = o.x1.e(r6, r5)
            r6 = -1
            if (r5 != r6) goto L59
            return r2
        L59:
            int r5 = r5 + (-7)
            r9.advancePeekPosition(r5)
            goto L22
        L5f:
            r4 = 3
            r0.N(r4)
            int r4 = r0.y()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r9.advancePeekPosition(r4)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.c.a(o.mb2):boolean");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.a.c(tb2Var, new TsPayloadReader.d(0, 1));
        tb2Var.endTracks();
        tb2Var.h(new h17.b(C.TIME_UNSET));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        int read = mb2Var.read(this.b.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        this.b.M(0);
        this.b.L(read);
        if (!this.c) {
            this.a.d(0L, 4);
            this.c = true;
        }
        this.a.b(this.b);
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        this.c = false;
        this.a.seek();
    }
}
