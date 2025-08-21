package com.snaptube.premium.lyric;

import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import o.gq5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/snaptube/premium/lyric/Album;", "", "action", "", "albumName", "coverUrl", "id", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getAction", "()Ljava/lang/String;", "setAction", "(Ljava/lang/String;)V", "getAlbumName", "setAlbumName", "getCoverUrl", "setCoverUrl", "getId", "()J", "setId", "(J)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Album {
    @Nullable
    private String action;
    @Nullable
    private String albumName;
    @Nullable
    private String coverUrl;
    private long id;

    public Album(@Nullable String str, @Nullable String str2, @Nullable String str3, long j) {
        this.action = str;
        this.albumName = str2;
        this.coverUrl = str3;
        this.id = j;
    }

    public static /* synthetic */ Album copy$default(Album album, String str, String str2, String str3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = album.action;
        }
        if ((i & 2) != 0) {
            str2 = album.albumName;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = album.coverUrl;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            j = album.id;
        }
        return album.copy(str, str4, str5, j);
    }

    @Nullable
    public final String component1() {
        return this.action;
    }

    @Nullable
    public final String component2() {
        return this.albumName;
    }

    @Nullable
    public final String component3() {
        return this.coverUrl;
    }

    public final long component4() {
        return this.id;
    }

    @NotNull
    public final Album copy(@Nullable String str, @Nullable String str2, @Nullable String str3, long j) {
        return new Album(str, str2, str3, j);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Album) {
            Album album = (Album) obj;
            return cr3.a(this.action, album.action) && cr3.a(this.albumName, album.albumName) && cr3.a(this.coverUrl, album.coverUrl) && this.id == album.id;
        }
        return false;
    }

    @Nullable
    public final String getAction() {
        return this.action;
    }

    @Nullable
    public final String getAlbumName() {
        return this.albumName;
    }

    @Nullable
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final long getId() {
        return this.id;
    }

    public int hashCode() {
        String str = this.action;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.albumName;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.coverUrl;
        return ((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + gq5.a(this.id);
    }

    public final void setAction(@Nullable String str) {
        this.action = str;
    }

    public final void setAlbumName(@Nullable String str) {
        this.albumName = str;
    }

    public final void setCoverUrl(@Nullable String str) {
        this.coverUrl = str;
    }

    public final void setId(long j) {
        this.id = j;
    }

    @NotNull
    public String toString() {
        String str = this.action;
        String str2 = this.albumName;
        String str3 = this.coverUrl;
        long j = this.id;
        return "Album(action=" + str + ", albumName=" + str2 + ", coverUrl=" + str3 + ", id=" + j + ")";
    }
}
