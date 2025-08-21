package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/Video;", "", "thumbnailImage", "Lcom/snaptube/search/api/facebook/pojo/response/ThumbnailImage;", "url", "", "(Lcom/snaptube/search/api/facebook/pojo/response/ThumbnailImage;Ljava/lang/String;)V", "getThumbnailImage", "()Lcom/snaptube/search/api/facebook/pojo/response/ThumbnailImage;", "setThumbnailImage", "(Lcom/snaptube/search/api/facebook/pojo/response/ThumbnailImage;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Video {
    @Nullable
    private ThumbnailImage thumbnailImage;
    @Nullable
    private String url;

    public Video() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ Video copy$default(Video video, ThumbnailImage thumbnailImage, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            thumbnailImage = video.thumbnailImage;
        }
        if ((i & 2) != 0) {
            str = video.url;
        }
        return video.copy(thumbnailImage, str);
    }

    @Nullable
    public final ThumbnailImage component1() {
        return this.thumbnailImage;
    }

    @Nullable
    public final String component2() {
        return this.url;
    }

    @NotNull
    public final Video copy(@Nullable ThumbnailImage thumbnailImage, @Nullable String str) {
        return new Video(thumbnailImage, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Video) {
            Video video = (Video) obj;
            return cr3.a(this.thumbnailImage, video.thumbnailImage) && cr3.a(this.url, video.url);
        }
        return false;
    }

    @Nullable
    public final ThumbnailImage getThumbnailImage() {
        return this.thumbnailImage;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        ThumbnailImage thumbnailImage = this.thumbnailImage;
        int hashCode = (thumbnailImage == null ? 0 : thumbnailImage.hashCode()) * 31;
        String str = this.url;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setThumbnailImage(@Nullable ThumbnailImage thumbnailImage) {
        this.thumbnailImage = thumbnailImage;
    }

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    @NotNull
    public String toString() {
        ThumbnailImage thumbnailImage = this.thumbnailImage;
        String str = this.url;
        return "Video(thumbnailImage=" + thumbnailImage + ", url=" + str + ")";
    }

    public Video(@Nullable ThumbnailImage thumbnailImage, @Nullable String str) {
        this.thumbnailImage = thumbnailImage;
        this.url = str;
    }

    public /* synthetic */ Video(ThumbnailImage thumbnailImage, String str, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : thumbnailImage, (i & 2) != 0 ? null : str);
    }
}
