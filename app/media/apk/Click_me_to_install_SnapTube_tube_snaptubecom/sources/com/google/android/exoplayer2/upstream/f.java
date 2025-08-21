package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.Loader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.FileNotFoundException;
import java.io.IOException;
import o.t44;
/* loaded from: classes2.dex */
public class f implements t44 {
    public final int a;

    public f() {
        this(-1);
    }

    @Override // o.t44
    public long a(int i, long j, IOException iOException, int i2) {
        if (!(iOException instanceof HttpDataSource.InvalidResponseCodeException)) {
            return C.TIME_UNSET;
        }
        int i3 = ((HttpDataSource.InvalidResponseCodeException) iOException).responseCode;
        if (i3 != 404 && i3 != 410 && i3 != 416) {
            return C.TIME_UNSET;
        }
        return ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
    }

    @Override // o.t44
    public int b(int i) {
        int i2 = this.a;
        if (i2 == -1) {
            if (i == 7) {
                return 6;
            }
            return 3;
        }
        return i2;
    }

    @Override // o.t44
    public long c(int i, long j, IOException iOException, int i2) {
        if (!(iOException instanceof ParserException) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof Loader.UnexpectedLoaderException)) {
            return Math.min((i2 - 1) * 1000, 5000);
        }
        return C.TIME_UNSET;
    }

    public f(int i) {
        this.a = i;
    }
}
