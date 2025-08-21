package com.snaptube.ads.base;

import androidx.recyclerview.widget.k;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\u000b\u0010\nj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/snaptube/ads/base/CommonAdSize;", "", "", "", "width", "height", "<init>", "(Ljava/lang/String;III)V", "I", "getWidth", "()I", "getHeight", "Interstitial", "MREC", "Banner", "ads_base_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public enum CommonAdSize {
    Interstitial(320, 480),
    MREC(300, k.e.DEFAULT_SWIPE_ANIMATION_DURATION),
    Banner(320, 50);
    
    private final int height;
    private final int width;

    CommonAdSize(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }
}
