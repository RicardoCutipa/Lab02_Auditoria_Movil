package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class k52 implements ar6 {
    public final Format a;
    public long[] c;
    public boolean d;
    public u52 e;
    public boolean f;
    public int g;
    public final i52 b = new i52();
    public long h = C.TIME_UNSET;

    public k52(u52 u52Var, Format format, boolean z) {
        this.a = format;
        this.e = u52Var;
        this.c = u52Var.b;
        d(u52Var, z);
    }

    public String a() {
        return this.e.a();
    }

    public void b(long j) {
        int g = ni8.g(this.c, j, true, false);
        this.g = g;
        if (!this.d || g != this.c.length) {
            j = C.TIME_UNSET;
        }
        this.h = j;
    }

    @Override // o.ar6
    public int c(yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (!z && this.f) {
            int i = this.g;
            if (i == this.c.length) {
                if (this.d) {
                    return -3;
                }
                decoderInputBuffer.j(4);
                return -4;
            }
            this.g = i + 1;
            byte[] a = this.b.a(this.e.a[i]);
            if (a == null) {
                return -3;
            }
            decoderInputBuffer.l(a.length);
            decoderInputBuffer.c.put(a);
            decoderInputBuffer.e = this.c[i];
            decoderInputBuffer.j(1);
            return -4;
        }
        yp2Var.c = this.a;
        this.f = true;
        return -5;
    }

    public void d(u52 u52Var, boolean z) {
        long j;
        int i = this.g;
        if (i == 0) {
            j = -9223372036854775807L;
        } else {
            j = this.c[i - 1];
        }
        this.d = z;
        this.e = u52Var;
        long[] jArr = u52Var.b;
        this.c = jArr;
        long j2 = this.h;
        if (j2 != C.TIME_UNSET) {
            b(j2);
        } else if (j != C.TIME_UNSET) {
            this.g = ni8.g(jArr, j, false, false);
        }
    }

    @Override // o.ar6
    public boolean isReady() {
        return true;
    }

    @Override // o.ar6
    public int skipData(long j) {
        int max = Math.max(this.g, ni8.g(this.c, j, true, false));
        int i = max - this.g;
        this.g = max;
        return i;
    }

    @Override // o.ar6
    public void maybeThrowError() {
    }
}
