package com.snaptube.multiselect.pojo;

import androidx.annotation.Keep;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import kotlin.Metadata;
import o.cr3;
import o.km7;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/snaptube/multiselect/pojo/SelectAllStatus;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "Lo/km7;", "selectStMultiSelector", "", "totalCount", "itemType", "<init>", "(Lo/km7;II)V", "component1", "()Lo/km7;", "component2", "()I", "component3", "copy", "(Lo/km7;II)Lcom/snaptube/multiselect/pojo/SelectAllStatus;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lo/km7;", "getSelectStMultiSelector", "I", "getTotalCount", "getItemType", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class SelectAllStatus implements MultiItemEntity {
    private final int itemType;
    @NotNull
    private final km7 selectStMultiSelector;
    private final int totalCount;

    public SelectAllStatus(@NotNull km7 km7Var, int i, int i2) {
        cr3.f(km7Var, "selectStMultiSelector");
        this.selectStMultiSelector = km7Var;
        this.totalCount = i;
        this.itemType = i2;
    }

    public static /* synthetic */ SelectAllStatus copy$default(SelectAllStatus selectAllStatus, km7 km7Var, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            km7Var = selectAllStatus.selectStMultiSelector;
        }
        if ((i3 & 2) != 0) {
            i = selectAllStatus.totalCount;
        }
        if ((i3 & 4) != 0) {
            i2 = selectAllStatus.itemType;
        }
        return selectAllStatus.copy(km7Var, i, i2);
    }

    @NotNull
    public final km7 component1() {
        return this.selectStMultiSelector;
    }

    public final int component2() {
        return this.totalCount;
    }

    public final int component3() {
        return this.itemType;
    }

    @NotNull
    public final SelectAllStatus copy(@NotNull km7 km7Var, int i, int i2) {
        cr3.f(km7Var, "selectStMultiSelector");
        return new SelectAllStatus(km7Var, i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SelectAllStatus) {
            SelectAllStatus selectAllStatus = (SelectAllStatus) obj;
            return cr3.a(this.selectStMultiSelector, selectAllStatus.selectStMultiSelector) && this.totalCount == selectAllStatus.totalCount && this.itemType == selectAllStatus.itemType;
        }
        return false;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    @NotNull
    public final km7 getSelectStMultiSelector() {
        return this.selectStMultiSelector;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        return (((this.selectStMultiSelector.hashCode() * 31) + this.totalCount) * 31) + this.itemType;
    }

    @NotNull
    public String toString() {
        km7 km7Var = this.selectStMultiSelector;
        int i = this.totalCount;
        int i2 = this.itemType;
        return "SelectAllStatus(selectStMultiSelector=" + km7Var + ", totalCount=" + i + ", itemType=" + i2 + ")";
    }

    public /* synthetic */ SelectAllStatus(km7 km7Var, int i, int i2, int i3, nf1 nf1Var) {
        this(km7Var, i, (i3 & 4) != 0 ? 10 : i2);
    }
}
