package com.dayuwuxian.clean.bean;

import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.Metadata;
import o.cr3;
import o.gq5;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/dayuwuxian/clean/bean/SpecialSizeInfo;", "", Format.Fields.SIZE, "", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "", "(JLjava/lang/String;)V", "getPath", "()Ljava/lang/String;", "setPath", "(Ljava/lang/String;)V", "getSize", "()J", "setSize", "(J)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "clean_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class SpecialSizeInfo {
    @ColumnInfo(name = MBridgeConstans.DYNAMIC_VIEW_WX_PATH)
    @Nullable
    private String path;
    @ColumnInfo(name = Format.Fields.SIZE)
    private long size;

    public SpecialSizeInfo() {
        this(0L, null, 3, null);
    }

    public static /* synthetic */ SpecialSizeInfo copy$default(SpecialSizeInfo specialSizeInfo, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = specialSizeInfo.size;
        }
        if ((i & 2) != 0) {
            str = specialSizeInfo.path;
        }
        return specialSizeInfo.copy(j, str);
    }

    public final long component1() {
        return this.size;
    }

    @Nullable
    public final String component2() {
        return this.path;
    }

    @NotNull
    public final SpecialSizeInfo copy(long j, @Nullable String str) {
        return new SpecialSizeInfo(j, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SpecialSizeInfo) {
            SpecialSizeInfo specialSizeInfo = (SpecialSizeInfo) obj;
            return this.size == specialSizeInfo.size && cr3.a(this.path, specialSizeInfo.path);
        }
        return false;
    }

    @Nullable
    public final String getPath() {
        return this.path;
    }

    public final long getSize() {
        return this.size;
    }

    public int hashCode() {
        int a = gq5.a(this.size) * 31;
        String str = this.path;
        return a + (str == null ? 0 : str.hashCode());
    }

    public final void setPath(@Nullable String str) {
        this.path = str;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    @NotNull
    public String toString() {
        long j = this.size;
        String str = this.path;
        return "SpecialSizeInfo(size=" + j + ", path=" + str + ")";
    }

    public SpecialSizeInfo(long j, @Nullable String str) {
        this.size = j;
        this.path = str;
    }

    public /* synthetic */ SpecialSizeInfo(long j, String str, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : str);
    }
}
