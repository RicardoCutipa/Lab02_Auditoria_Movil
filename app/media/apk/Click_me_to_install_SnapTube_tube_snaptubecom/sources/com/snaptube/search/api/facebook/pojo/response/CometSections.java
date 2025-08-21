package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000eHÆ\u0003JU\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u000205HÖ\u0001R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR&\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u00066"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/CometSections;", "", "contextLayout", "Lcom/snaptube/search/api/facebook/pojo/response/CometFeedStoryDefaultContextLayoutStrategy;", "content", "Lcom/snaptube/search/api/facebook/pojo/response/CometFeedStoryDefaultContentStrategy;", "actorPhoto", "Lcom/snaptube/search/api/facebook/pojo/response/ActorPhoto;", "metaData", "", "Lcom/snaptube/search/api/facebook/pojo/response/MetaData;", "title", "Lcom/snaptube/search/api/facebook/pojo/response/CometFeedStoryDirectedTitleStrategy;", "feedback", "Lcom/snaptube/search/api/facebook/pojo/response/Feedback;", "(Lcom/snaptube/search/api/facebook/pojo/response/CometFeedStoryDefaultContextLayoutStrategy;Lcom/snaptube/search/api/facebook/pojo/response/CometFeedStoryDefaultContentStrategy;Lcom/snaptube/search/api/facebook/pojo/response/ActorPhoto;Ljava/util/List;Lcom/snaptube/search/api/facebook/pojo/response/CometFeedStoryDirectedTitleStrategy;Lcom/snaptube/search/api/facebook/pojo/response/Feedback;)V", "getActorPhoto", "()Lcom/snaptube/search/api/facebook/pojo/response/ActorPhoto;", "setActorPhoto", "(Lcom/snaptube/search/api/facebook/pojo/response/ActorPhoto;)V", "getContent", "()Lcom/snaptube/search/api/facebook/pojo/response/CometFeedStoryDefaultContentStrategy;", "setContent", "(Lcom/snaptube/search/api/facebook/pojo/response/CometFeedStoryDefaultContentStrategy;)V", "getContextLayout", "()Lcom/snaptube/search/api/facebook/pojo/response/CometFeedStoryDefaultContextLayoutStrategy;", "setContextLayout", "(Lcom/snaptube/search/api/facebook/pojo/response/CometFeedStoryDefaultContextLayoutStrategy;)V", "getFeedback", "()Lcom/snaptube/search/api/facebook/pojo/response/Feedback;", "setFeedback", "(Lcom/snaptube/search/api/facebook/pojo/response/Feedback;)V", "getMetaData", "()Ljava/util/List;", "setMetaData", "(Ljava/util/List;)V", "getTitle", "()Lcom/snaptube/search/api/facebook/pojo/response/CometFeedStoryDirectedTitleStrategy;", "setTitle", "(Lcom/snaptube/search/api/facebook/pojo/response/CometFeedStoryDirectedTitleStrategy;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CometSections {
    @SerializedName("actor_photo")
    @NotNull
    private ActorPhoto actorPhoto;
    @Nullable
    private CometFeedStoryDefaultContentStrategy content;
    @SerializedName("context_layout")
    @Nullable
    private CometFeedStoryDefaultContextLayoutStrategy contextLayout;
    @Nullable
    private Feedback feedback;
    @SerializedName(TtmlNode.TAG_METADATA)
    @Nullable
    private List<MetaData> metaData;
    @Nullable
    private CometFeedStoryDirectedTitleStrategy title;

    public CometSections(@Nullable CometFeedStoryDefaultContextLayoutStrategy cometFeedStoryDefaultContextLayoutStrategy, @Nullable CometFeedStoryDefaultContentStrategy cometFeedStoryDefaultContentStrategy, @NotNull ActorPhoto actorPhoto, @Nullable List<MetaData> list, @Nullable CometFeedStoryDirectedTitleStrategy cometFeedStoryDirectedTitleStrategy, @Nullable Feedback feedback) {
        cr3.f(actorPhoto, "actorPhoto");
        this.contextLayout = cometFeedStoryDefaultContextLayoutStrategy;
        this.content = cometFeedStoryDefaultContentStrategy;
        this.actorPhoto = actorPhoto;
        this.metaData = list;
        this.title = cometFeedStoryDirectedTitleStrategy;
        this.feedback = feedback;
    }

    public static /* synthetic */ CometSections copy$default(CometSections cometSections, CometFeedStoryDefaultContextLayoutStrategy cometFeedStoryDefaultContextLayoutStrategy, CometFeedStoryDefaultContentStrategy cometFeedStoryDefaultContentStrategy, ActorPhoto actorPhoto, List list, CometFeedStoryDirectedTitleStrategy cometFeedStoryDirectedTitleStrategy, Feedback feedback, int i, Object obj) {
        if ((i & 1) != 0) {
            cometFeedStoryDefaultContextLayoutStrategy = cometSections.contextLayout;
        }
        if ((i & 2) != 0) {
            cometFeedStoryDefaultContentStrategy = cometSections.content;
        }
        CometFeedStoryDefaultContentStrategy cometFeedStoryDefaultContentStrategy2 = cometFeedStoryDefaultContentStrategy;
        if ((i & 4) != 0) {
            actorPhoto = cometSections.actorPhoto;
        }
        ActorPhoto actorPhoto2 = actorPhoto;
        List<MetaData> list2 = list;
        if ((i & 8) != 0) {
            list2 = cometSections.metaData;
        }
        List list3 = list2;
        if ((i & 16) != 0) {
            cometFeedStoryDirectedTitleStrategy = cometSections.title;
        }
        CometFeedStoryDirectedTitleStrategy cometFeedStoryDirectedTitleStrategy2 = cometFeedStoryDirectedTitleStrategy;
        if ((i & 32) != 0) {
            feedback = cometSections.feedback;
        }
        return cometSections.copy(cometFeedStoryDefaultContextLayoutStrategy, cometFeedStoryDefaultContentStrategy2, actorPhoto2, list3, cometFeedStoryDirectedTitleStrategy2, feedback);
    }

    @Nullable
    public final CometFeedStoryDefaultContextLayoutStrategy component1() {
        return this.contextLayout;
    }

    @Nullable
    public final CometFeedStoryDefaultContentStrategy component2() {
        return this.content;
    }

    @NotNull
    public final ActorPhoto component3() {
        return this.actorPhoto;
    }

    @Nullable
    public final List<MetaData> component4() {
        return this.metaData;
    }

    @Nullable
    public final CometFeedStoryDirectedTitleStrategy component5() {
        return this.title;
    }

    @Nullable
    public final Feedback component6() {
        return this.feedback;
    }

    @NotNull
    public final CometSections copy(@Nullable CometFeedStoryDefaultContextLayoutStrategy cometFeedStoryDefaultContextLayoutStrategy, @Nullable CometFeedStoryDefaultContentStrategy cometFeedStoryDefaultContentStrategy, @NotNull ActorPhoto actorPhoto, @Nullable List<MetaData> list, @Nullable CometFeedStoryDirectedTitleStrategy cometFeedStoryDirectedTitleStrategy, @Nullable Feedback feedback) {
        cr3.f(actorPhoto, "actorPhoto");
        return new CometSections(cometFeedStoryDefaultContextLayoutStrategy, cometFeedStoryDefaultContentStrategy, actorPhoto, list, cometFeedStoryDirectedTitleStrategy, feedback);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CometSections) {
            CometSections cometSections = (CometSections) obj;
            return cr3.a(this.contextLayout, cometSections.contextLayout) && cr3.a(this.content, cometSections.content) && cr3.a(this.actorPhoto, cometSections.actorPhoto) && cr3.a(this.metaData, cometSections.metaData) && cr3.a(this.title, cometSections.title) && cr3.a(this.feedback, cometSections.feedback);
        }
        return false;
    }

    @NotNull
    public final ActorPhoto getActorPhoto() {
        return this.actorPhoto;
    }

    @Nullable
    public final CometFeedStoryDefaultContentStrategy getContent() {
        return this.content;
    }

    @Nullable
    public final CometFeedStoryDefaultContextLayoutStrategy getContextLayout() {
        return this.contextLayout;
    }

    @Nullable
    public final Feedback getFeedback() {
        return this.feedback;
    }

    @Nullable
    public final List<MetaData> getMetaData() {
        return this.metaData;
    }

    @Nullable
    public final CometFeedStoryDirectedTitleStrategy getTitle() {
        return this.title;
    }

    public int hashCode() {
        CometFeedStoryDefaultContextLayoutStrategy cometFeedStoryDefaultContextLayoutStrategy = this.contextLayout;
        int hashCode = (cometFeedStoryDefaultContextLayoutStrategy == null ? 0 : cometFeedStoryDefaultContextLayoutStrategy.hashCode()) * 31;
        CometFeedStoryDefaultContentStrategy cometFeedStoryDefaultContentStrategy = this.content;
        int hashCode2 = (((hashCode + (cometFeedStoryDefaultContentStrategy == null ? 0 : cometFeedStoryDefaultContentStrategy.hashCode())) * 31) + this.actorPhoto.hashCode()) * 31;
        List<MetaData> list = this.metaData;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        CometFeedStoryDirectedTitleStrategy cometFeedStoryDirectedTitleStrategy = this.title;
        int hashCode4 = (hashCode3 + (cometFeedStoryDirectedTitleStrategy == null ? 0 : cometFeedStoryDirectedTitleStrategy.hashCode())) * 31;
        Feedback feedback = this.feedback;
        return hashCode4 + (feedback != null ? feedback.hashCode() : 0);
    }

    public final void setActorPhoto(@NotNull ActorPhoto actorPhoto) {
        cr3.f(actorPhoto, "<set-?>");
        this.actorPhoto = actorPhoto;
    }

    public final void setContent(@Nullable CometFeedStoryDefaultContentStrategy cometFeedStoryDefaultContentStrategy) {
        this.content = cometFeedStoryDefaultContentStrategy;
    }

    public final void setContextLayout(@Nullable CometFeedStoryDefaultContextLayoutStrategy cometFeedStoryDefaultContextLayoutStrategy) {
        this.contextLayout = cometFeedStoryDefaultContextLayoutStrategy;
    }

    public final void setFeedback(@Nullable Feedback feedback) {
        this.feedback = feedback;
    }

    public final void setMetaData(@Nullable List<MetaData> list) {
        this.metaData = list;
    }

    public final void setTitle(@Nullable CometFeedStoryDirectedTitleStrategy cometFeedStoryDirectedTitleStrategy) {
        this.title = cometFeedStoryDirectedTitleStrategy;
    }

    @NotNull
    public String toString() {
        CometFeedStoryDefaultContextLayoutStrategy cometFeedStoryDefaultContextLayoutStrategy = this.contextLayout;
        CometFeedStoryDefaultContentStrategy cometFeedStoryDefaultContentStrategy = this.content;
        ActorPhoto actorPhoto = this.actorPhoto;
        List<MetaData> list = this.metaData;
        CometFeedStoryDirectedTitleStrategy cometFeedStoryDirectedTitleStrategy = this.title;
        Feedback feedback = this.feedback;
        return "CometSections(contextLayout=" + cometFeedStoryDefaultContextLayoutStrategy + ", content=" + cometFeedStoryDefaultContentStrategy + ", actorPhoto=" + actorPhoto + ", metaData=" + list + ", title=" + cometFeedStoryDirectedTitleStrategy + ", feedback=" + feedback + ")";
    }

    public /* synthetic */ CometSections(CometFeedStoryDefaultContextLayoutStrategy cometFeedStoryDefaultContextLayoutStrategy, CometFeedStoryDefaultContentStrategy cometFeedStoryDefaultContentStrategy, ActorPhoto actorPhoto, List list, CometFeedStoryDirectedTitleStrategy cometFeedStoryDirectedTitleStrategy, Feedback feedback, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : cometFeedStoryDefaultContextLayoutStrategy, (i & 2) != 0 ? null : cometFeedStoryDefaultContentStrategy, actorPhoto, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : cometFeedStoryDirectedTitleStrategy, feedback);
    }
}
