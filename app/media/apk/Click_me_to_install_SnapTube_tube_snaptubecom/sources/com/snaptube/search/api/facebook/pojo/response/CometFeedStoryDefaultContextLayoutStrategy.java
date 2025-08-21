package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/CometFeedStoryDefaultContextLayoutStrategy;", "", "typeName", "", "story", "Lcom/snaptube/search/api/facebook/pojo/response/Story;", "(Ljava/lang/String;Lcom/snaptube/search/api/facebook/pojo/response/Story;)V", "getStory", "()Lcom/snaptube/search/api/facebook/pojo/response/Story;", "setStory", "(Lcom/snaptube/search/api/facebook/pojo/response/Story;)V", "getTypeName", "()Ljava/lang/String;", "setTypeName", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CometFeedStoryDefaultContextLayoutStrategy {
    @NotNull
    private Story story;
    @SerializedName("__typename")
    @Nullable
    private String typeName;

    public CometFeedStoryDefaultContextLayoutStrategy(@Nullable String str, @NotNull Story story) {
        cr3.f(story, "story");
        this.typeName = str;
        this.story = story;
    }

    public static /* synthetic */ CometFeedStoryDefaultContextLayoutStrategy copy$default(CometFeedStoryDefaultContextLayoutStrategy cometFeedStoryDefaultContextLayoutStrategy, String str, Story story, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cometFeedStoryDefaultContextLayoutStrategy.typeName;
        }
        if ((i & 2) != 0) {
            story = cometFeedStoryDefaultContextLayoutStrategy.story;
        }
        return cometFeedStoryDefaultContextLayoutStrategy.copy(str, story);
    }

    @Nullable
    public final String component1() {
        return this.typeName;
    }

    @NotNull
    public final Story component2() {
        return this.story;
    }

    @NotNull
    public final CometFeedStoryDefaultContextLayoutStrategy copy(@Nullable String str, @NotNull Story story) {
        cr3.f(story, "story");
        return new CometFeedStoryDefaultContextLayoutStrategy(str, story);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CometFeedStoryDefaultContextLayoutStrategy) {
            CometFeedStoryDefaultContextLayoutStrategy cometFeedStoryDefaultContextLayoutStrategy = (CometFeedStoryDefaultContextLayoutStrategy) obj;
            return cr3.a(this.typeName, cometFeedStoryDefaultContextLayoutStrategy.typeName) && cr3.a(this.story, cometFeedStoryDefaultContextLayoutStrategy.story);
        }
        return false;
    }

    @NotNull
    public final Story getStory() {
        return this.story;
    }

    @Nullable
    public final String getTypeName() {
        return this.typeName;
    }

    public int hashCode() {
        String str = this.typeName;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.story.hashCode();
    }

    public final void setStory(@NotNull Story story) {
        cr3.f(story, "<set-?>");
        this.story = story;
    }

    public final void setTypeName(@Nullable String str) {
        this.typeName = str;
    }

    @NotNull
    public String toString() {
        String str = this.typeName;
        Story story = this.story;
        return "CometFeedStoryDefaultContextLayoutStrategy(typeName=" + str + ", story=" + story + ")";
    }

    public /* synthetic */ CometFeedStoryDefaultContextLayoutStrategy(String str, Story story, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : str, story);
    }
}
