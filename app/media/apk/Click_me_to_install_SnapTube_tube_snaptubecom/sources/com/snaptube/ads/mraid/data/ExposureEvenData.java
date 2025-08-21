package com.snaptube.ads.mraid.data;

import com.snaptube.player_guide.c;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, d2 = {"Lcom/snaptube/ads/mraid/data/ExposureEvenData;", "", "", "exposedPercentage", "Lcom/snaptube/ads/mraid/data/ViewportData;", "viewport", "Lcom/snaptube/ads/mraid/data/RectangleData;", "visibleRectangle", "<init>", "(ILcom/snaptube/ads/mraid/data/ViewportData;Lcom/snaptube/ads/mraid/data/RectangleData;)V", "component1", "()I", "component2", "()Lcom/snaptube/ads/mraid/data/ViewportData;", "component3", "()Lcom/snaptube/ads/mraid/data/RectangleData;", "copy", "(ILcom/snaptube/ads/mraid/data/ViewportData;Lcom/snaptube/ads/mraid/data/RectangleData;)Lcom/snaptube/ads/mraid/data/ExposureEvenData;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getExposedPercentage", "b", "Lcom/snaptube/ads/mraid/data/ViewportData;", "getViewport", c.a, "Lcom/snaptube/ads/mraid/data/RectangleData;", "getVisibleRectangle", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class ExposureEvenData {
    public final int a;
    public final ViewportData b;
    public final RectangleData c;

    public ExposureEvenData(int i, @NotNull ViewportData viewportData, @NotNull RectangleData rectangleData) {
        cr3.f(viewportData, "viewport");
        cr3.f(rectangleData, "visibleRectangle");
        this.a = i;
        this.b = viewportData;
        this.c = rectangleData;
    }

    public static /* synthetic */ ExposureEvenData copy$default(ExposureEvenData exposureEvenData, int i, ViewportData viewportData, RectangleData rectangleData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = exposureEvenData.a;
        }
        if ((i2 & 2) != 0) {
            viewportData = exposureEvenData.b;
        }
        if ((i2 & 4) != 0) {
            rectangleData = exposureEvenData.c;
        }
        return exposureEvenData.copy(i, viewportData, rectangleData);
    }

    public final int component1() {
        return this.a;
    }

    @NotNull
    public final ViewportData component2() {
        return this.b;
    }

    @NotNull
    public final RectangleData component3() {
        return this.c;
    }

    @NotNull
    public final ExposureEvenData copy(int i, @NotNull ViewportData viewportData, @NotNull RectangleData rectangleData) {
        cr3.f(viewportData, "viewport");
        cr3.f(rectangleData, "visibleRectangle");
        return new ExposureEvenData(i, viewportData, rectangleData);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExposureEvenData) {
            ExposureEvenData exposureEvenData = (ExposureEvenData) obj;
            return this.a == exposureEvenData.a && cr3.a(this.b, exposureEvenData.b) && cr3.a(this.c, exposureEvenData.c);
        }
        return false;
    }

    public final int getExposedPercentage() {
        return this.a;
    }

    @NotNull
    public final ViewportData getViewport() {
        return this.b;
    }

    @NotNull
    public final RectangleData getVisibleRectangle() {
        return this.c;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        int i = this.a;
        ViewportData viewportData = this.b;
        RectangleData rectangleData = this.c;
        return "ExposureEvenData(exposedPercentage=" + i + ", viewport=" + viewportData + ", visibleRectangle=" + rectangleData + ")";
    }
}
