package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import java.util.SortedSet;
/* loaded from: classes2.dex */
public final class ada implements aei {
    private final SortedSet<Float> a;
    private aeb b;
    private String c;
    private float d = 0.0f;

    public ada(aeb aebVar, SortedSet<Float> sortedSet, String str) {
        this.b = aebVar;
        this.c = str;
        this.a = sortedSet;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.aei
    public final void a(VideoProgressUpdate videoProgressUpdate) {
        SortedSet<Float> subSet;
        if (videoProgressUpdate != null && videoProgressUpdate.getDuration() >= 0.0f) {
            float currentTime = videoProgressUpdate.getCurrentTime();
            float f = this.d;
            if (f < currentTime) {
                subSet = this.a.subSet(Float.valueOf(f), Float.valueOf(currentTime));
            } else {
                subSet = this.a.subSet(Float.valueOf(currentTime), Float.valueOf(this.d));
            }
            boolean z = !subSet.isEmpty();
            this.d = videoProgressUpdate.getCurrentTime();
            if (z) {
                this.b.b(new ado(adq.contentTimeUpdate, adr.contentTimeUpdate, this.c, videoProgressUpdate));
            }
        }
    }
}
