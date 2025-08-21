package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSpec;
/* loaded from: classes2.dex */
public abstract class uk4 extends go0 {
    public final long i;

    public uk4(com.google.android.exoplayer2.upstream.a aVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3) {
        super(aVar, dataSpec, 1, format, i, obj, j, j2);
        ju.e(format);
        this.i = j3;
    }

    public long e() {
        long j = this.i;
        if (j == -1) {
            return -1L;
        }
        return 1 + j;
    }

    public abstract boolean f();
}
