package com.snaptube.premium.log.network;

import androidx.annotation.Keep;
import java.util.Set;
import kotlin.Metadata;
import o.cr3;
import o.gq5;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/snaptube/premium/log/network/OnlineDnsDetectConfig;", "", "enable", "", "isOkHttpDnsEnable", "maxTimesInDay", "", "interval", "urls", "", "", "(ZZJJLjava/util/Set;)V", "getEnable", "()Z", "getInterval", "()J", "getMaxTimesInDay", "getUrls", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class OnlineDnsDetectConfig {
    private final boolean enable;
    private final long interval;
    private final boolean isOkHttpDnsEnable;
    private final long maxTimesInDay;
    @NotNull
    private final Set<String> urls;

    public OnlineDnsDetectConfig(boolean z, boolean z2, long j, long j2, @NotNull Set<String> set) {
        cr3.f(set, "urls");
        this.enable = z;
        this.isOkHttpDnsEnable = z2;
        this.maxTimesInDay = j;
        this.interval = j2;
        this.urls = set;
    }

    public static /* synthetic */ OnlineDnsDetectConfig copy$default(OnlineDnsDetectConfig onlineDnsDetectConfig, boolean z, boolean z2, long j, long j2, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            z = onlineDnsDetectConfig.enable;
        }
        if ((i & 2) != 0) {
            z2 = onlineDnsDetectConfig.isOkHttpDnsEnable;
        }
        boolean z3 = z2;
        if ((i & 4) != 0) {
            j = onlineDnsDetectConfig.maxTimesInDay;
        }
        long j3 = j;
        if ((i & 8) != 0) {
            j2 = onlineDnsDetectConfig.interval;
        }
        long j4 = j2;
        Set<String> set2 = set;
        if ((i & 16) != 0) {
            set2 = onlineDnsDetectConfig.urls;
        }
        return onlineDnsDetectConfig.copy(z, z3, j3, j4, set2);
    }

    public final boolean component1() {
        return this.enable;
    }

    public final boolean component2() {
        return this.isOkHttpDnsEnable;
    }

    public final long component3() {
        return this.maxTimesInDay;
    }

    public final long component4() {
        return this.interval;
    }

    @NotNull
    public final Set<String> component5() {
        return this.urls;
    }

    @NotNull
    public final OnlineDnsDetectConfig copy(boolean z, boolean z2, long j, long j2, @NotNull Set<String> set) {
        cr3.f(set, "urls");
        return new OnlineDnsDetectConfig(z, z2, j, j2, set);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnlineDnsDetectConfig) {
            OnlineDnsDetectConfig onlineDnsDetectConfig = (OnlineDnsDetectConfig) obj;
            return this.enable == onlineDnsDetectConfig.enable && this.isOkHttpDnsEnable == onlineDnsDetectConfig.isOkHttpDnsEnable && this.maxTimesInDay == onlineDnsDetectConfig.maxTimesInDay && this.interval == onlineDnsDetectConfig.interval && cr3.a(this.urls, onlineDnsDetectConfig.urls);
        }
        return false;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final long getInterval() {
        return this.interval;
    }

    public final long getMaxTimesInDay() {
        return this.maxTimesInDay;
    }

    @NotNull
    public final Set<String> getUrls() {
        return this.urls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z = this.enable;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.isOkHttpDnsEnable;
        return ((((((i + (z2 ? 1 : z2 ? 1 : 0)) * 31) + gq5.a(this.maxTimesInDay)) * 31) + gq5.a(this.interval)) * 31) + this.urls.hashCode();
    }

    public final boolean isOkHttpDnsEnable() {
        return this.isOkHttpDnsEnable;
    }

    @NotNull
    public String toString() {
        boolean z = this.enable;
        boolean z2 = this.isOkHttpDnsEnable;
        long j = this.maxTimesInDay;
        long j2 = this.interval;
        Set<String> set = this.urls;
        return "OnlineDnsDetectConfig(enable=" + z + ", isOkHttpDnsEnable=" + z2 + ", maxTimesInDay=" + j + ", interval=" + j2 + ", urls=" + set + ")";
    }

    public /* synthetic */ OnlineDnsDetectConfig(boolean z, boolean z2, long j, long j2, Set set, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? 3L : j, (i & 8) != 0 ? 180L : j2, set);
    }
}
