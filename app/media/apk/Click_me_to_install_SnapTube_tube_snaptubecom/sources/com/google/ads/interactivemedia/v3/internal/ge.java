package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes2.dex */
public final class ge implements fq {
    private static final int[] b;
    private static final int e;
    private final byte[] f;
    private final int g;
    private boolean h;
    private long i;
    private int j;
    private int k;
    private boolean l;
    private long m;
    private int n;

    /* renamed from: o  reason: collision with root package name */
    private int f140o;
    private long p;
    private fs q;
    private gc r;
    private fy s;
    private boolean t;
    private static final int[] a = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final byte[] c = vf.c("#!AMR\n");
    private static final byte[] d = vf.c("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        b = iArr;
        e = iArr[8];
    }

    public ge() {
        this(0);
    }

    private final boolean b(fr frVar) throws IOException, InterruptedException {
        byte[] bArr = c;
        if (a(frVar, bArr)) {
            this.h = false;
            frVar.b(bArr.length);
            return true;
        }
        byte[] bArr2 = d;
        if (!a(frVar, bArr2)) {
            return false;
        }
        this.h = true;
        frVar.b(bArr2.length);
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final boolean a(fr frVar) throws IOException, InterruptedException {
        return b(frVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void c() {
    }

    private ge(int i) {
        this.g = 0;
        this.f = new byte[1];
        this.n = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        r0 = com.google.ads.interactivemedia.v3.internal.ge.b[r0];
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int c(com.google.ads.interactivemedia.v3.internal.fr r12) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.ge.c(com.google.ads.interactivemedia.v3.internal.fr):int");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(fs fsVar) {
        this.q = fsVar;
        this.r = fsVar.a(0, 1);
        fsVar.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final int a(fr frVar, fx fxVar) throws IOException, InterruptedException {
        int i;
        if (frVar.c() == 0 && !b(frVar)) {
            throw new ca("Could not find AMR header.");
        }
        if (!this.t) {
            this.t = true;
            boolean z = this.h;
            this.r.a(bs.a((String) null, z ? MimeTypes.AUDIO_AMR_WB : MimeTypes.AUDIO_AMR_NB, (String) null, -1, e, 1, z ? 16000 : 8000, -1, (List<byte[]>) null, (fa) null, 0, (String) null));
        }
        int c2 = c(frVar);
        long d2 = frVar.d();
        if (!this.l) {
            if ((this.g & 1) != 0 && d2 != -1 && ((i = this.n) == -1 || i == this.j)) {
                if (this.f140o >= 20 || c2 == -1) {
                    fo foVar = new fo(d2, this.m, (int) (((i << 3) * 1000000) / 20000), i);
                    this.s = foVar;
                    this.q.a(foVar);
                    this.l = true;
                }
            } else {
                ga gaVar = new ga(C.TIME_UNSET);
                this.s = gaVar;
                this.q.a(gaVar);
                this.l = true;
            }
        }
        return c2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(long j, long j2) {
        this.i = 0L;
        this.j = 0;
        this.k = 0;
        if (j != 0) {
            fy fyVar = this.s;
            if (fyVar instanceof fo) {
                this.p = ((fo) fyVar).b(j);
                return;
            }
        }
        this.p = 0L;
    }

    private static boolean a(fr frVar, byte[] bArr) throws IOException, InterruptedException {
        frVar.a();
        byte[] bArr2 = new byte[bArr.length];
        frVar.c(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }
}
