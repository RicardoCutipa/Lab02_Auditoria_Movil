package com.google.android.exoplayer2;
/* loaded from: classes2.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final k timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(k kVar, int i, long j) {
        this.timeline = kVar;
        this.windowIndex = i;
        this.positionMs = j;
    }
}
