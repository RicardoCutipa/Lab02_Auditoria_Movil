package o;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.hls.SampleQueueMappingException;
/* loaded from: classes2.dex */
public final class l43 implements ar6 {
    public final int a;
    public final p43 b;
    public int c = -1;

    public l43(p43 p43Var, int i) {
        this.b = p43Var;
        this.a = i;
    }

    public void a() {
        boolean z;
        if (this.c == -1) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        this.c = this.b.m(this.a);
    }

    public final boolean b() {
        int i = this.c;
        if (i != -1 && i != -3 && i != -2) {
            return true;
        }
        return false;
    }

    @Override // o.ar6
    public int c(yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z) {
        if (this.c == -3) {
            decoderInputBuffer.a(4);
            return -4;
        } else if (!b()) {
            return -3;
        } else {
            return this.b.O(this.c, yp2Var, decoderInputBuffer, z);
        }
    }

    public void d() {
        if (this.c != -1) {
            this.b.Z(this.a);
            this.c = -1;
        }
    }

    @Override // o.ar6
    public boolean isReady() {
        if (this.c != -3 && (!b() || !this.b.C(this.c))) {
            return false;
        }
        return true;
    }

    @Override // o.ar6
    public void maybeThrowError() {
        int i = this.c;
        if (i != -2) {
            if (i == -1) {
                this.b.F();
                return;
            } else if (i != -3) {
                this.b.G(i);
                return;
            } else {
                return;
            }
        }
        throw new SampleQueueMappingException(this.b.getTrackGroups().a(this.a).a(0).i);
    }

    @Override // o.ar6
    public int skipData(long j) {
        if (b()) {
            return this.b.Y(this.c, j);
        }
        return 0;
    }
}
