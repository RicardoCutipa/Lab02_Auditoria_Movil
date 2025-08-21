package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import o.h17;
/* loaded from: classes2.dex */
public final class xb6 implements Extractor {
    public final Format a;
    public x68 c;
    public int e;
    public long f;
    public int g;
    public int h;
    public final em5 b = new em5(9);
    public int d = 0;

    public xb6(Format format) {
        this.a = format;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean a(mb2 mb2Var) {
        this.b.H();
        mb2Var.peekFully(this.b.a, 0, 8);
        if (this.b.k() != 1380139777) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        tb2Var.h(new h17.b(C.TIME_UNSET));
        this.c = tb2Var.track(0, 3);
        tb2Var.endTracks();
        this.c.c(this.a);
    }

    public final boolean c(mb2 mb2Var) {
        this.b.H();
        if (!mb2Var.readFully(this.b.a, 0, 8, true)) {
            return false;
        }
        if (this.b.k() == 1380139777) {
            this.e = this.b.z();
            return true;
        }
        throw new IOException("Input not RawCC");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        while (true) {
            int i = this.d;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        e(mb2Var);
                        this.d = 1;
                        return 0;
                    }
                    throw new IllegalStateException();
                } else if (f(mb2Var)) {
                    this.d = 2;
                } else {
                    this.d = 0;
                    return -1;
                }
            } else if (!c(mb2Var)) {
                return -1;
            } else {
                this.d = 1;
            }
        }
    }

    public final void e(mb2 mb2Var) {
        while (this.g > 0) {
            this.b.H();
            mb2Var.readFully(this.b.a, 0, 3);
            this.c.d(this.b, 3);
            this.h += 3;
            this.g--;
        }
        int i = this.h;
        if (i > 0) {
            this.c.a(this.f, 1, i, 0, null);
        }
    }

    public final boolean f(mb2 mb2Var) {
        this.b.H();
        int i = this.e;
        if (i == 0) {
            if (!mb2Var.readFully(this.b.a, 0, 5, true)) {
                return false;
            }
            this.f = (this.b.B() * 1000) / 45;
        } else if (i == 1) {
            if (!mb2Var.readFully(this.b.a, 0, 9, true)) {
                return false;
            }
            this.f = this.b.s();
        } else {
            throw new ParserException("Unsupported version number: " + this.e);
        }
        this.g = this.b.z();
        this.h = 0;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        this.d = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }
}
