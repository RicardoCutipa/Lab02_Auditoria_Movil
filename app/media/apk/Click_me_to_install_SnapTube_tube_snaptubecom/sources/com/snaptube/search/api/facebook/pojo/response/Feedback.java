package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/Feedback;", "", "cometUFISummaryAndActionsRenderer", "Lcom/snaptube/search/api/facebook/pojo/response/DefaultCometUFISummaryAndActionsRenderer;", "reactionCount", "", "shareCount", "story", "Lcom/snaptube/search/api/facebook/pojo/response/Story;", "(Lcom/snaptube/search/api/facebook/pojo/response/DefaultCometUFISummaryAndActionsRenderer;Ljava/lang/String;Ljava/lang/String;Lcom/snaptube/search/api/facebook/pojo/response/Story;)V", "getCometUFISummaryAndActionsRenderer", "()Lcom/snaptube/search/api/facebook/pojo/response/DefaultCometUFISummaryAndActionsRenderer;", "setCometUFISummaryAndActionsRenderer", "(Lcom/snaptube/search/api/facebook/pojo/response/DefaultCometUFISummaryAndActionsRenderer;)V", "getReactionCount", "()Ljava/lang/String;", "setReactionCount", "(Ljava/lang/String;)V", "getShareCount", "setShareCount", "getStory", "()Lcom/snaptube/search/api/facebook/pojo/response/Story;", "setStory", "(Lcom/snaptube/search/api/facebook/pojo/response/Story;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Feedback {
    @SerializedName("comet_ufi_summary_and_actions_renderer")
    @Nullable
    private DefaultCometUFISummaryAndActionsRenderer cometUFISummaryAndActionsRenderer;
    @SerializedName("i18n_reaction_count")
    @Nullable
    private String reactionCount;
    @SerializedName("i18n_share_count")
    @Nullable
    private String shareCount;
    @Nullable
    private Story story;

    public Feedback() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ Feedback copy$default(Feedback feedback, DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer, String str, String str2, Story story, int i, Object obj) {
        if ((i & 1) != 0) {
            defaultCometUFISummaryAndActionsRenderer = feedback.cometUFISummaryAndActionsRenderer;
        }
        if ((i & 2) != 0) {
            str = feedback.reactionCount;
        }
        if ((i & 4) != 0) {
            str2 = feedback.shareCount;
        }
        if ((i & 8) != 0) {
            story = feedback.story;
        }
        return feedback.copy(defaultCometUFISummaryAndActionsRenderer, str, str2, story);
    }

    @Nullable
    public final DefaultCometUFISummaryAndActionsRenderer component1() {
        return this.cometUFISummaryAndActionsRenderer;
    }

    @Nullable
    public final String component2() {
        return this.reactionCount;
    }

    @Nullable
    public final String component3() {
        return this.shareCount;
    }

    @Nullable
    public final Story component4() {
        return this.story;
    }

    @NotNull
    public final Feedback copy(@Nullable DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer, @Nullable String str, @Nullable String str2, @Nullable Story story) {
        return new Feedback(defaultCometUFISummaryAndActionsRenderer, str, str2, story);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Feedback) {
            Feedback feedback = (Feedback) obj;
            return cr3.a(this.cometUFISummaryAndActionsRenderer, feedback.cometUFISummaryAndActionsRenderer) && cr3.a(this.reactionCount, feedback.reactionCount) && cr3.a(this.shareCount, feedback.shareCount) && cr3.a(this.story, feedback.story);
        }
        return false;
    }

    @Nullable
    public final DefaultCometUFISummaryAndActionsRenderer getCometUFISummaryAndActionsRenderer() {
        return this.cometUFISummaryAndActionsRenderer;
    }

    @Nullable
    public final String getReactionCount() {
        return this.reactionCount;
    }

    @Nullable
    public final String getShareCount() {
        return this.shareCount;
    }

    @Nullable
    public final Story getStory() {
        return this.story;
    }

    public int hashCode() {
        DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer = this.cometUFISummaryAndActionsRenderer;
        int hashCode = (defaultCometUFISummaryAndActionsRenderer == null ? 0 : defaultCometUFISummaryAndActionsRenderer.hashCode()) * 31;
        String str = this.reactionCount;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shareCount;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Story story = this.story;
        return hashCode3 + (story != null ? story.hashCode() : 0);
    }

    public final void setCometUFISummaryAndActionsRenderer(@Nullable DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer) {
        this.cometUFISummaryAndActionsRenderer = defaultCometUFISummaryAndActionsRenderer;
    }

    public final void setReactionCount(@Nullable String str) {
        this.reactionCount = str;
    }

    public final void setShareCount(@Nullable String str) {
        this.shareCount = str;
    }

    public final void setStory(@Nullable Story story) {
        this.story = story;
    }

    @NotNull
    public String toString() {
        DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer = this.cometUFISummaryAndActionsRenderer;
        String str = this.reactionCount;
        String str2 = this.shareCount;
        Story story = this.story;
        return "Feedback(cometUFISummaryAndActionsRenderer=" + defaultCometUFISummaryAndActionsRenderer + ", reactionCount=" + str + ", shareCount=" + str2 + ", story=" + story + ")";
    }

    public Feedback(@Nullable DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer, @Nullable String str, @Nullable String str2, @Nullable Story story) {
        this.cometUFISummaryAndActionsRenderer = defaultCometUFISummaryAndActionsRenderer;
        this.reactionCount = str;
        this.shareCount = str2;
        this.story = story;
    }

    public /* synthetic */ Feedback(DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer, String str, String str2, Story story, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : defaultCometUFISummaryAndActionsRenderer, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : story);
    }
}
