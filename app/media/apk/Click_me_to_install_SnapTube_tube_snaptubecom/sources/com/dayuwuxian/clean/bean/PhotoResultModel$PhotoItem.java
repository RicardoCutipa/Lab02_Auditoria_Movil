package com.dayuwuxian.clean.bean;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import o.ca8;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u000f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0016J\u0015\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u001c\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b#\u0010$JJ\u0010%\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b*\u0010\"J\u001a\u0010+\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b.\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010 R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\"\"\u0004\b3\u00104R.\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00105\u001a\u0004\b6\u0010$\"\u0004\b7\u00108¨\u00069"}, d2 = {"com/dayuwuxian/clean/bean/PhotoResultModel$PhotoItem", "", "", "Lcom/dayuwuxian/clean/bean/PhotoInfo;", "previewList", "Lcom/dayuwuxian/clean/bean/PhotoResultType;", "photoType", "", "scanStatus", "Lkotlin/Pair;", "", "contentInfo", "<init>", "(Ljava/util/List;Lcom/dayuwuxian/clean/bean/PhotoResultType;ILkotlin/Pair;)V", "status", "Lcom/dayuwuxian/clean/bean/PhotoResultModel$PhotoItem;", "copyValue", "(I)Lcom/dayuwuxian/clean/bean/PhotoResultModel$PhotoItem;", "updateContentInfo", "(Lkotlin/Pair;)Lcom/dayuwuxian/clean/bean/PhotoResultModel$PhotoItem;", "", "isScanning", "()Z", "isCompleted", "isEmpty", "canToDetail", "other", "isSameContent", "(Lcom/dayuwuxian/clean/bean/PhotoResultModel$PhotoItem;)Z", "component1", "()Ljava/util/List;", "component2", "()Lcom/dayuwuxian/clean/bean/PhotoResultType;", "component3", "()I", "component4", "()Lkotlin/Pair;", "copy", "(Ljava/util/List;Lcom/dayuwuxian/clean/bean/PhotoResultType;ILkotlin/Pair;)Lcom/dayuwuxian/clean/bean/PhotoResultModel$PhotoItem;", "", "toString", "()Ljava/lang/String;", "hashCode", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getPreviewList", "Lcom/dayuwuxian/clean/bean/PhotoResultType;", "getPhotoType", "I", "getScanStatus", "setScanStatus", "(I)V", "Lkotlin/Pair;", "getContentInfo", "setContentInfo", "(Lkotlin/Pair;)V", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class PhotoResultModel$PhotoItem {
    @NotNull
    private Pair<Integer, Long> contentInfo;
    @NotNull
    private final PhotoResultType photoType;
    @NotNull
    private final List<PhotoInfo> previewList;
    private int scanStatus;

    public PhotoResultModel$PhotoItem(@NotNull List<PhotoInfo> list, @NotNull PhotoResultType photoResultType, int i, @NotNull Pair<Integer, Long> pair) {
        cr3.f(list, "previewList");
        cr3.f(photoResultType, "photoType");
        cr3.f(pair, "contentInfo");
        this.previewList = list;
        this.photoType = photoResultType;
        this.scanStatus = i;
        this.contentInfo = pair;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoResultModel$PhotoItem copy$default(PhotoResultModel$PhotoItem photoResultModel$PhotoItem, List list, PhotoResultType photoResultType, int i, Pair pair, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = photoResultModel$PhotoItem.previewList;
        }
        if ((i2 & 2) != 0) {
            photoResultType = photoResultModel$PhotoItem.photoType;
        }
        if ((i2 & 4) != 0) {
            i = photoResultModel$PhotoItem.scanStatus;
        }
        if ((i2 & 8) != 0) {
            pair = photoResultModel$PhotoItem.contentInfo;
        }
        return photoResultModel$PhotoItem.copy(list, photoResultType, i, pair);
    }

    public final boolean canToDetail() {
        if (this.contentInfo.getFirst().intValue() > 0) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<PhotoInfo> component1() {
        return this.previewList;
    }

    @NotNull
    public final PhotoResultType component2() {
        return this.photoType;
    }

    public final int component3() {
        return this.scanStatus;
    }

    @NotNull
    public final Pair<Integer, Long> component4() {
        return this.contentInfo;
    }

    @NotNull
    public final PhotoResultModel$PhotoItem copy(@NotNull List<PhotoInfo> list, @NotNull PhotoResultType photoResultType, int i, @NotNull Pair<Integer, Long> pair) {
        cr3.f(list, "previewList");
        cr3.f(photoResultType, "photoType");
        cr3.f(pair, "contentInfo");
        return new PhotoResultModel$PhotoItem(list, photoResultType, i, pair);
    }

    @NotNull
    public final PhotoResultModel$PhotoItem copyValue(int i) {
        PhotoResultModel$PhotoItem photoResultModel$PhotoItem = new PhotoResultModel$PhotoItem(this.previewList, this.photoType, 0, null, 12, null);
        photoResultModel$PhotoItem.scanStatus = i;
        photoResultModel$PhotoItem.contentInfo = this.contentInfo;
        return photoResultModel$PhotoItem;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PhotoResultModel$PhotoItem) {
            PhotoResultModel$PhotoItem photoResultModel$PhotoItem = (PhotoResultModel$PhotoItem) obj;
            return cr3.a(this.previewList, photoResultModel$PhotoItem.previewList) && this.photoType == photoResultModel$PhotoItem.photoType && this.scanStatus == photoResultModel$PhotoItem.scanStatus && cr3.a(this.contentInfo, photoResultModel$PhotoItem.contentInfo);
        }
        return false;
    }

    @NotNull
    public final Pair<Integer, Long> getContentInfo() {
        return this.contentInfo;
    }

    @NotNull
    public final PhotoResultType getPhotoType() {
        return this.photoType;
    }

    @NotNull
    public final List<PhotoInfo> getPreviewList() {
        return this.previewList;
    }

    public final int getScanStatus() {
        return this.scanStatus;
    }

    public int hashCode() {
        return (((((this.previewList.hashCode() * 31) + this.photoType.hashCode()) * 31) + this.scanStatus) * 31) + this.contentInfo.hashCode();
    }

    public final boolean isCompleted() {
        if (this.scanStatus == 2) {
            return true;
        }
        return false;
    }

    public final boolean isEmpty() {
        if (this.scanStatus == 2 && this.contentInfo.getFirst().intValue() <= 0) {
            return true;
        }
        return false;
    }

    public final boolean isSameContent(@NotNull PhotoResultModel$PhotoItem photoResultModel$PhotoItem) {
        cr3.f(photoResultModel$PhotoItem, "other");
        if (!cr3.a(this.contentInfo, photoResultModel$PhotoItem.contentInfo) || this.scanStatus != photoResultModel$PhotoItem.scanStatus || !cr3.a(this.previewList, photoResultModel$PhotoItem.previewList)) {
            return false;
        }
        return true;
    }

    public final boolean isScanning() {
        if (this.scanStatus == 1) {
            return true;
        }
        return false;
    }

    public final void setContentInfo(@NotNull Pair<Integer, Long> pair) {
        cr3.f(pair, "<set-?>");
        this.contentInfo = pair;
    }

    public final void setScanStatus(int i) {
        this.scanStatus = i;
    }

    @NotNull
    public String toString() {
        List<PhotoInfo> list = this.previewList;
        PhotoResultType photoResultType = this.photoType;
        int i = this.scanStatus;
        Pair<Integer, Long> pair = this.contentInfo;
        return "PhotoItem(previewList=" + list + ", photoType=" + photoResultType + ", scanStatus=" + i + ", contentInfo=" + pair + ")";
    }

    @NotNull
    public final PhotoResultModel$PhotoItem updateContentInfo(@NotNull Pair<Integer, Long> pair) {
        cr3.f(pair, "contentInfo");
        return new PhotoResultModel$PhotoItem(this.previewList, this.photoType, this.scanStatus, pair);
    }

    public /* synthetic */ PhotoResultModel$PhotoItem(List list, PhotoResultType photoResultType, int i, Pair pair, int i2, nf1 nf1Var) {
        this(list, photoResultType, (i2 & 4) != 0 ? -1 : i, (i2 & 8) != 0 ? ca8.a(0, 0L) : pair);
    }
}
