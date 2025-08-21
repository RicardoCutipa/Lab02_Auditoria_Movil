package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/FeedbackContext;", "", "feedbackTargetContext", "Lcom/snaptube/search/api/facebook/pojo/response/FeedbackTargetContext;", "actionsRenderer", "Lcom/snaptube/search/api/facebook/pojo/response/DefaultCometUFISummaryAndActionsRenderer;", "(Lcom/snaptube/search/api/facebook/pojo/response/FeedbackTargetContext;Lcom/snaptube/search/api/facebook/pojo/response/DefaultCometUFISummaryAndActionsRenderer;)V", "getActionsRenderer", "()Lcom/snaptube/search/api/facebook/pojo/response/DefaultCometUFISummaryAndActionsRenderer;", "setActionsRenderer", "(Lcom/snaptube/search/api/facebook/pojo/response/DefaultCometUFISummaryAndActionsRenderer;)V", "getFeedbackTargetContext", "()Lcom/snaptube/search/api/facebook/pojo/response/FeedbackTargetContext;", "setFeedbackTargetContext", "(Lcom/snaptube/search/api/facebook/pojo/response/FeedbackTargetContext;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FeedbackContext {
    @SerializedName("comet_ufi_summary_and_actions_renderer")
    @Nullable
    private DefaultCometUFISummaryAndActionsRenderer actionsRenderer;
    @SerializedName("feedback_target_with_context")
    @Nullable
    private FeedbackTargetContext feedbackTargetContext;

    public FeedbackContext() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ FeedbackContext copy$default(FeedbackContext feedbackContext, FeedbackTargetContext feedbackTargetContext, DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer, int i, Object obj) {
        if ((i & 1) != 0) {
            feedbackTargetContext = feedbackContext.feedbackTargetContext;
        }
        if ((i & 2) != 0) {
            defaultCometUFISummaryAndActionsRenderer = feedbackContext.actionsRenderer;
        }
        return feedbackContext.copy(feedbackTargetContext, defaultCometUFISummaryAndActionsRenderer);
    }

    @Nullable
    public final FeedbackTargetContext component1() {
        return this.feedbackTargetContext;
    }

    @Nullable
    public final DefaultCometUFISummaryAndActionsRenderer component2() {
        return this.actionsRenderer;
    }

    @NotNull
    public final FeedbackContext copy(@Nullable FeedbackTargetContext feedbackTargetContext, @Nullable DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer) {
        return new FeedbackContext(feedbackTargetContext, defaultCometUFISummaryAndActionsRenderer);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedbackContext) {
            FeedbackContext feedbackContext = (FeedbackContext) obj;
            return cr3.a(this.feedbackTargetContext, feedbackContext.feedbackTargetContext) && cr3.a(this.actionsRenderer, feedbackContext.actionsRenderer);
        }
        return false;
    }

    @Nullable
    public final DefaultCometUFISummaryAndActionsRenderer getActionsRenderer() {
        return this.actionsRenderer;
    }

    @Nullable
    public final FeedbackTargetContext getFeedbackTargetContext() {
        return this.feedbackTargetContext;
    }

    public int hashCode() {
        FeedbackTargetContext feedbackTargetContext = this.feedbackTargetContext;
        int hashCode = (feedbackTargetContext == null ? 0 : feedbackTargetContext.hashCode()) * 31;
        DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer = this.actionsRenderer;
        return hashCode + (defaultCometUFISummaryAndActionsRenderer != null ? defaultCometUFISummaryAndActionsRenderer.hashCode() : 0);
    }

    public final void setActionsRenderer(@Nullable DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer) {
        this.actionsRenderer = defaultCometUFISummaryAndActionsRenderer;
    }

    public final void setFeedbackTargetContext(@Nullable FeedbackTargetContext feedbackTargetContext) {
        this.feedbackTargetContext = feedbackTargetContext;
    }

    @NotNull
    public String toString() {
        FeedbackTargetContext feedbackTargetContext = this.feedbackTargetContext;
        DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer = this.actionsRenderer;
        return "FeedbackContext(feedbackTargetContext=" + feedbackTargetContext + ", actionsRenderer=" + defaultCometUFISummaryAndActionsRenderer + ")";
    }

    public FeedbackContext(@Nullable FeedbackTargetContext feedbackTargetContext, @Nullable DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer) {
        this.feedbackTargetContext = feedbackTargetContext;
        this.actionsRenderer = defaultCometUFISummaryAndActionsRenderer;
    }

    public /* synthetic */ FeedbackContext(FeedbackTargetContext feedbackTargetContext, DefaultCometUFISummaryAndActionsRenderer defaultCometUFISummaryAndActionsRenderer, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : feedbackTargetContext, (i & 2) != 0 ? null : defaultCometUFISummaryAndActionsRenderer);
    }
}
