package com.snaptube.ads.mraid.download;

import androidx.core.app.NotificationCompat;
import com.snaptube.player_guide.c;
import kotlin.Metadata;
import o.cr3;
import o.gq5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0011¨\u0006%"}, d2 = {"Lcom/snaptube/ads/mraid/download/H5ApkDownloadInfo;", "", "", "pkgName", "", "status", NotificationCompat.CATEGORY_PROGRESS, "", "totalLen", "<init>", "(Ljava/lang/String;IIJ)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "()J", "copy", "(Ljava/lang/String;IIJ)Lcom/snaptube/ads/mraid/download/H5ApkDownloadInfo;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPkgName", "b", "I", "getStatus", c.a, "getProgress", "d", "J", "getTotalLen", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class H5ApkDownloadInfo {
    public final String a;
    public final int b;
    public final int c;
    public final long d;

    public H5ApkDownloadInfo(@NotNull String str, int i, int i2, long j) {
        cr3.f(str, "pkgName");
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = j;
    }

    public static /* synthetic */ H5ApkDownloadInfo copy$default(H5ApkDownloadInfo h5ApkDownloadInfo, String str, int i, int i2, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = h5ApkDownloadInfo.a;
        }
        if ((i3 & 2) != 0) {
            i = h5ApkDownloadInfo.b;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = h5ApkDownloadInfo.c;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            j = h5ApkDownloadInfo.d;
        }
        return h5ApkDownloadInfo.copy(str, i4, i5, j);
    }

    @NotNull
    public final String component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final long component4() {
        return this.d;
    }

    @NotNull
    public final H5ApkDownloadInfo copy(@NotNull String str, int i, int i2, long j) {
        cr3.f(str, "pkgName");
        return new H5ApkDownloadInfo(str, i, i2, j);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof H5ApkDownloadInfo) {
            H5ApkDownloadInfo h5ApkDownloadInfo = (H5ApkDownloadInfo) obj;
            return cr3.a(this.a, h5ApkDownloadInfo.a) && this.b == h5ApkDownloadInfo.b && this.c == h5ApkDownloadInfo.c && this.d == h5ApkDownloadInfo.d;
        }
        return false;
    }

    @NotNull
    public final String getPkgName() {
        return this.a;
    }

    public final int getProgress() {
        return this.c;
    }

    public final int getStatus() {
        return this.b;
    }

    public final long getTotalLen() {
        return this.d;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + gq5.a(this.d);
    }

    @NotNull
    public String toString() {
        String str = this.a;
        int i = this.b;
        int i2 = this.c;
        long j = this.d;
        return "H5ApkDownloadInfo(pkgName=" + str + ", status=" + i + ", progress=" + i2 + ", totalLen=" + j + ")";
    }
}
