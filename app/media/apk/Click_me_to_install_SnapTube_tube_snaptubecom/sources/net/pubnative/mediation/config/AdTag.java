package net.pubnative.mediation.config;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lnet/pubnative/mediation/config/AdTag;", "", "tagType", "", "tagCategory", "", "tagDescription", "(ILjava/lang/String;Ljava/lang/String;)V", "getTagCategory", "()Ljava/lang/String;", "getTagDescription", "getTagType", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AdTag {
    @SerializedName("tag_category")
    @NotNull
    private final String tagCategory;
    @SerializedName("tag_description")
    @NotNull
    private final String tagDescription;
    @SerializedName("tag_type")
    private final int tagType;

    public AdTag(int i, @NotNull String str, @NotNull String str2) {
        cr3.f(str, "tagCategory");
        cr3.f(str2, "tagDescription");
        this.tagType = i;
        this.tagCategory = str;
        this.tagDescription = str2;
    }

    public static /* synthetic */ AdTag copy$default(AdTag adTag, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = adTag.tagType;
        }
        if ((i2 & 2) != 0) {
            str = adTag.tagCategory;
        }
        if ((i2 & 4) != 0) {
            str2 = adTag.tagDescription;
        }
        return adTag.copy(i, str, str2);
    }

    public final int component1() {
        return this.tagType;
    }

    @NotNull
    public final String component2() {
        return this.tagCategory;
    }

    @NotNull
    public final String component3() {
        return this.tagDescription;
    }

    @NotNull
    public final AdTag copy(int i, @NotNull String str, @NotNull String str2) {
        cr3.f(str, "tagCategory");
        cr3.f(str2, "tagDescription");
        return new AdTag(i, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AdTag) {
            AdTag adTag = (AdTag) obj;
            return this.tagType == adTag.tagType && cr3.a(this.tagCategory, adTag.tagCategory) && cr3.a(this.tagDescription, adTag.tagDescription);
        }
        return false;
    }

    @NotNull
    public final String getTagCategory() {
        return this.tagCategory;
    }

    @NotNull
    public final String getTagDescription() {
        return this.tagDescription;
    }

    public final int getTagType() {
        return this.tagType;
    }

    public int hashCode() {
        return (((this.tagType * 31) + this.tagCategory.hashCode()) * 31) + this.tagDescription.hashCode();
    }

    @NotNull
    public String toString() {
        int i = this.tagType;
        String str = this.tagCategory;
        String str2 = this.tagDescription;
        return "AdTag(tagType=" + i + ", tagCategory=" + str + ", tagDescription=" + str2 + ")";
    }
}
