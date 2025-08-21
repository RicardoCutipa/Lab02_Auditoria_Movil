package com.wandoujia.em.common.protomodel;

import com.snaptube.exoplayer.impl.VideoDetailInfo;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010&\u001a\u00020'H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR\u001a\u0010\u001d\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR\u001a\u0010 \u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u0004¨\u0006("}, d2 = {"Lcom/wandoujia/em/common/protomodel/VideoCardData;", "Lcom/wandoujia/em/common/protomodel/CardData;", "videoInfo", "Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;)V", "cumulativeDuration", "", "getCumulativeDuration", "()J", "setCumulativeDuration", "(J)V", "hasPlayed", "", "getHasPlayed", "()Z", "setHasPlayed", "(Z)V", "hasTitle", "getHasTitle", "setHasTitle", "key", "", "getKey", "()I", "setKey", "(I)V", "lastSoughtPosition", "getLastSoughtPosition", "setLastSoughtPosition", "playableItemId", "getPlayableItemId", "setPlayableItemId", "prePlayPosition", "getPrePlayPosition", "setPrePlayPosition", "getVideoInfo", "()Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "setVideoInfo", "toString", "", "mixed_list_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public class VideoCardData extends CardData {
    private long cumulativeDuration;
    private boolean hasPlayed;
    private boolean hasTitle;
    private int key;
    private long lastSoughtPosition;
    private long playableItemId;
    private long prePlayPosition;
    @NotNull
    private VideoDetailInfo videoInfo;

    public VideoCardData(@NotNull VideoDetailInfo videoDetailInfo) {
        cr3.f(videoDetailInfo, "videoInfo");
        this.videoInfo = videoDetailInfo;
        this.hasTitle = true;
    }

    public final long getCumulativeDuration() {
        return this.cumulativeDuration;
    }

    public final boolean getHasPlayed() {
        return this.hasPlayed;
    }

    public final boolean getHasTitle() {
        return this.hasTitle;
    }

    public final int getKey() {
        return this.key;
    }

    public final long getLastSoughtPosition() {
        return this.lastSoughtPosition;
    }

    public final long getPlayableItemId() {
        return this.playableItemId;
    }

    public final long getPrePlayPosition() {
        return this.prePlayPosition;
    }

    @NotNull
    public final VideoDetailInfo getVideoInfo() {
        return this.videoInfo;
    }

    public final void setCumulativeDuration(long j) {
        this.cumulativeDuration = j;
    }

    public final void setHasPlayed(boolean z) {
        this.hasPlayed = z;
    }

    public final void setHasTitle(boolean z) {
        this.hasTitle = z;
    }

    public final void setKey(int i) {
        this.key = i;
    }

    public final void setLastSoughtPosition(long j) {
        this.lastSoughtPosition = j;
    }

    public final void setPlayableItemId(long j) {
        this.playableItemId = j;
    }

    public final void setPrePlayPosition(long j) {
        this.prePlayPosition = j;
    }

    public final void setVideoInfo(@NotNull VideoDetailInfo videoDetailInfo) {
        cr3.f(videoDetailInfo, "<set-?>");
        this.videoInfo = videoDetailInfo;
    }

    @NotNull
    public String toString() {
        VideoDetailInfo videoDetailInfo = this.videoInfo;
        return "VideoCardData{videoInfo='" + videoDetailInfo + "'}";
    }
}
