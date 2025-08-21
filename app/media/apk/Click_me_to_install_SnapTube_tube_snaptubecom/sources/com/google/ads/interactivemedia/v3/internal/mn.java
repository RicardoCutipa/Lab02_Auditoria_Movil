package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
/* loaded from: classes2.dex */
public final class mn {
    private final so a;
    private ft b;
    private ti c = new ti();
    private int d = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;

    public mn(so soVar, ft ftVar) {
        this.a = soVar;
        this.b = ftVar;
    }

    public final mm a(Uri uri) {
        return new mm(uri, this.a, this.b, this.c, null, this.d, null);
    }
}
