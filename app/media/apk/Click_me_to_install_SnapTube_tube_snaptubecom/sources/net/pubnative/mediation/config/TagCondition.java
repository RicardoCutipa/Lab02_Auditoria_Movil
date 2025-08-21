package net.pubnative.mediation.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lnet/pubnative/mediation/config/TagCondition;", "", "region", "", "", "deviceId", "(Ljava/util/List;Ljava/util/List;)V", "getDeviceId", "()Ljava/util/List;", "getRegion", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TagCondition {
    @SerializedName("device_id")
    @NotNull
    private final List<String> deviceId;
    @SerializedName("region")
    @NotNull
    private final List<String> region;

    public TagCondition(@NotNull List<String> list, @NotNull List<String> list2) {
        cr3.f(list, "region");
        cr3.f(list2, "deviceId");
        this.region = list;
        this.deviceId = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TagCondition copy$default(TagCondition tagCondition, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tagCondition.region;
        }
        if ((i & 2) != 0) {
            list2 = tagCondition.deviceId;
        }
        return tagCondition.copy(list, list2);
    }

    @NotNull
    public final List<String> component1() {
        return this.region;
    }

    @NotNull
    public final List<String> component2() {
        return this.deviceId;
    }

    @NotNull
    public final TagCondition copy(@NotNull List<String> list, @NotNull List<String> list2) {
        cr3.f(list, "region");
        cr3.f(list2, "deviceId");
        return new TagCondition(list, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TagCondition) {
            TagCondition tagCondition = (TagCondition) obj;
            return cr3.a(this.region, tagCondition.region) && cr3.a(this.deviceId, tagCondition.deviceId);
        }
        return false;
    }

    @NotNull
    public final List<String> getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final List<String> getRegion() {
        return this.region;
    }

    public int hashCode() {
        return (this.region.hashCode() * 31) + this.deviceId.hashCode();
    }

    @NotNull
    public String toString() {
        List<String> list = this.region;
        List<String> list2 = this.deviceId;
        return "TagCondition(region=" + list + ", deviceId=" + list2 + ")";
    }
}
