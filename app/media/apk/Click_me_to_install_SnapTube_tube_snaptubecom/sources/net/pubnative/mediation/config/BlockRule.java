package net.pubnative.mediation.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.gq5;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006#"}, d2 = {"Lnet/pubnative/mediation/config/BlockRule;", "", "blockId", "", "dimension", "", "dimensionDetails", "", "adTag", "startTime", "", "endTime", "(ILjava/lang/String;Ljava/util/List;IJJ)V", "getAdTag", "()I", "getBlockId", "getDimension", "()Ljava/lang/String;", "getDimensionDetails", "()Ljava/util/List;", "getEndTime", "()J", "getStartTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BlockRule {
    @SerializedName("ad_tag")
    private final int adTag;
    @SerializedName("block_id")
    private final int blockId;
    @SerializedName("dimension")
    @Nullable
    private final String dimension;
    @SerializedName("dimension_details")
    @Nullable
    private final List<String> dimensionDetails;
    @SerializedName("end_time")
    private final long endTime;
    @SerializedName("start_time")
    private final long startTime;

    public BlockRule(int i, @Nullable String str, @Nullable List<String> list, int i2, long j, long j2) {
        this.blockId = i;
        this.dimension = str;
        this.dimensionDetails = list;
        this.adTag = i2;
        this.startTime = j;
        this.endTime = j2;
    }

    public final int component1() {
        return this.blockId;
    }

    @Nullable
    public final String component2() {
        return this.dimension;
    }

    @Nullable
    public final List<String> component3() {
        return this.dimensionDetails;
    }

    public final int component4() {
        return this.adTag;
    }

    public final long component5() {
        return this.startTime;
    }

    public final long component6() {
        return this.endTime;
    }

    @NotNull
    public final BlockRule copy(int i, @Nullable String str, @Nullable List<String> list, int i2, long j, long j2) {
        return new BlockRule(i, str, list, i2, j, j2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BlockRule) {
            BlockRule blockRule = (BlockRule) obj;
            return this.blockId == blockRule.blockId && cr3.a(this.dimension, blockRule.dimension) && cr3.a(this.dimensionDetails, blockRule.dimensionDetails) && this.adTag == blockRule.adTag && this.startTime == blockRule.startTime && this.endTime == blockRule.endTime;
        }
        return false;
    }

    public final int getAdTag() {
        return this.adTag;
    }

    public final int getBlockId() {
        return this.blockId;
    }

    @Nullable
    public final String getDimension() {
        return this.dimension;
    }

    @Nullable
    public final List<String> getDimensionDetails() {
        return this.dimensionDetails;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        int i = this.blockId * 31;
        String str = this.dimension;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.dimensionDetails;
        return ((((((hashCode + (list != null ? list.hashCode() : 0)) * 31) + this.adTag) * 31) + gq5.a(this.startTime)) * 31) + gq5.a(this.endTime);
    }

    @NotNull
    public String toString() {
        int i = this.blockId;
        String str = this.dimension;
        List<String> list = this.dimensionDetails;
        int i2 = this.adTag;
        long j = this.startTime;
        long j2 = this.endTime;
        return "BlockRule(blockId=" + i + ", dimension=" + str + ", dimensionDetails=" + list + ", adTag=" + i2 + ", startTime=" + j + ", endTime=" + j2 + ")";
    }

    public /* synthetic */ BlockRule(int i, String str, List list, int i2, long j, long j2, int i3, nf1 nf1Var) {
        this(i, str, list, i2, (i3 & 16) != 0 ? 0L : j, (i3 & 32) != 0 ? 0L : j2);
    }
}
