package com.snaptube.ad.guardian.entity;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.gq5;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JL\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\nHÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013¨\u0006)"}, d2 = {"Lcom/snaptube/ad/guardian/entity/InstallingConfig;", "", "type", "", "interval", "", "maxScanCount", "nextRequestTimestamp", "pkgNameList", "", "", "(Ljava/lang/Integer;JLjava/lang/Integer;JLjava/util/List;)V", "getInterval", "()J", "setInterval", "(J)V", "getMaxScanCount", "()Ljava/lang/Integer;", "setMaxScanCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getNextRequestTimestamp", "setNextRequestTimestamp", "getPkgNameList", "()Ljava/util/List;", "setPkgNameList", "(Ljava/util/List;)V", "getType", "setType", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;JLjava/lang/Integer;JLjava/util/List;)Lcom/snaptube/ad/guardian/entity/InstallingConfig;", "equals", "", "other", "hashCode", "toString", "ad_guardian_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InstallingConfig {
    private long interval;
    @Nullable
    private Integer maxScanCount;
    private long nextRequestTimestamp;
    @Nullable
    private List<String> pkgNameList;
    @Nullable
    private Integer type;

    public InstallingConfig(@Nullable Integer num, long j, @Nullable Integer num2, long j2, @Nullable List<String> list) {
        this.type = num;
        this.interval = j;
        this.maxScanCount = num2;
        this.nextRequestTimestamp = j2;
        this.pkgNameList = list;
    }

    public static /* synthetic */ InstallingConfig copy$default(InstallingConfig installingConfig, Integer num, long j, Integer num2, long j2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = installingConfig.type;
        }
        if ((i & 2) != 0) {
            j = installingConfig.interval;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            num2 = installingConfig.maxScanCount;
        }
        Integer num3 = num2;
        if ((i & 8) != 0) {
            j2 = installingConfig.nextRequestTimestamp;
        }
        long j4 = j2;
        List<String> list2 = list;
        if ((i & 16) != 0) {
            list2 = installingConfig.pkgNameList;
        }
        return installingConfig.copy(num, j3, num3, j4, list2);
    }

    @Nullable
    public final Integer component1() {
        return this.type;
    }

    public final long component2() {
        return this.interval;
    }

    @Nullable
    public final Integer component3() {
        return this.maxScanCount;
    }

    public final long component4() {
        return this.nextRequestTimestamp;
    }

    @Nullable
    public final List<String> component5() {
        return this.pkgNameList;
    }

    @NotNull
    public final InstallingConfig copy(@Nullable Integer num, long j, @Nullable Integer num2, long j2, @Nullable List<String> list) {
        return new InstallingConfig(num, j, num2, j2, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InstallingConfig) {
            InstallingConfig installingConfig = (InstallingConfig) obj;
            return cr3.a(this.type, installingConfig.type) && this.interval == installingConfig.interval && cr3.a(this.maxScanCount, installingConfig.maxScanCount) && this.nextRequestTimestamp == installingConfig.nextRequestTimestamp && cr3.a(this.pkgNameList, installingConfig.pkgNameList);
        }
        return false;
    }

    public final long getInterval() {
        return this.interval;
    }

    @Nullable
    public final Integer getMaxScanCount() {
        return this.maxScanCount;
    }

    public final long getNextRequestTimestamp() {
        return this.nextRequestTimestamp;
    }

    @Nullable
    public final List<String> getPkgNameList() {
        return this.pkgNameList;
    }

    @Nullable
    public final Integer getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.type;
        int hashCode = (((num == null ? 0 : num.hashCode()) * 31) + gq5.a(this.interval)) * 31;
        Integer num2 = this.maxScanCount;
        int hashCode2 = (((hashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + gq5.a(this.nextRequestTimestamp)) * 31;
        List<String> list = this.pkgNameList;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setInterval(long j) {
        this.interval = j;
    }

    public final void setMaxScanCount(@Nullable Integer num) {
        this.maxScanCount = num;
    }

    public final void setNextRequestTimestamp(long j) {
        this.nextRequestTimestamp = j;
    }

    public final void setPkgNameList(@Nullable List<String> list) {
        this.pkgNameList = list;
    }

    public final void setType(@Nullable Integer num) {
        this.type = num;
    }

    @NotNull
    public String toString() {
        Integer num = this.type;
        long j = this.interval;
        Integer num2 = this.maxScanCount;
        long j2 = this.nextRequestTimestamp;
        List<String> list = this.pkgNameList;
        return "InstallingConfig(type=" + num + ", interval=" + j + ", maxScanCount=" + num2 + ", nextRequestTimestamp=" + j2 + ", pkgNameList=" + list + ")";
    }

    public /* synthetic */ InstallingConfig(Integer num, long j, Integer num2, long j2, List list, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? 0 : num, (i & 2) != 0 ? 2000L : j, (i & 4) != 0 ? 300 : num2, j2, (i & 16) != 0 ? null : list);
    }
}
