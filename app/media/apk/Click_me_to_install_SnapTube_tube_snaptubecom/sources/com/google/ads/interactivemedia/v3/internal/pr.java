package com.google.ads.interactivemedia.v3.internal;

import android.os.SystemClock;
import java.util.List;
/* loaded from: classes2.dex */
final class pr extends rg {
    private int b;

    public pr(mx mxVar, int[] iArr) {
        super(mxVar, iArr);
        this.b = a(mxVar.a(0));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rg, com.google.ads.interactivemedia.v3.internal.rt
    public final void a(long j, long j2, long j3, List<? extends ns> list, nt[] ntVarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (b(this.b, elapsedRealtime)) {
            for (int i = this.a - 1; i >= 0; i--) {
                if (!b(i, elapsedRealtime)) {
                    this.b = i;
                    return;
                }
            }
            throw new IllegalStateException();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rt
    public final int b() {
        return 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rt
    public final Object c() {
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rt
    public final int a() {
        return this.b;
    }
}
