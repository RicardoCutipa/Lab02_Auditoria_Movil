package com.snaptube.search.api.ins.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import o.cr3;
import o.gq5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/snaptube/search/api/ins/model/HashTag;", "", "name", "", "id", "", "mediaCount", "", "useDefaultAvatar", "", "subtitle", "(Ljava/lang/String;JIZLjava/lang/String;)V", "getId", "()J", "getMediaCount", "()I", "getName", "()Ljava/lang/String;", "getSubtitle", "getUseDefaultAvatar", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class HashTag {
    private final long id;
    @SerializedName("media_count")
    private final int mediaCount;
    @NotNull
    private final String name;
    @SerializedName("search_result_subtitle")
    @NotNull
    private final String subtitle;
    @SerializedName("use_default_avatar")
    private final boolean useDefaultAvatar;

    public HashTag(@NotNull String str, long j, int i, boolean z, @NotNull String str2) {
        cr3.f(str, "name");
        cr3.f(str2, "subtitle");
        this.name = str;
        this.id = j;
        this.mediaCount = i;
        this.useDefaultAvatar = z;
        this.subtitle = str2;
    }

    public static /* synthetic */ HashTag copy$default(HashTag hashTag, String str, long j, int i, boolean z, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = hashTag.name;
        }
        if ((i2 & 2) != 0) {
            j = hashTag.id;
        }
        long j2 = j;
        if ((i2 & 4) != 0) {
            i = hashTag.mediaCount;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            z = hashTag.useDefaultAvatar;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            str2 = hashTag.subtitle;
        }
        return hashTag.copy(str, j2, i3, z2, str2);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public final long component2() {
        return this.id;
    }

    public final int component3() {
        return this.mediaCount;
    }

    public final boolean component4() {
        return this.useDefaultAvatar;
    }

    @NotNull
    public final String component5() {
        return this.subtitle;
    }

    @NotNull
    public final HashTag copy(@NotNull String str, long j, int i, boolean z, @NotNull String str2) {
        cr3.f(str, "name");
        cr3.f(str2, "subtitle");
        return new HashTag(str, j, i, z, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HashTag) {
            HashTag hashTag = (HashTag) obj;
            return cr3.a(this.name, hashTag.name) && this.id == hashTag.id && this.mediaCount == hashTag.mediaCount && this.useDefaultAvatar == hashTag.useDefaultAvatar && cr3.a(this.subtitle, hashTag.subtitle);
        }
        return false;
    }

    public final long getId() {
        return this.id;
    }

    public final int getMediaCount() {
        return this.mediaCount;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final boolean getUseDefaultAvatar() {
        return this.useDefaultAvatar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((this.name.hashCode() * 31) + gq5.a(this.id)) * 31) + this.mediaCount) * 31;
        boolean z = this.useDefaultAvatar;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((hashCode + i) * 31) + this.subtitle.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.name;
        long j = this.id;
        int i = this.mediaCount;
        boolean z = this.useDefaultAvatar;
        String str2 = this.subtitle;
        return "HashTag(name=" + str + ", id=" + j + ", mediaCount=" + i + ", useDefaultAvatar=" + z + ", subtitle=" + str2 + ")";
    }
}
