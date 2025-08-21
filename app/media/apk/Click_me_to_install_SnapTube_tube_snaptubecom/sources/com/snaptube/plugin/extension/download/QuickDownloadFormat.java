package com.snaptube.plugin.extension.download;

import androidx.annotation.Keep;
import com.snaptube.extractor.pluginlib.models.Format;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/snaptube/plugin/extension/download/QuickDownloadFormat;", "", Format.Fields.ALIAS, "", Format.Fields.TAG, Format.Fields.MIME, Format.Fields.EXT, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlias", "()Ljava/lang/String;", "getExt", "getMime", "getTag", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class QuickDownloadFormat {
    @NotNull
    private final String alias;
    @Nullable
    private final String ext;
    @NotNull
    private final String mime;
    @NotNull
    private final String tag;

    public QuickDownloadFormat(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        cr3.f(str, Format.Fields.ALIAS);
        cr3.f(str2, Format.Fields.TAG);
        cr3.f(str3, Format.Fields.MIME);
        this.alias = str;
        this.tag = str2;
        this.mime = str3;
        this.ext = str4;
    }

    public static /* synthetic */ QuickDownloadFormat copy$default(QuickDownloadFormat quickDownloadFormat, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = quickDownloadFormat.alias;
        }
        if ((i & 2) != 0) {
            str2 = quickDownloadFormat.tag;
        }
        if ((i & 4) != 0) {
            str3 = quickDownloadFormat.mime;
        }
        if ((i & 8) != 0) {
            str4 = quickDownloadFormat.ext;
        }
        return quickDownloadFormat.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.alias;
    }

    @NotNull
    public final String component2() {
        return this.tag;
    }

    @NotNull
    public final String component3() {
        return this.mime;
    }

    @Nullable
    public final String component4() {
        return this.ext;
    }

    @NotNull
    public final QuickDownloadFormat copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        cr3.f(str, Format.Fields.ALIAS);
        cr3.f(str2, Format.Fields.TAG);
        cr3.f(str3, Format.Fields.MIME);
        return new QuickDownloadFormat(str, str2, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof QuickDownloadFormat) {
            QuickDownloadFormat quickDownloadFormat = (QuickDownloadFormat) obj;
            return cr3.a(this.alias, quickDownloadFormat.alias) && cr3.a(this.tag, quickDownloadFormat.tag) && cr3.a(this.mime, quickDownloadFormat.mime) && cr3.a(this.ext, quickDownloadFormat.ext);
        }
        return false;
    }

    @NotNull
    public final String getAlias() {
        return this.alias;
    }

    @Nullable
    public final String getExt() {
        return this.ext;
    }

    @NotNull
    public final String getMime() {
        return this.mime;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        int hashCode = ((((this.alias.hashCode() * 31) + this.tag.hashCode()) * 31) + this.mime.hashCode()) * 31;
        String str = this.ext;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.alias;
        String str2 = this.tag;
        String str3 = this.mime;
        String str4 = this.ext;
        return "QuickDownloadFormat(alias=" + str + ", tag=" + str2 + ", mime=" + str3 + ", ext=" + str4 + ")";
    }
}
