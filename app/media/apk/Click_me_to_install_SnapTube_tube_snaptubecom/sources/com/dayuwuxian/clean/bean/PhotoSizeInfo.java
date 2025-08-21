package com.dayuwuxian.clean.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.File;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u001b\u001a\u00020\u001cJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\bHÖ\u0001J\u0006\u0010#\u001a\u00020\u001cJ\u0006\u0010$\u001a\u00020\u001cJ\u0006\u0010%\u001a\u00020\u001cJ\u0006\u0010&\u001a\u00020\u001cJ\u0006\u0010'\u001a\u00020\u001cJ\u0006\u0010(\u001a\u00020\u001cJ\u0006\u0010)\u001a\u00020\u001cJ\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u001a¨\u0006+"}, d2 = {"Lcom/dayuwuxian/clean/bean/PhotoSizeInfo;", "", "photoPath", "", "photoType", "Lsnap/clean/boost/fast/security/master/data/GarbageType;", "(Ljava/lang/String;Lsnap/clean/boost/fast/security/master/data/GarbageType;)V", "attributeFlags", "", "getAttributeFlags", "()I", "setAttributeFlags", "(I)V", "getPhotoPath", "()Ljava/lang/String;", "photoSize", "", "getPhotoSize", "()J", "setPhotoSize", "(J)V", "getPhotoType", "()Lsnap/clean/boost/fast/security/master/data/GarbageType;", "photoUUID", "getPhotoUUID", "setPhotoUUID", "(Ljava/lang/String;)V", "canShowInHome", "", "component1", "component2", "copy", "equals", "other", "hashCode", "isAutoKeep", "isChecked", "isFileExists", "isHide", "isKeep", "isNormal", "isTransfer", "toString", "clean_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PhotoSizeInfo {
    @ColumnInfo(name = "attribute")
    private int attributeFlags;
    @ColumnInfo(name = MBridgeConstans.DYNAMIC_VIEW_WX_PATH)
    @Nullable
    private final String photoPath;
    @ColumnInfo(name = Format.Fields.SIZE)
    private long photoSize;
    @ColumnInfo(name = "type")
    @NotNull
    private final GarbageType photoType;
    @ColumnInfo(name = "uuid")
    @Nullable
    private String photoUUID;

    public PhotoSizeInfo(@Nullable String str, @NotNull GarbageType garbageType) {
        cr3.f(garbageType, "photoType");
        this.photoPath = str;
        this.photoType = garbageType;
        this.attributeFlags = 16;
    }

    public static /* synthetic */ PhotoSizeInfo copy$default(PhotoSizeInfo photoSizeInfo, String str, GarbageType garbageType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = photoSizeInfo.photoPath;
        }
        if ((i & 2) != 0) {
            garbageType = photoSizeInfo.photoType;
        }
        return photoSizeInfo.copy(str, garbageType);
    }

    public final boolean canShowInHome() {
        return isNormal();
    }

    @Nullable
    public final String component1() {
        return this.photoPath;
    }

    @NotNull
    public final GarbageType component2() {
        return this.photoType;
    }

    @NotNull
    public final PhotoSizeInfo copy(@Nullable String str, @NotNull GarbageType garbageType) {
        cr3.f(garbageType, "photoType");
        return new PhotoSizeInfo(str, garbageType);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PhotoSizeInfo) {
            PhotoSizeInfo photoSizeInfo = (PhotoSizeInfo) obj;
            return cr3.a(this.photoPath, photoSizeInfo.photoPath) && this.photoType == photoSizeInfo.photoType;
        }
        return false;
    }

    public final int getAttributeFlags() {
        return this.attributeFlags;
    }

    @Nullable
    public final String getPhotoPath() {
        return this.photoPath;
    }

    public final long getPhotoSize() {
        return this.photoSize;
    }

    @NotNull
    public final GarbageType getPhotoType() {
        return this.photoType;
    }

    @Nullable
    public final String getPhotoUUID() {
        return this.photoUUID;
    }

    public int hashCode() {
        String str = this.photoPath;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.photoType.hashCode();
    }

    public final boolean isAutoKeep() {
        if ((this.attributeFlags & 240) == 48) {
            return true;
        }
        return false;
    }

    public final boolean isChecked() {
        if ((this.attributeFlags & 15) == 15) {
            return true;
        }
        return false;
    }

    public final boolean isFileExists() {
        if (this.photoType == GarbageType.TYPE_PHOTO) {
            return true;
        }
        if (!TextUtils.isEmpty(this.photoPath)) {
            String str = this.photoPath;
            cr3.c(str);
            return new File(str).exists();
        }
        return false;
    }

    public final boolean isHide() {
        if ((this.attributeFlags & 240) == 240) {
            return true;
        }
        return false;
    }

    public final boolean isKeep() {
        if ((this.attributeFlags & 240) == 64) {
            return true;
        }
        return false;
    }

    public final boolean isNormal() {
        if ((this.attributeFlags & 240) == 16) {
            return true;
        }
        return false;
    }

    public final boolean isTransfer() {
        if (isNormal() && isChecked()) {
            return true;
        }
        return false;
    }

    public final void setAttributeFlags(int i) {
        this.attributeFlags = i;
    }

    public final void setPhotoSize(long j) {
        this.photoSize = j;
    }

    public final void setPhotoUUID(@Nullable String str) {
        this.photoUUID = str;
    }

    @NotNull
    public String toString() {
        String str = this.photoPath;
        GarbageType garbageType = this.photoType;
        return "PhotoSizeInfo(photoPath=" + str + ", photoType=" + garbageType + ")";
    }
}
