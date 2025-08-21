package com.snaptube.taskManager.task.video.pojo;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import kotlin.Metadata;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\u000bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\u000bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\u000bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\u000bR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/snaptube/taskManager/task/video/pojo/VideoLocalMetaInfo;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "mediaReferer", "Ljava/lang/String;", "getMediaReferer", "setMediaReferer", "(Ljava/lang/String;)V", "metaTitle", "getMetaTitle", "setMetaTitle", "metaSinger", "getMetaSinger", "setMetaSinger", "metaAlbum", "getMetaAlbum", "setMetaAlbum", "metaCover", "getMetaCover", "setMetaCover", "coverUrl", "getCoverUrl", "setCoverUrl", "", "isMusicVideo", "Z", "()Z", "setMusicVideo", "(Z)V", "Companion", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class VideoLocalMetaInfo {
    @NotNull
    public static final a Companion = new a(null);
    @SerializedName(IntentUtil.COVER_URL)
    @Nullable
    private String coverUrl;
    @SerializedName("is_music_video")
    private boolean isMusicVideo;
    @SerializedName("media_referer")
    @Nullable
    private String mediaReferer;
    @SerializedName("meta_album")
    @Nullable
    private String metaAlbum;
    @SerializedName("meta_cover")
    @Nullable
    private String metaCover;
    @SerializedName("meta_singer")
    @Nullable
    private String metaSinger;
    @SerializedName("meta_title")
    @Nullable
    private String metaTitle;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Nullable
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @Nullable
    public final String getMediaReferer() {
        return this.mediaReferer;
    }

    @Nullable
    public final String getMetaAlbum() {
        return this.metaAlbum;
    }

    @Nullable
    public final String getMetaCover() {
        return this.metaCover;
    }

    @Nullable
    public final String getMetaSinger() {
        return this.metaSinger;
    }

    @Nullable
    public final String getMetaTitle() {
        return this.metaTitle;
    }

    public final boolean isMusicVideo() {
        return this.isMusicVideo;
    }

    public final void setCoverUrl(@Nullable String str) {
        this.coverUrl = str;
    }

    public final void setMediaReferer(@Nullable String str) {
        this.mediaReferer = str;
    }

    public final void setMetaAlbum(@Nullable String str) {
        this.metaAlbum = str;
    }

    public final void setMetaCover(@Nullable String str) {
        this.metaCover = str;
    }

    public final void setMetaSinger(@Nullable String str) {
        this.metaSinger = str;
    }

    public final void setMetaTitle(@Nullable String str) {
        this.metaTitle = str;
    }

    public final void setMusicVideo(boolean z) {
        this.isMusicVideo = z;
    }

    @NotNull
    public String toString() {
        String str = this.mediaReferer;
        String str2 = this.metaTitle;
        String str3 = this.metaSinger;
        String str4 = this.metaAlbum;
        String str5 = this.metaCover;
        String str6 = this.coverUrl;
        boolean z = this.isMusicVideo;
        return "VideoLocalMetaInfo(media_referer=" + str + ", meta_title=" + str2 + ", meta_singer=" + str3 + ", meta_album=" + str4 + ", meta_cover=" + str5 + ", cover_url=" + str6 + ", is_music_video=" + z + ")";
    }
}
