package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
/* loaded from: classes2.dex */
final class vc implements ua {
    @Override // com.google.ads.interactivemedia.v3.internal.ua
    public final long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ua
    public final long b() {
        return SystemClock.uptimeMillis();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ua
    public final uj a(Looper looper, Handler.Callback callback) {
        return new uj(new Handler(looper, callback));
    }
}
