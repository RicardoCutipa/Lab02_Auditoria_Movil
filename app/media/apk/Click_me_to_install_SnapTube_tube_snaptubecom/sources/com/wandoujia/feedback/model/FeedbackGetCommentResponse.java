package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import com.snaptube.ad.guardian.GuardianManager;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B!\u0012\u0010\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\fJ.\u0010\u0010\u001a\u00020\u00002\u0012\b\u0002\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001b\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/wandoujia/feedback/model/FeedbackGetCommentResponse;", "Ljava/io/Serializable;", "Lcom/squareup/wire/internal/Serializable;", "comments", "", "Lcom/wandoujia/feedback/model/Comment;", GuardianManager.COUNT, "", "(Ljava/util/List;Ljava/lang/Long;)V", "getComments", "()Ljava/util/List;", "getCount", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/util/List;Ljava/lang/Long;)Lcom/wandoujia/feedback/model/FeedbackGetCommentResponse;", "equals", "", "other", "", "hashCode", "", "toString", "", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FeedbackGetCommentResponse implements Serializable {
    @Nullable
    private final List<Comment> comments;
    @Nullable
    private final Long count;

    public FeedbackGetCommentResponse(@Nullable List<Comment> list, @Nullable Long l) {
        this.comments = list;
        this.count = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackGetCommentResponse copy$default(FeedbackGetCommentResponse feedbackGetCommentResponse, List list, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            list = feedbackGetCommentResponse.comments;
        }
        if ((i & 2) != 0) {
            l = feedbackGetCommentResponse.count;
        }
        return feedbackGetCommentResponse.copy(list, l);
    }

    @Nullable
    public final List<Comment> component1() {
        return this.comments;
    }

    @Nullable
    public final Long component2() {
        return this.count;
    }

    @NotNull
    public final FeedbackGetCommentResponse copy(@Nullable List<Comment> list, @Nullable Long l) {
        return new FeedbackGetCommentResponse(list, l);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedbackGetCommentResponse) {
            FeedbackGetCommentResponse feedbackGetCommentResponse = (FeedbackGetCommentResponse) obj;
            return cr3.a(this.comments, feedbackGetCommentResponse.comments) && cr3.a(this.count, feedbackGetCommentResponse.count);
        }
        return false;
    }

    @Nullable
    public final List<Comment> getComments() {
        return this.comments;
    }

    @Nullable
    public final Long getCount() {
        return this.count;
    }

    public int hashCode() {
        List<Comment> list = this.comments;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.count;
        return hashCode + (l != null ? l.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        List<Comment> list = this.comments;
        Long l = this.count;
        return "FeedbackGetCommentResponse(comments=" + list + ", count=" + l + ")";
    }
}
