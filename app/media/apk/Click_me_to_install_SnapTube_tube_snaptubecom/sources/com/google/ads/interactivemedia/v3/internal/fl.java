package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class fl {
    public static final fl a = new fl(-3, C.TIME_UNSET, -1);
    private final int b;
    private final long c;
    private final long d;

    private fl(int i, long j, long j2) {
        this.b = i;
        this.c = j;
        this.d = j2;
    }

    public static fl a(long j, long j2) {
        return new fl(-1, j, j2);
    }

    public static fl b(long j, long j2) {
        return new fl(-2, j, j2);
    }

    public static fl a(long j) {
        return new fl(0, C.TIME_UNSET, j);
    }
}
