package com.snaptube.premium.search.model;

import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/snaptube/premium/search/model/PlaylistInfo;", "Ljava/io/Serializable;", "()V", "author", "", "getAuthor", "()Ljava/lang/String;", "setAuthor", "(Ljava/lang/String;)V", "numVideosText", "getNumVideosText", "setNumVideosText", "title", "getTitle", "setTitle", "videoCount", "", "getVideoCount", "()I", "setVideoCount", "(I)V", "viewCountText", "getViewCountText", "setViewCountText", "search-plugin-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PlaylistInfo implements Serializable {
    @Nullable
    private String author;
    @Nullable
    private String numVideosText;
    @Nullable
    private String title;
    private int videoCount;
    @Nullable
    private String viewCountText;

    @Nullable
    public final String getAuthor() {
        return this.author;
    }

    @Nullable
    public final String getNumVideosText() {
        return this.numVideosText;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final int getVideoCount() {
        return this.videoCount;
    }

    @Nullable
    public final String getViewCountText() {
        return this.viewCountText;
    }

    public final void setAuthor(@Nullable String str) {
        this.author = str;
    }

    public final void setNumVideosText(@Nullable String str) {
        this.numVideosText = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setVideoCount(int i) {
        this.videoCount = i;
    }

    public final void setViewCountText(@Nullable String str) {
        this.viewCountText = str;
    }
}
