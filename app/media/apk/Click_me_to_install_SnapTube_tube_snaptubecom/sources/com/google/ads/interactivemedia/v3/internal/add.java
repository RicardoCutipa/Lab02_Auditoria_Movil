package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public final class add {
    private final List<AdErrorEvent.AdErrorListener> a = new ArrayList(1);

    public final void a(AdErrorEvent.AdErrorListener adErrorListener) {
        this.a.add(adErrorListener);
    }

    public final void b(AdErrorEvent.AdErrorListener adErrorListener) {
        this.a.remove(adErrorListener);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 38);
        sb.append("ErrorListenerSupport [errorListeners=");
        sb.append(valueOf);
        sb.append("]");
        return sb.toString();
    }

    public final void a(AdErrorEvent adErrorEvent) {
        for (AdErrorEvent.AdErrorListener adErrorListener : this.a) {
            adErrorListener.onAdError(adErrorEvent);
        }
    }
}
