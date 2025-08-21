package com.snaptube.premium.localplay.background;

import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/snaptube/premium/localplay/background/Background;", "", "index", "", "coverUrl", "", "mp4Url", "(ILjava/lang/String;Ljava/lang/String;)V", "getCoverUrl", "()Ljava/lang/String;", "getIndex", "()I", "getMp4Url", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Background {
    @NotNull
    private final String coverUrl;
    private final int index;
    @NotNull
    private final String mp4Url;

    public Background(int i, @NotNull String str, @NotNull String str2) {
        cr3.f(str, "coverUrl");
        cr3.f(str2, "mp4Url");
        this.index = i;
        this.coverUrl = str;
        this.mp4Url = str2;
    }

    public static /* synthetic */ Background copy$default(Background background, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = background.index;
        }
        if ((i2 & 2) != 0) {
            str = background.coverUrl;
        }
        if ((i2 & 4) != 0) {
            str2 = background.mp4Url;
        }
        return background.copy(i, str, str2);
    }

    public final int component1() {
        return this.index;
    }

    @NotNull
    public final String component2() {
        return this.coverUrl;
    }

    @NotNull
    public final String component3() {
        return this.mp4Url;
    }

    @NotNull
    public final Background copy(int i, @NotNull String str, @NotNull String str2) {
        cr3.f(str, "coverUrl");
        cr3.f(str2, "mp4Url");
        return new Background(i, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Background) {
            Background background = (Background) obj;
            return this.index == background.index && cr3.a(this.coverUrl, background.coverUrl) && cr3.a(this.mp4Url, background.mp4Url);
        }
        return false;
    }

    @NotNull
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final int getIndex() {
        return this.index;
    }

    @NotNull
    public final String getMp4Url() {
        return this.mp4Url;
    }

    public int hashCode() {
        return (((this.index * 31) + this.coverUrl.hashCode()) * 31) + this.mp4Url.hashCode();
    }

    @NotNull
    public String toString() {
        int i = this.index;
        String str = this.coverUrl;
        String str2 = this.mp4Url;
        return "Background(index=" + i + ", coverUrl=" + str + ", mp4Url=" + str2 + ")";
    }
}
