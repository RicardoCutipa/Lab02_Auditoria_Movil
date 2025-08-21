package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/VideoAttachmentGridRenderer;", "", "video", "Lcom/snaptube/search/api/facebook/pojo/response/Video;", "(Lcom/snaptube/search/api/facebook/pojo/response/Video;)V", "getVideo", "()Lcom/snaptube/search/api/facebook/pojo/response/Video;", "setVideo", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class VideoAttachmentGridRenderer {
    @Nullable
    private Video video;

    public VideoAttachmentGridRenderer() {
        this(null, 1, null);
    }

    public static /* synthetic */ VideoAttachmentGridRenderer copy$default(VideoAttachmentGridRenderer videoAttachmentGridRenderer, Video video, int i, Object obj) {
        if ((i & 1) != 0) {
            video = videoAttachmentGridRenderer.video;
        }
        return videoAttachmentGridRenderer.copy(video);
    }

    @Nullable
    public final Video component1() {
        return this.video;
    }

    @NotNull
    public final VideoAttachmentGridRenderer copy(@Nullable Video video) {
        return new VideoAttachmentGridRenderer(video);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VideoAttachmentGridRenderer) && cr3.a(this.video, ((VideoAttachmentGridRenderer) obj).video);
    }

    @Nullable
    public final Video getVideo() {
        return this.video;
    }

    public int hashCode() {
        Video video = this.video;
        if (video == null) {
            return 0;
        }
        return video.hashCode();
    }

    public final void setVideo(@Nullable Video video) {
        this.video = video;
    }

    @NotNull
    public String toString() {
        Video video = this.video;
        return "VideoAttachmentGridRenderer(video=" + video + ")";
    }

    public VideoAttachmentGridRenderer(@Nullable Video video) {
        this.video = video;
    }

    public /* synthetic */ VideoAttachmentGridRenderer(Video video, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : video);
    }
}
