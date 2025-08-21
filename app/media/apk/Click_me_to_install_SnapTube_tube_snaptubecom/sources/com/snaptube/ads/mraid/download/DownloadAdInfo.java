package com.snaptube.ads.mraid.download;

import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/snaptube/ads/mraid/download/DownloadAdInfo;", "", "", "pkgName", Format.Fields.DOWNLOAD_URL, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/snaptube/ads/mraid/download/DownloadAdInfo;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPkgName", "b", "getDownloadUrl", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class DownloadAdInfo {
    public final String a;
    public final String b;

    public DownloadAdInfo(@NotNull String str, @NotNull String str2) {
        cr3.f(str, "pkgName");
        cr3.f(str2, Format.Fields.DOWNLOAD_URL);
        this.a = str;
        this.b = str2;
    }

    public static /* synthetic */ DownloadAdInfo copy$default(DownloadAdInfo downloadAdInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = downloadAdInfo.a;
        }
        if ((i & 2) != 0) {
            str2 = downloadAdInfo.b;
        }
        return downloadAdInfo.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.a;
    }

    @NotNull
    public final String component2() {
        return this.b;
    }

    @NotNull
    public final DownloadAdInfo copy(@NotNull String str, @NotNull String str2) {
        cr3.f(str, "pkgName");
        cr3.f(str2, Format.Fields.DOWNLOAD_URL);
        return new DownloadAdInfo(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DownloadAdInfo) {
            DownloadAdInfo downloadAdInfo = (DownloadAdInfo) obj;
            return cr3.a(this.a, downloadAdInfo.a) && cr3.a(this.b, downloadAdInfo.b);
        }
        return false;
    }

    @NotNull
    public final String getDownloadUrl() {
        return this.b;
    }

    @NotNull
    public final String getPkgName() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.a;
        String str2 = this.b;
        return "DownloadAdInfo(pkgName=" + str + ", downloadUrl=" + str2 + ")";
    }
}
