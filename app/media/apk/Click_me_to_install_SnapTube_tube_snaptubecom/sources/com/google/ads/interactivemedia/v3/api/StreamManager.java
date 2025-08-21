package com.google.ads.interactivemedia.v3.api;

import java.util.List;
/* loaded from: classes2.dex */
public interface StreamManager extends BaseManager {
    double getContentTimeForStreamTime(double d);

    List<CuePoint> getCuePoints();

    CuePoint getPreviousCuePointForStreamTime(double d);

    String getStreamId();

    double getStreamTimeForContentTime(double d);
}
