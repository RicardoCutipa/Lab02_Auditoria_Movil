package com.snaptube.exoplayer.impl;

import o.ie3;
/* loaded from: classes3.dex */
public class WebViewPlaybackQuality implements ie3 {
    public final Quality a;
    public final boolean b;

    /* loaded from: classes3.dex */
    public enum Quality {
        SMALL(0, "240p"),
        MEDIUM(1, "360p"),
        LARGE(2, "480p"),
        HD720(3, "720p"),
        HD1080(4, "1080p"),
        HIGH_RES(5, "Highres"),
        DEFAULT(-1, "Default"),
        UNKNOWN(-2, "Unknown");
        
        private final String alias;
        private final int code;

        Quality(int i, String str) {
            this.code = i;
            this.alias = str;
        }
    }

    public WebViewPlaybackQuality(int i, boolean z) {
        this.a = b(i);
        this.b = z;
    }

    public static Quality b(int i) {
        Quality[] values;
        for (Quality quality : Quality.values()) {
            if (quality.code == i) {
                return quality;
            }
        }
        return null;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(ie3 ie3Var) {
        if (z()) {
            return -1;
        }
        if (!ie3Var.z()) {
            return this.a.code - ((WebViewPlaybackQuality) ie3Var).a.code;
        }
        return 1;
    }

    @Override // o.ie3
    public boolean e(ie3 ie3Var) {
        if ((ie3Var instanceof WebViewPlaybackQuality) && ((WebViewPlaybackQuality) ie3Var).a == this.a) {
            return true;
        }
        return false;
    }

    @Override // o.ie3
    public String getAlias() {
        return this.a.alias;
    }

    @Override // o.ie3
    public int getQualityId() {
        return this.a.code;
    }

    @Override // o.ie3
    public boolean z() {
        return this.b;
    }
}
