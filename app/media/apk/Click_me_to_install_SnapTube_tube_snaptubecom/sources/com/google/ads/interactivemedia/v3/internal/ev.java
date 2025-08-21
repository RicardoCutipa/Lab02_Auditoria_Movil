package com.google.ads.interactivemedia.v3.internal;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import o.rh9;
@TargetApi(24)
/* loaded from: classes2.dex */
final class ev {
    private final MediaCodec.CryptoInfo a;
    private final MediaCodec.CryptoInfo.Pattern b;

    private ev(MediaCodec.CryptoInfo cryptoInfo) {
        this.a = cryptoInfo;
        this.b = rh9.a(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, int i2) {
        this.b.set(i, i2);
        this.a.setPattern(this.b);
    }

    public /* synthetic */ ev(MediaCodec.CryptoInfo cryptoInfo, byte b) {
        this(cryptoInfo);
    }
}
