package o;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
/* loaded from: classes2.dex */
public interface ar6 {
    int c(yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z);

    boolean isReady();

    void maybeThrowError();

    int skipData(long j);
}
