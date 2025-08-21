package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.FileNotFoundException;
import java.io.IOException;
/* loaded from: classes2.dex */
public class ti {
    private final int a;

    public ti() {
        this(-1);
    }

    public long a(IOException iOException) {
        if (iOException instanceof tg) {
            int i = ((tg) iOException).a;
            return (i == 404 || i == 410) ? ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS : C.TIME_UNSET;
        }
        return C.TIME_UNSET;
    }

    public ti(int i) {
        this.a = -1;
    }

    public long a(IOException iOException, int i) {
        return ((iOException instanceof ca) || (iOException instanceof FileNotFoundException) || (iOException instanceof tr)) ? C.TIME_UNSET : Math.min((i - 1) * 1000, 5000);
    }

    public int a(int i) {
        int i2 = this.a;
        return i2 == -1 ? i == 7 ? 6 : 3 : i2;
    }
}
