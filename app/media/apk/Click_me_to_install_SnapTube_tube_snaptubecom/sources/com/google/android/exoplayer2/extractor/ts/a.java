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
public final class a implements Extractor {
    public static final ac2 d = new ac2() { // from class: o.v1
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] e;
            e = com.google.android.exoplayer2.extractor.ts.a.e();
            return e;
        }
    };
    public final b a = new b();
    public final em5 b = new em5(2786);
    public boolean c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] e() {
        return new Extractor[]{new a()};
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003c, code lost:
        if ((r4 - r3) < 8192) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
        r8.resetPeekPosition();
        r4 = r4 + 1;
     */
    @Override // com.google.android.exoplayer2.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(o.mb2 r8) {
        /*
            r7 = this;
            o.em5 r0 = new o.em5
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L9:
            byte[] r4 = r0.a
            r8.peekFully(r4, r2, r1)
            r0.M(r2)
            int r4 = r0.C()
            r5 = 4801587(0x494433, float:6.728456E-39)
            if (r4 == r5) goto L59
            r8.resetPeekPosition()
            r8.advancePeekPosition(r3)
            r4 = r3
        L21:
            r1 = 0
        L22:
            byte[] r5 = r0.a
            r6 = 6
            r8.peekFully(r5, r2, r6)
            r0.M(r2)
            int r5 = r0.F()
            r6 = 2935(0xb77, float:4.113E-42)
            if (r5 == r6) goto L43
            r8.resetPeekPosition()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.14794E-41)
            if (r1 < r5) goto L3f
            return r2
        L3f:
            r8.advancePeekPosition(r4)
            goto L21
        L43:
            r5 = 1
            int r1 = r1 + r5
            r6 = 4
            if (r1 < r6) goto L49
            return r5
        L49:
            byte[] r5 = r0.a
            int r5 = com.google.android.exoplayer2.audio.Ac3Util.f(r5)
            r6 = -1
            if (r5 != r6) goto L53
            return r2
        L53:
            int r5 = r5 + (-6)
            r8.advancePeekPosition(r5)
            goto L22
        L59:
            r4 = 3
            r0.N(r4)
            int r4 = r0.y()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r8.advancePeekPosition(r4)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.a.a(o.mb2):boolean");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.a.c(tb2Var, new TsPayloadReader.d(0, 1));
        tb2Var.endTracks();
        tb2Var.h(new h17.b(C.TIME_UNSET));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        int read = mb2Var.read(this.b.a, 0, 2786);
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
