package io.intercom.android.sdk.helpcenter.collections;

import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import o.vu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J#\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lio/intercom/android/sdk/helpcenter/collections/CollectionsListArgs;", "", "collectionIds", "", "", "metricPlace", "(Ljava/util/List;Ljava/lang/String;)V", "getCollectionIds", "()Ljava/util/List;", "getMetricPlace", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class CollectionsListArgs {
    @NotNull
    private final List<String> collectionIds;
    @NotNull
    private final String metricPlace;

    public CollectionsListArgs(@NotNull List<String> list, @NotNull String str) {
        cr3.f(list, "collectionIds");
        cr3.f(str, "metricPlace");
        this.collectionIds = list;
        this.metricPlace = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectionsListArgs copy$default(CollectionsListArgs collectionsListArgs, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = collectionsListArgs.collectionIds;
        }
        if ((i & 2) != 0) {
            str = collectionsListArgs.metricPlace;
        }
        return collectionsListArgs.copy(list, str);
    }

    @NotNull
    public final List<String> component1() {
        return this.collectionIds;
    }

    @NotNull
    public final String component2() {
        return this.metricPlace;
    }

    @NotNull
    public final CollectionsListArgs copy(@NotNull List<String> list, @NotNull String str) {
        cr3.f(list, "collectionIds");
        cr3.f(str, "metricPlace");
        return new CollectionsListArgs(list, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CollectionsListArgs) {
            CollectionsListArgs collectionsListArgs = (CollectionsListArgs) obj;
            return cr3.a(this.collectionIds, collectionsListArgs.collectionIds) && cr3.a(this.metricPlace, collectionsListArgs.metricPlace);
        }
        return false;
    }

    @NotNull
    public final List<String> getCollectionIds() {
        return this.collectionIds;
    }

    @NotNull
    public final String getMetricPlace() {
        return this.metricPlace;
    }

    public int hashCode() {
        return (this.collectionIds.hashCode() * 31) + this.metricPlace.hashCode();
    }

    @NotNull
    public String toString() {
        return "CollectionsListArgs(collectionIds=" + this.collectionIds + ", metricPlace=" + this.metricPlace + ')';
    }

    public /* synthetic */ CollectionsListArgs(List list, String str, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? vu0.j() : list, str);
    }
}
