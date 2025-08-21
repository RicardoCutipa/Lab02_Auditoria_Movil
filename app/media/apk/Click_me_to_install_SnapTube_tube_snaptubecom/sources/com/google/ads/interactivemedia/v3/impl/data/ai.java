package com.google.ads.interactivemedia.v3.impl.data;
/* loaded from: classes2.dex */
public abstract class ai {
    public abstract ah build();

    public abstract ai volume(float f);

    public ai volumePercentage(int i) {
        return volume(i / 100.0f);
    }
}
