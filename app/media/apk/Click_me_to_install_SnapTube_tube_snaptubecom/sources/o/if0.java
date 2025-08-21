package o;

import com.google.android.exoplayer2.upstream.cache.Cache;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSink;
import o.sc1;
/* loaded from: classes2.dex */
public final class if0 implements sc1.a {
    public final Cache a;
    public final long b;
    public final int c;

    public if0(Cache cache, long j) {
        this(cache, j, CacheDataSink.DEFAULT_BUFFER_SIZE);
    }

    @Override // o.sc1.a
    public sc1 createDataSink() {
        return new com.google.android.exoplayer2.upstream.cache.CacheDataSink(this.a, this.b, this.c);
    }

    public if0(Cache cache, long j, int i) {
        this.a = cache;
        this.b = j;
        this.c = i;
    }
}
