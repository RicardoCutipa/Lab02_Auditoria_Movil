package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdProgressInfo;
import com.google.ads.interactivemedia.v3.api.CuePoint;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public final class adv {
    public final AdEvent.AdEventType a;
    public final com.google.ads.interactivemedia.v3.impl.data.c b;
    public Map<String, String> c;
    public List<CuePoint> d;
    AdProgressInfo e;
    public String f;
    public double g;

    public adv(AdEvent.AdEventType adEventType, com.google.ads.interactivemedia.v3.impl.data.c cVar) {
        this.a = adEventType;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        return ahh.a(this, obj, new String[0]);
    }

    public final int hashCode() {
        return ahj.a(this, new String[0]);
    }
}
