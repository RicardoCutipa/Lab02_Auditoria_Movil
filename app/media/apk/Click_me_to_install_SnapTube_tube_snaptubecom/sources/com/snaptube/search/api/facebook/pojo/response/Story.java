package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0015J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0000HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0099\u0001\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010I\u001a\u00020JHÖ\u0001J\t\u0010K\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\f\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R \u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010-\"\u0004\b5\u0010/R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00101\"\u0004\b7\u00103R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00101\"\u0004\b9\u00103¨\u0006L"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/Story;", "", "postId", "", "typeName", "actors", "", "Lcom/snaptube/search/api/facebook/pojo/response/Profile;", "cometSections", "Lcom/snaptube/search/api/facebook/pojo/response/CometSections;", AdFbPostKey.ATTACHMENTS, "Lcom/snaptube/search/api/facebook/pojo/response/StoryAttachment;", "attachedStory", "feedbackContext", "Lcom/snaptube/search/api/facebook/pojo/response/FeedbackContext;", "message", "Lcom/snaptube/search/api/facebook/pojo/response/TextWithEntities;", "wwwURL", "group", "Lcom/snaptube/search/api/facebook/pojo/response/Group;", "title", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/snaptube/search/api/facebook/pojo/response/CometSections;Ljava/util/List;Lcom/snaptube/search/api/facebook/pojo/response/Story;Lcom/snaptube/search/api/facebook/pojo/response/FeedbackContext;Lcom/snaptube/search/api/facebook/pojo/response/TextWithEntities;Ljava/lang/String;Lcom/snaptube/search/api/facebook/pojo/response/Group;Lcom/snaptube/search/api/facebook/pojo/response/TextWithEntities;)V", "getActors", "()Ljava/util/List;", "setActors", "(Ljava/util/List;)V", "getAttachedStory", "()Lcom/snaptube/search/api/facebook/pojo/response/Story;", "setAttachedStory", "(Lcom/snaptube/search/api/facebook/pojo/response/Story;)V", "getAttachments", "setAttachments", "getCometSections", "()Lcom/snaptube/search/api/facebook/pojo/response/CometSections;", "setCometSections", "(Lcom/snaptube/search/api/facebook/pojo/response/CometSections;)V", "getFeedbackContext", "()Lcom/snaptube/search/api/facebook/pojo/response/FeedbackContext;", "setFeedbackContext", "(Lcom/snaptube/search/api/facebook/pojo/response/FeedbackContext;)V", "getGroup", "()Lcom/snaptube/search/api/facebook/pojo/response/Group;", "setGroup", "(Lcom/snaptube/search/api/facebook/pojo/response/Group;)V", "getMessage", "()Lcom/snaptube/search/api/facebook/pojo/response/TextWithEntities;", "setMessage", "(Lcom/snaptube/search/api/facebook/pojo/response/TextWithEntities;)V", "getPostId", "()Ljava/lang/String;", "setPostId", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getTypeName", "setTypeName", "getWwwURL", "setWwwURL", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Story {
    @Nullable
    private List<Profile> actors;
    @SerializedName("attached_story")
    @Nullable
    private Story attachedStory;
    @Nullable
    private List<StoryAttachment> attachments;
    @SerializedName("comet_sections")
    @Nullable
    private CometSections cometSections;
    @SerializedName("feedback_context")
    @Nullable
    private FeedbackContext feedbackContext;
    @SerializedName("to")
    @Nullable
    private Group group;
    @Nullable
    private TextWithEntities message;
    @SerializedName("post_id")
    @Nullable
    private String postId;
    @Nullable
    private TextWithEntities title;
    @SerializedName("__typename")
    @Nullable
    private String typeName;
    @Nullable
    private String wwwURL;

    public Story() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    @Nullable
    public final String component1() {
        return this.postId;
    }

    @Nullable
    public final Group component10() {
        return this.group;
    }

    @Nullable
    public final TextWithEntities component11() {
        return this.title;
    }

    @Nullable
    public final String component2() {
        return this.typeName;
    }

    @Nullable
    public final List<Profile> component3() {
        return this.actors;
    }

    @Nullable
    public final CometSections component4() {
        return this.cometSections;
    }

    @Nullable
    public final List<StoryAttachment> component5() {
        return this.attachments;
    }

    @Nullable
    public final Story component6() {
        return this.attachedStory;
    }

    @Nullable
    public final FeedbackContext component7() {
        return this.feedbackContext;
    }

    @Nullable
    public final TextWithEntities component8() {
        return this.message;
    }

    @Nullable
    public final String component9() {
        return this.wwwURL;
    }

    @NotNull
    public final Story copy(@Nullable String str, @Nullable String str2, @Nullable List<Profile> list, @Nullable CometSections cometSections, @Nullable List<StoryAttachment> list2, @Nullable Story story, @Nullable FeedbackContext feedbackContext, @Nullable TextWithEntities textWithEntities, @Nullable String str3, @Nullable Group group, @Nullable TextWithEntities textWithEntities2) {
        return new Story(str, str2, list, cometSections, list2, story, feedbackContext, textWithEntities, str3, group, textWithEntities2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Story) {
            Story story = (Story) obj;
            return cr3.a(this.postId, story.postId) && cr3.a(this.typeName, story.typeName) && cr3.a(this.actors, story.actors) && cr3.a(this.cometSections, story.cometSections) && cr3.a(this.attachments, story.attachments) && cr3.a(this.attachedStory, story.attachedStory) && cr3.a(this.feedbackContext, story.feedbackContext) && cr3.a(this.message, story.message) && cr3.a(this.wwwURL, story.wwwURL) && cr3.a(this.group, story.group) && cr3.a(this.title, story.title);
        }
        return false;
    }

    @Nullable
    public final List<Profile> getActors() {
        return this.actors;
    }

    @Nullable
    public final Story getAttachedStory() {
        return this.attachedStory;
    }

    @Nullable
    public final List<StoryAttachment> getAttachments() {
        return this.attachments;
    }

    @Nullable
    public final CometSections getCometSections() {
        return this.cometSections;
    }

    @Nullable
    public final FeedbackContext getFeedbackContext() {
        return this.feedbackContext;
    }

    @Nullable
    public final Group getGroup() {
        return this.group;
    }

    @Nullable
    public final TextWithEntities getMessage() {
        return this.message;
    }

    @Nullable
    public final String getPostId() {
        return this.postId;
    }

    @Nullable
    public final TextWithEntities getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTypeName() {
        return this.typeName;
    }

    @Nullable
    public final String getWwwURL() {
        return this.wwwURL;
    }

    public int hashCode() {
        String str = this.postId;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.typeName;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Profile> list = this.actors;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        CometSections cometSections = this.cometSections;
        int hashCode4 = (hashCode3 + (cometSections == null ? 0 : cometSections.hashCode())) * 31;
        List<StoryAttachment> list2 = this.attachments;
        int hashCode5 = (hashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Story story = this.attachedStory;
        int hashCode6 = (hashCode5 + (story == null ? 0 : story.hashCode())) * 31;
        FeedbackContext feedbackContext = this.feedbackContext;
        int hashCode7 = (hashCode6 + (feedbackContext == null ? 0 : feedbackContext.hashCode())) * 31;
        TextWithEntities textWithEntities = this.message;
        int hashCode8 = (hashCode7 + (textWithEntities == null ? 0 : textWithEntities.hashCode())) * 31;
        String str3 = this.wwwURL;
        int hashCode9 = (hashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Group group = this.group;
        int hashCode10 = (hashCode9 + (group == null ? 0 : group.hashCode())) * 31;
        TextWithEntities textWithEntities2 = this.title;
        return hashCode10 + (textWithEntities2 != null ? textWithEntities2.hashCode() : 0);
    }

    public final void setActors(@Nullable List<Profile> list) {
        this.actors = list;
    }

    public final void setAttachedStory(@Nullable Story story) {
        this.attachedStory = story;
    }

    public final void setAttachments(@Nullable List<StoryAttachment> list) {
        this.attachments = list;
    }

    public final void setCometSections(@Nullable CometSections cometSections) {
        this.cometSections = cometSections;
    }

    public final void setFeedbackContext(@Nullable FeedbackContext feedbackContext) {
        this.feedbackContext = feedbackContext;
    }

    public final void setGroup(@Nullable Group group) {
        this.group = group;
    }

    public final void setMessage(@Nullable TextWithEntities textWithEntities) {
        this.message = textWithEntities;
    }

    public final void setPostId(@Nullable String str) {
        this.postId = str;
    }

    public final void setTitle(@Nullable TextWithEntities textWithEntities) {
        this.title = textWithEntities;
    }

    public final void setTypeName(@Nullable String str) {
        this.typeName = str;
    }

    public final void setWwwURL(@Nullable String str) {
        this.wwwURL = str;
    }

    @NotNull
    public String toString() {
        String str = this.postId;
        String str2 = this.typeName;
        List<Profile> list = this.actors;
        CometSections cometSections = this.cometSections;
        List<StoryAttachment> list2 = this.attachments;
        Story story = this.attachedStory;
        FeedbackContext feedbackContext = this.feedbackContext;
        TextWithEntities textWithEntities = this.message;
        String str3 = this.wwwURL;
        Group group = this.group;
        TextWithEntities textWithEntities2 = this.title;
        return "Story(postId=" + str + ", typeName=" + str2 + ", actors=" + list + ", cometSections=" + cometSections + ", attachments=" + list2 + ", attachedStory=" + story + ", feedbackContext=" + feedbackContext + ", message=" + textWithEntities + ", wwwURL=" + str3 + ", group=" + group + ", title=" + textWithEntities2 + ")";
    }

    public Story(@Nullable String str, @Nullable String str2, @Nullable List<Profile> list, @Nullable CometSections cometSections, @Nullable List<StoryAttachment> list2, @Nullable Story story, @Nullable FeedbackContext feedbackContext, @Nullable TextWithEntities textWithEntities, @Nullable String str3, @Nullable Group group, @Nullable TextWithEntities textWithEntities2) {
        this.postId = str;
        this.typeName = str2;
        this.actors = list;
        this.cometSections = cometSections;
        this.attachments = list2;
        this.attachedStory = story;
        this.feedbackContext = feedbackContext;
        this.message = textWithEntities;
        this.wwwURL = str3;
        this.group = group;
        this.title = textWithEntities2;
    }

    public /* synthetic */ Story(String str, String str2, List list, CometSections cometSections, List list2, Story story, FeedbackContext feedbackContext, TextWithEntities textWithEntities, String str3, Group group, TextWithEntities textWithEntities2, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : cometSections, (i & 16) != 0 ? null : list2, (i & 32) != 0 ? null : story, (i & 64) != 0 ? null : feedbackContext, (i & 128) != 0 ? null : textWithEntities, (i & 256) != 0 ? null : str3, (i & 512) != 0 ? null : group, (i & 1024) == 0 ? textWithEntities2 : null);
    }
}
