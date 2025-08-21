package com.google.ads.interactivemedia.v3.impl.data;
/* loaded from: classes2.dex */
final class g implements b {
    private String appState;
    private String eventId;
    private Long nativeTime;
    private Boolean nativeViewAttached;
    private v nativeViewBounds;
    private Boolean nativeViewHidden;
    private v nativeViewVisibleBounds;
    private Double nativeVolume;
    private String queryId;
    private String vastEvent;

    @Override // com.google.ads.interactivemedia.v3.impl.data.b
    public final b appState(String str) {
        if (str != null) {
            this.appState = str;
            return this;
        }
        throw new NullPointerException("Null appState");
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.b
    public final a build() {
        String str;
        String str2 = "";
        if (this.queryId == null) {
            str2 = "".concat(" queryId");
        }
        if (this.eventId == null) {
            str2 = String.valueOf(str2).concat(" eventId");
        }
        if (this.vastEvent == null) {
            str2 = String.valueOf(str2).concat(" vastEvent");
        }
        if (this.appState == null) {
            str2 = String.valueOf(str2).concat(" appState");
        }
        if (this.nativeTime == null) {
            str2 = String.valueOf(str2).concat(" nativeTime");
        }
        if (this.nativeVolume == null) {
            str2 = String.valueOf(str2).concat(" nativeVolume");
        }
        if (this.nativeViewAttached == null) {
            str2 = String.valueOf(str2).concat(" nativeViewAttached");
        }
        if (this.nativeViewHidden == null) {
            str2 = String.valueOf(str2).concat(" nativeViewHidden");
        }
        if (this.nativeViewBounds == null) {
            str2 = String.valueOf(str2).concat(" nativeViewBounds");
        }
        if (this.nativeViewVisibleBounds == null) {
            str2 = String.valueOf(str2).concat(" nativeViewVisibleBounds");
        }
        if (!str2.isEmpty()) {
            if (str2.length() != 0) {
                str = "Missing required properties:".concat(str2);
            } else {
                str = new String("Missing required properties:");
            }
            throw new IllegalStateException(str);
        }
        return new e(this.queryId, this.eventId, this.vastEvent, this.appState, this.nativeTime.longValue(), this.nativeVolume.doubleValue(), this.nativeViewAttached.booleanValue(), this.nativeViewHidden.booleanValue(), this.nativeViewBounds, this.nativeViewVisibleBounds, null);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.b
    public final b eventId(String str) {
        if (str != null) {
            this.eventId = str;
            return this;
        }
        throw new NullPointerException("Null eventId");
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.b
    public final b nativeTime(long j) {
        this.nativeTime = Long.valueOf(j);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.b
    public final b nativeViewAttached(boolean z) {
        this.nativeViewAttached = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.b
    public final b nativeViewBounds(v vVar) {
        if (vVar != null) {
            this.nativeViewBounds = vVar;
            return this;
        }
        throw new NullPointerException("Null nativeViewBounds");
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.b
    public final b nativeViewHidden(boolean z) {
        this.nativeViewHidden = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.b
    public final b nativeViewVisibleBounds(v vVar) {
        if (vVar != null) {
            this.nativeViewVisibleBounds = vVar;
            return this;
        }
        throw new NullPointerException("Null nativeViewVisibleBounds");
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.b
    public final b nativeVolume(double d) {
        this.nativeVolume = Double.valueOf(d);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.b
    public final b queryId(String str) {
        if (str != null) {
            this.queryId = str;
            return this;
        }
        throw new NullPointerException("Null queryId");
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.b
    public final b vastEvent(String str) {
        if (str != null) {
            this.vastEvent = str;
            return this;
        }
        throw new NullPointerException("Null vastEvent");
    }
}
