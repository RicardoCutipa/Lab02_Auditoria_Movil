package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
/* loaded from: classes2.dex */
public final class acc implements AdErrorEvent {
    private final AdError a;
    private final Object b;

    public acc(AdError adError) {
        this.a = adError;
        this.b = null;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent
    public final AdError getError() {
        return this.a;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent
    public final Object getUserRequestContext() {
        return this.b;
    }

    public acc(AdError adError, Object obj) {
        this.a = adError;
        this.b = obj;
    }
}
