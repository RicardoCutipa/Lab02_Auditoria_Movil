package o;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
/* loaded from: classes2.dex */
public final class u22 implements ar6 {
    @Override // o.ar6
    public int c(yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z) {
        decoderInputBuffer.j(4);
        return -4;
    }

    @Override // o.ar6
    public boolean isReady() {
        return true;
    }

    @Override // o.ar6
    public int skipData(long j) {
        return 0;
    }

    @Override // o.ar6
    public void maybeThrowError() {
    }
}
