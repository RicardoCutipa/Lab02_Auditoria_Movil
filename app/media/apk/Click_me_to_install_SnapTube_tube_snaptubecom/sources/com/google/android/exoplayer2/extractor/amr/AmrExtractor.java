package com.google.android.exoplayer2.extractor.amr;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import o.ac2;
import o.h17;
import o.mb2;
import o.ni8;
import o.tb2;
import o.x68;
import o.y06;
import o.y21;
/* loaded from: classes2.dex */
public final class AmrExtractor implements Extractor {
    public static final int[] r;
    public static final int u;
    public final byte[] a;
    public final int b;
    public boolean c;
    public long d;
    public int e;
    public int f;
    public boolean g;
    public long h;
    public int i;
    public int j;
    public long k;
    public tb2 l;
    public x68 m;
    public h17 n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f186o;
    public static final ac2 p = new ac2() { // from class: o.fg
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] k;
            k = AmrExtractor.k();
            return k;
        }
    };
    public static final int[] q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final byte[] s = ni8.f0("#!AMR\n");
    public static final byte[] t = ni8.f0("#!AMR-WB\n");

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Flags {
    }

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        r = iArr;
        u = iArr[8];
    }

    public AmrExtractor() {
        this(0);
    }

    public static int e(int i, long j) {
        return (int) (((i * 8) * 1000000) / j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] k() {
        return new Extractor[]{new AmrExtractor()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean a(mb2 mb2Var) {
        return p(mb2Var);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.l = tb2Var;
        this.m = tb2Var.track(0, 1);
        tb2Var.endTracks();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        if (mb2Var.getPosition() == 0 && !p(mb2Var)) {
            throw new ParserException("Could not find AMR header.");
        }
        l();
        int q2 = q(mb2Var);
        m(mb2Var.getLength(), q2);
        return q2;
    }

    public final h17 f(long j) {
        return new y21(j, this.h, e(this.i, 20000L), this.i);
    }

    public final int g(int i) {
        String str;
        if (!i(i)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Illegal AMR ");
            if (this.c) {
                str = "WB";
            } else {
                str = "NB";
            }
            sb.append(str);
            sb.append(" frame type ");
            sb.append(i);
            throw new ParserException(sb.toString());
        } else if (this.c) {
            return r[i];
        } else {
            return q[i];
        }
    }

    public final boolean h(int i) {
        if (!this.c && (i < 12 || i > 14)) {
            return true;
        }
        return false;
    }

    public final boolean i(int i) {
        if (i >= 0 && i <= 15 && (j(i) || h(i))) {
            return true;
        }
        return false;
    }

    public final boolean j(int i) {
        if (this.c && (i < 10 || i > 13)) {
            return true;
        }
        return false;
    }

    public final void l() {
        String str;
        int i;
        if (!this.f186o) {
            this.f186o = true;
            boolean z = this.c;
            if (z) {
                str = MimeTypes.AUDIO_AMR_WB;
            } else {
                str = MimeTypes.AUDIO_AMR_NB;
            }
            String str2 = str;
            if (z) {
                i = 16000;
            } else {
                i = 8000;
            }
            this.m.c(Format.A(null, str2, null, -1, u, 1, i, -1, null, null, 0, null));
        }
    }

    public final void m(long j, int i) {
        int i2;
        if (this.g) {
            return;
        }
        if ((this.b & 1) != 0 && j != -1 && ((i2 = this.i) == -1 || i2 == this.e)) {
            if (this.j >= 20 || i == -1) {
                h17 f = f(j);
                this.n = f;
                this.l.h(f);
                this.g = true;
                return;
            }
            return;
        }
        h17.b bVar = new h17.b(C.TIME_UNSET);
        this.n = bVar;
        this.l.h(bVar);
        this.g = true;
    }

    public final boolean n(mb2 mb2Var, byte[] bArr) {
        mb2Var.resetPeekPosition();
        byte[] bArr2 = new byte[bArr.length];
        mb2Var.peekFully(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    public final int o(mb2 mb2Var) {
        mb2Var.resetPeekPosition();
        mb2Var.peekFully(this.a, 0, 1);
        byte b = this.a[0];
        if ((b & 131) <= 0) {
            return g((b >> 3) & 15);
        }
        throw new ParserException("Invalid padding bits for frame header " + ((int) b));
    }

    public final boolean p(mb2 mb2Var) {
        byte[] bArr = s;
        if (n(mb2Var, bArr)) {
            this.c = false;
            mb2Var.skipFully(bArr.length);
            return true;
        }
        byte[] bArr2 = t;
        if (!n(mb2Var, bArr2)) {
            return false;
        }
        this.c = true;
        mb2Var.skipFully(bArr2.length);
        return true;
    }

    public final int q(mb2 mb2Var) {
        if (this.f == 0) {
            try {
                int o2 = o(mb2Var);
                this.e = o2;
                this.f = o2;
                if (this.i == -1) {
                    this.h = mb2Var.getPosition();
                    this.i = this.e;
                }
                if (this.i == this.e) {
                    this.j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int b = this.m.b(mb2Var, this.f, true);
        if (b == -1) {
            return -1;
        }
        int i = this.f - b;
        this.f = i;
        if (i > 0) {
            return 0;
        }
        this.m.a(this.k + this.d, 1, this.e, 0, null);
        this.d += 20000;
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        this.d = 0L;
        this.e = 0;
        this.f = 0;
        if (j != 0) {
            h17 h17Var = this.n;
            if (h17Var instanceof y21) {
                this.k = ((y21) h17Var).b(j);
                return;
            }
        }
        this.k = 0L;
    }

    public AmrExtractor(int i) {
        this.b = i;
        this.a = new byte[1];
        this.i = -1;
    }
}
