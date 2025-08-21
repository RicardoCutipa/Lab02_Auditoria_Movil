package com.google.ads.interactivemedia.v3.internal;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
@TargetApi(21)
/* loaded from: classes2.dex */
final class jp implements jn {
    private final int a;
    private MediaCodecInfo[] b;

    public jp(boolean z) {
        this.a = z ? 1 : 0;
    }

    private final void c() {
        if (this.b == null) {
            this.b = new MediaCodecList(this.a).getCodecInfos();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jn
    public final int a() {
        c();
        return this.b.length;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jn
    public final boolean b() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jn
    public final MediaCodecInfo a(int i) {
        c();
        return this.b[i];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.jn
    public final boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }
}
