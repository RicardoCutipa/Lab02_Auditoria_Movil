package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.ac2;
import o.dm5;
import o.em5;
import o.h17;
import o.ju;
import o.mb2;
import o.tb2;
import o.y06;
import o.y21;
/* loaded from: classes2.dex */
public final class AdtsExtractor implements Extractor {
    public static final ac2 m = new ac2() { // from class: o.ff
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] h;
            h = AdtsExtractor.h();
            return h;
        }
    };
    public final int a;
    public final e b;
    public final em5 c;
    public final em5 d;
    public final dm5 e;
    public tb2 f;
    public long g;
    public long h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Flags {
    }

    public AdtsExtractor() {
        this(0);
    }

    private static int f(int i, long j) {
        return (int) (((i * 8) * 1000000) / j);
    }

    private h17 g(long j) {
        return new y21(j, this.h, f(this.i, this.b.h()), this.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] h() {
        return new Extractor[]{new AdtsExtractor()};
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
        r9.resetPeekPosition();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
        if ((r3 - r0) < 8192) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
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
            int r0 = r8.j(r9)
            r1 = 0
            r3 = r0
        L6:
            r2 = 0
            r4 = 0
        L8:
            o.em5 r5 = r8.d
            byte[] r5 = r5.a
            r6 = 2
            r9.peekFully(r5, r1, r6)
            o.em5 r5 = r8.d
            r5.M(r1)
            o.em5 r5 = r8.d
            int r5 = r5.F()
            boolean r5 = com.google.android.exoplayer2.extractor.ts.e.j(r5)
            if (r5 != 0) goto L31
            r9.resetPeekPosition()
            int r3 = r3 + 1
            int r2 = r3 - r0
            r4 = 8192(0x2000, float:1.14794E-41)
            if (r2 < r4) goto L2d
            return r1
        L2d:
            r9.advancePeekPosition(r3)
            goto L6
        L31:
            r5 = 1
            int r2 = r2 + r5
            r6 = 4
            if (r2 < r6) goto L3b
            r7 = 188(0xbc, float:2.63E-43)
            if (r4 <= r7) goto L3b
            return r5
        L3b:
            o.em5 r5 = r8.d
            byte[] r5 = r5.a
            r9.peekFully(r5, r1, r6)
            o.dm5 r5 = r8.e
            r6 = 14
            r5.o(r6)
            o.dm5 r5 = r8.e
            r6 = 13
            int r5 = r5.h(r6)
            r6 = 6
            if (r5 > r6) goto L55
            return r1
        L55:
            int r6 = r5 + (-6)
            r9.advancePeekPosition(r6)
            int r4 = r4 + r5
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.AdtsExtractor.a(o.mb2):boolean");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.f = tb2Var;
        this.b.c(tb2Var, new TsPayloadReader.d(0, 1));
        tb2Var.endTracks();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        boolean z;
        boolean z2;
        long length = mb2Var.getLength();
        if ((this.a & 1) != 0 && length != -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            e(mb2Var);
        }
        int read = mb2Var.read(this.c.a, 0, 2048);
        if (read == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        i(length, z, z2);
        if (z2) {
            return -1;
        }
        this.c.M(0);
        this.c.L(read);
        if (!this.k) {
            this.b.d(this.g, 4);
            this.k = true;
        }
        this.b.b(this.c);
        return 0;
    }

    public final void e(mb2 mb2Var) {
        int h;
        if (this.j) {
            return;
        }
        this.i = -1;
        mb2Var.resetPeekPosition();
        long j = 0;
        if (mb2Var.getPosition() == 0) {
            j(mb2Var);
        }
        int i = 0;
        int i2 = 0;
        do {
            try {
                if (!mb2Var.peekFully(this.d.a, 0, 2, true)) {
                    break;
                }
                this.d.M(0);
                if (!e.j(this.d.F())) {
                    break;
                } else if (!mb2Var.peekFully(this.d.a, 0, 4, true)) {
                    break;
                } else {
                    this.e.o(14);
                    h = this.e.h(13);
                    if (h > 6) {
                        j += h;
                        i2++;
                        if (i2 == 1000) {
                            break;
                        }
                    } else {
                        this.j = true;
                        throw new ParserException("Malformed ADTS stream");
                    }
                }
            } catch (EOFException unused) {
            }
        } while (mb2Var.advancePeekPosition(h - 6, true));
        i = i2;
        mb2Var.resetPeekPosition();
        if (i > 0) {
            this.i = (int) (j / i);
        } else {
            this.i = -1;
        }
        this.j = true;
    }

    public final void i(long j, boolean z, boolean z2) {
        boolean z3;
        if (this.l) {
            return;
        }
        if (z && this.i > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && this.b.h() == C.TIME_UNSET && !z2) {
            return;
        }
        tb2 tb2Var = (tb2) ju.e(this.f);
        if (z3 && this.b.h() != C.TIME_UNSET) {
            tb2Var.h(g(j));
        } else {
            tb2Var.h(new h17.b(C.TIME_UNSET));
        }
        this.l = true;
    }

    public final int j(mb2 mb2Var) {
        int i = 0;
        while (true) {
            mb2Var.peekFully(this.d.a, 0, 10);
            this.d.M(0);
            if (this.d.C() != 4801587) {
                break;
            }
            this.d.N(3);
            int y = this.d.y();
            i += y + 10;
            mb2Var.advancePeekPosition(y);
        }
        mb2Var.resetPeekPosition();
        mb2Var.advancePeekPosition(i);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        this.k = false;
        this.b.seek();
        this.g = j2;
    }

    public AdtsExtractor(int i) {
        this.a = i;
        this.b = new e(true);
        this.c = new em5(2048);
        this.i = -1;
        this.h = -1L;
        em5 em5Var = new em5(10);
        this.d = em5Var;
        this.e = new dm5(em5Var.a);
    }
}
