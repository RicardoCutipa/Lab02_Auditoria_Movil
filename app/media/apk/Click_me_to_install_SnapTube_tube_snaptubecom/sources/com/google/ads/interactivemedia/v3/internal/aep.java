package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.player.AdProgressProvider;
/* loaded from: classes2.dex */
public interface aep extends AdErrorEvent.AdErrorListener, AdProgressProvider {
    void a(adr adrVar, com.google.ads.interactivemedia.v3.impl.data.aa aaVar);
}
