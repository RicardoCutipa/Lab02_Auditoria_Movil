package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.api.player.AdProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
/* loaded from: classes2.dex */
public final class acg extends aeg {
    private final AdProgressProvider a;

    public acg(AdProgressProvider adProgressProvider, long j) {
        super(j);
        this.a = adProgressProvider;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aeg
    public final VideoProgressUpdate a() {
        return this.a.getAdProgress();
    }
}
