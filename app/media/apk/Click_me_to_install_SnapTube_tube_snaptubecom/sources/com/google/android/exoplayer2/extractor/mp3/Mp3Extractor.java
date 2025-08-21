package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp3.a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.ac2;
import o.ei3;
import o.el8;
import o.em5;
import o.fi3;
import o.j69;
import o.mb2;
import o.rw2;
import o.tb2;
import o.x68;
import o.y06;
import o.yu4;
import o.yv4;
import o.z21;
import org.mozilla.javascript.Token;
/* loaded from: classes2.dex */
public final class Mp3Extractor implements Extractor {
    public static final ac2 q = new ac2() { // from class: o.uv4
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] j;
            j = Mp3Extractor.j();
            return j;
        }
    };
    public static final ei3.a r = new ei3.a() { // from class: o.vv4
        @Override // o.ei3.a
        public final boolean evaluate(int i, int i2, int i3, int i4, int i5) {
            boolean k;
            k = Mp3Extractor.k(i, i2, i3, i4, i5);
            return k;
        }
    };
    public final int a;
    public final long b;
    public final em5 c;
    public final yv4 d;
    public final rw2 e;
    public final fi3 f;
    public tb2 g;
    public x68 h;
    public int i;
    public Metadata j;
    public a k;
    public boolean l;
    public long m;
    public long n;

    /* renamed from: o  reason: collision with root package name */
    public long f190o;
    public int p;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Flags {
    }

    public Mp3Extractor() {
        this(0);
    }

    public static int h(em5 em5Var, int i) {
        if (em5Var.d() >= i + 4) {
            em5Var.M(i);
            int k = em5Var.k();
            if (k == 1483304551 || k == 1231971951) {
                return k;
            }
        }
        if (em5Var.d() >= 40) {
            em5Var.M(36);
            if (em5Var.k() == 1447187017) {
                return 1447187017;
            }
            return 0;
        }
        return 0;
    }

    public static boolean i(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] j() {
        return new Extractor[]{new Mp3Extractor()};
    }

    public static /* synthetic */ boolean k(int i, int i2, int i3, int i4, int i5) {
        return (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) || (i2 == 77 && i3 == 76 && i4 == 76 && (i5 == 84 || i == 2));
    }

    public static yu4 l(Metadata metadata, long j) {
        if (metadata != null) {
            int d = metadata.d();
            for (int i = 0; i < d; i++) {
                Metadata.Entry c = metadata.c(i);
                if (c instanceof MlltFrame) {
                    return yu4.a(j, (MlltFrame) c);
                }
            }
            return null;
        }
        return null;
    }

    private int o(mb2 mb2Var) {
        yv4 yv4Var;
        if (this.p == 0) {
            mb2Var.resetPeekPosition();
            if (n(mb2Var)) {
                return -1;
            }
            this.c.M(0);
            int k = this.c.k();
            if (i(k, this.i) && yv4.b(k) != -1) {
                yv4.e(k, this.d);
                if (this.m == C.TIME_UNSET) {
                    this.m = this.k.getTimeUs(mb2Var.getPosition());
                    if (this.b != C.TIME_UNSET) {
                        this.m += this.b - this.k.getTimeUs(0L);
                    }
                }
                this.p = this.d.c;
            } else {
                mb2Var.skipFully(1);
                this.i = 0;
                return 0;
            }
        }
        int b = this.h.b(mb2Var, this.p, true);
        if (b == -1) {
            return -1;
        }
        int i = this.p - b;
        this.p = i;
        if (i > 0) {
            return 0;
        }
        this.h.a(this.m + ((this.n * 1000000) / yv4Var.d), 1, this.d.c, 0, null);
        this.n += this.d.g;
        this.p = 0;
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean a(mb2 mb2Var) {
        return p(mb2Var, true);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.g = tb2Var;
        this.h = tb2Var.track(0, 1);
        this.g.endTracks();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        Metadata metadata;
        if (this.i == 0) {
            try {
                p(mb2Var, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.k == null) {
            a m = m(mb2Var);
            yu4 l = l(this.j, mb2Var.getPosition());
            if (this.l) {
                this.k = new a.C0211a();
            } else {
                if (l != null) {
                    this.k = l;
                } else if (m != null) {
                    this.k = m;
                }
                a aVar = this.k;
                if (aVar == null || (!aVar.isSeekable() && (this.a & 1) != 0)) {
                    this.k = g(mb2Var);
                }
            }
            this.g.h(this.k);
            x68 x68Var = this.h;
            yv4 yv4Var = this.d;
            String str = yv4Var.b;
            int i = yv4Var.e;
            int i2 = yv4Var.d;
            rw2 rw2Var = this.e;
            int i3 = rw2Var.a;
            int i4 = rw2Var.b;
            if ((this.a & 2) != 0) {
                metadata = null;
            } else {
                metadata = this.j;
            }
            x68Var.c(Format.z(null, str, null, -1, 4096, i, i2, -1, i3, i4, null, null, 0, null, metadata));
            this.f190o = mb2Var.getPosition();
        } else if (this.f190o != 0) {
            long position = mb2Var.getPosition();
            long j = this.f190o;
            if (position < j) {
                mb2Var.skipFully((int) (j - position));
            }
        }
        return o(mb2Var);
    }

    public void f() {
        this.l = true;
    }

    public final a g(mb2 mb2Var) {
        mb2Var.peekFully(this.c.a, 0, 4);
        this.c.M(0);
        yv4.e(this.c.k(), this.d);
        return new z21(mb2Var.getLength(), mb2Var.getPosition(), this.d);
    }

    public final a m(mb2 mb2Var) {
        int i;
        em5 em5Var = new em5(this.d.c);
        mb2Var.peekFully(em5Var.a, 0, this.d.c);
        yv4 yv4Var = this.d;
        if ((yv4Var.a & 1) != 0) {
            if (yv4Var.e != 1) {
                i = 36;
            }
            i = 21;
        } else {
            if (yv4Var.e == 1) {
                i = 13;
            }
            i = 21;
        }
        int h = h(em5Var, i);
        if (h != 1483304551 && h != 1231971951) {
            if (h == 1447187017) {
                el8 a = el8.a(mb2Var.getLength(), mb2Var.getPosition(), this.d, em5Var);
                mb2Var.skipFully(this.d.c);
                return a;
            }
            mb2Var.resetPeekPosition();
            return null;
        }
        j69 a2 = j69.a(mb2Var.getLength(), mb2Var.getPosition(), this.d, em5Var);
        if (a2 != null && !this.e.a()) {
            mb2Var.resetPeekPosition();
            mb2Var.advancePeekPosition(i + Token.SETELEM_OP);
            mb2Var.peekFully(this.c.a, 0, 3);
            this.c.M(0);
            this.e.d(this.c.C());
        }
        mb2Var.skipFully(this.d.c);
        if (a2 != null && !a2.isSeekable() && h == 1231971951) {
            return g(mb2Var);
        }
        return a2;
    }

    public final boolean n(mb2 mb2Var) {
        a aVar = this.k;
        if (aVar != null) {
            long c = aVar.c();
            if (c != -1 && mb2Var.getPeekPosition() > c - 4) {
                return true;
            }
        }
        try {
            return !mb2Var.peekFully(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0099, code lost:
        if (r12 == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009b, code lost:
        r11.skipFully(r2 + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a0, code lost:
        r11.resetPeekPosition();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
        r10.i = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a5, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p(o.mb2 r11, boolean r12) {
        /*
            r10 = this;
            if (r12 == 0) goto L5
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L7
        L5:
            r0 = 131072(0x20000, float:1.83671E-40)
        L7:
            r11.resetPeekPosition()
            long r1 = r11.getPosition()
            r3 = 0
            r5 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 != 0) goto L3c
            int r1 = r10.a
            r1 = r1 & 2
            if (r1 != 0) goto L1d
            r1 = 0
            goto L1f
        L1d:
            o.ei3$a r1 = com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.r
        L1f:
            o.fi3 r2 = r10.f
            com.google.android.exoplayer2.metadata.Metadata r1 = r2.a(r11, r1)
            r10.j = r1
            if (r1 == 0) goto L2e
            o.rw2 r2 = r10.e
            r2.c(r1)
        L2e:
            long r1 = r11.getPeekPosition()
            int r2 = (int) r1
            if (r12 != 0) goto L38
            r11.skipFully(r2)
        L38:
            r1 = 0
        L39:
            r3 = 0
            r4 = 0
            goto L3f
        L3c:
            r1 = 0
            r2 = 0
            goto L39
        L3f:
            boolean r6 = r10.n(r11)
            r7 = 1
            if (r6 == 0) goto L4f
            if (r3 <= 0) goto L49
            goto L99
        L49:
            java.io.EOFException r11 = new java.io.EOFException
            r11.<init>()
            throw r11
        L4f:
            o.em5 r6 = r10.c
            r6.M(r5)
            o.em5 r6 = r10.c
            int r6 = r6.k()
            if (r1 == 0) goto L63
            long r8 = (long) r1
            boolean r8 = i(r6, r8)
            if (r8 == 0) goto L6a
        L63:
            int r8 = o.yv4.b(r6)
            r9 = -1
            if (r8 != r9) goto L8b
        L6a:
            int r1 = r4 + 1
            if (r4 != r0) goto L79
            if (r12 == 0) goto L71
            return r5
        L71:
            com.google.android.exoplayer2.ParserException r11 = new com.google.android.exoplayer2.ParserException
            java.lang.String r12 = "Searched too many bytes."
            r11.<init>(r12)
            throw r11
        L79:
            if (r12 == 0) goto L84
            r11.resetPeekPosition()
            int r3 = r2 + r1
            r11.advancePeekPosition(r3)
            goto L87
        L84:
            r11.skipFully(r7)
        L87:
            r4 = r1
            r1 = 0
            r3 = 0
            goto L3f
        L8b:
            int r3 = r3 + 1
            if (r3 != r7) goto L96
            o.yv4 r1 = r10.d
            o.yv4.e(r6, r1)
            r1 = r6
            goto La6
        L96:
            r6 = 4
            if (r3 != r6) goto La6
        L99:
            if (r12 == 0) goto La0
            int r2 = r2 + r4
            r11.skipFully(r2)
            goto La3
        La0:
            r11.resetPeekPosition()
        La3:
            r10.i = r1
            return r7
        La6:
            int r8 = r8 + (-4)
            r11.advancePeekPosition(r8)
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.p(o.mb2, boolean):boolean");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        this.i = 0;
        this.m = C.TIME_UNSET;
        this.n = 0L;
        this.p = 0;
    }

    public Mp3Extractor(int i) {
        this(i, C.TIME_UNSET);
    }

    public Mp3Extractor(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new em5(10);
        this.d = new yv4();
        this.e = new rw2();
        this.m = C.TIME_UNSET;
        this.f = new fi3();
    }
}
