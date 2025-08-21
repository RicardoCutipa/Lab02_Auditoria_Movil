package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.afs;
@afs(a = e.class)
/* loaded from: classes2.dex */
public abstract class a {
    public static b builder() {
        return new g();
    }

    public abstract String appState();

    public abstract String eventId();

    public abstract long nativeTime();

    public abstract boolean nativeViewAttached();

    public abstract v nativeViewBounds();

    public abstract boolean nativeViewHidden();

    public abstract v nativeViewVisibleBounds();

    public abstract double nativeVolume();

    public abstract String queryId();

    public abstract String vastEvent();
}
