package com.dayuwuxian.clean.bean;

import androidx.annotation.Keep;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/dayuwuxian/clean/bean/PreGuideConfig;", "", TtmlNode.TAG_STYLE, "", "amountMax", "oneDayMax", "(III)V", "getAmountMax", "()I", "getOneDayMax", "getStyle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "clean_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PreGuideConfig {
    private final int amountMax;
    private final int oneDayMax;
    private final int style;

    public PreGuideConfig(int i, int i2, int i3) {
        this.style = i;
        this.amountMax = i2;
        this.oneDayMax = i3;
    }

    public static /* synthetic */ PreGuideConfig copy$default(PreGuideConfig preGuideConfig, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = preGuideConfig.style;
        }
        if ((i4 & 2) != 0) {
            i2 = preGuideConfig.amountMax;
        }
        if ((i4 & 4) != 0) {
            i3 = preGuideConfig.oneDayMax;
        }
        return preGuideConfig.copy(i, i2, i3);
    }

    public final int component1() {
        return this.style;
    }

    public final int component2() {
        return this.amountMax;
    }

    public final int component3() {
        return this.oneDayMax;
    }

    @NotNull
    public final PreGuideConfig copy(int i, int i2, int i3) {
        return new PreGuideConfig(i, i2, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreGuideConfig) {
            PreGuideConfig preGuideConfig = (PreGuideConfig) obj;
            return this.style == preGuideConfig.style && this.amountMax == preGuideConfig.amountMax && this.oneDayMax == preGuideConfig.oneDayMax;
        }
        return false;
    }

    public final int getAmountMax() {
        return this.amountMax;
    }

    public final int getOneDayMax() {
        return this.oneDayMax;
    }

    public final int getStyle() {
        return this.style;
    }

    public int hashCode() {
        return (((this.style * 31) + this.amountMax) * 31) + this.oneDayMax;
    }

    @NotNull
    public String toString() {
        int i = this.style;
        int i2 = this.amountMax;
        int i3 = this.oneDayMax;
        return "PreGuideConfig(style=" + i + ", amountMax=" + i2 + ", oneDayMax=" + i3 + ")";
    }
}
