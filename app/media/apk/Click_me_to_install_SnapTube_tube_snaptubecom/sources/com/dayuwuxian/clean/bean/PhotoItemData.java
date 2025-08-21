package com.dayuwuxian.clean.bean;

import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\t\u0010\u0006\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000f"}, d2 = {"Lcom/dayuwuxian/clean/bean/PhotoItemData;", "", "data", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "clean_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PhotoItemData {
    @NotNull
    private final Object data;

    public PhotoItemData(@NotNull Object obj) {
        cr3.f(obj, "data");
        this.data = obj;
    }

    public static /* synthetic */ PhotoItemData copy$default(PhotoItemData photoItemData, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = photoItemData.data;
        }
        return photoItemData.copy(obj);
    }

    @NotNull
    public final Object component1() {
        return this.data;
    }

    @NotNull
    public final PhotoItemData copy(@NotNull Object obj) {
        cr3.f(obj, "data");
        return new PhotoItemData(obj);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PhotoItemData) && cr3.a(this.data, ((PhotoItemData) obj).data);
    }

    @NotNull
    public final Object getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        Object obj = this.data;
        return "PhotoItemData(data=" + obj + ")";
    }
}
