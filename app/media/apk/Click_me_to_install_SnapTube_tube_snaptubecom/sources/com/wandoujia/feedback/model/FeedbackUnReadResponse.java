package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u001cB#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/wandoujia/feedback/model/FeedbackUnReadResponse;", "Ljava/io/Serializable;", "Lcom/squareup/wire/internal/Serializable;", "code", "", "message", "", "data", "Lcom/wandoujia/feedback/model/FeedbackUnReadResponse$Data;", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/wandoujia/feedback/model/FeedbackUnReadResponse$Data;)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getData", "()Lcom/wandoujia/feedback/model/FeedbackUnReadResponse$Data;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/wandoujia/feedback/model/FeedbackUnReadResponse$Data;)Lcom/wandoujia/feedback/model/FeedbackUnReadResponse;", "equals", "", "other", "", "hashCode", "toString", "Data", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FeedbackUnReadResponse implements Serializable {
    @Nullable
    private final Integer code;
    @Nullable
    private final Data data;
    @Nullable
    private final String message;

    @Keep
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014Jb\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\tHÖ\u0001J\t\u0010(\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0018\u0010\u000fR\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0019\u0010\u0014¨\u0006)"}, d2 = {"Lcom/wandoujia/feedback/model/FeedbackUnReadResponse$Data;", "Ljava/io/Serializable;", "Lcom/squareup/wire/internal/Serializable;", "ticketId", "", "body", "", "email", "unReadCount", "", "authorID", "createdAt", "commentId", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "getAuthorID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getBody", "()Ljava/lang/String;", "getCommentId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCreatedAt", "getEmail", "getTicketId", "getUnReadCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/wandoujia/feedback/model/FeedbackUnReadResponse$Data;", "equals", "", "other", "", "hashCode", "toString", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Data implements Serializable {
        @SerializedName("author_id")
        @Nullable
        private final Long authorID;
        @Nullable
        private final String body;
        @SerializedName("comment_id")
        @Nullable
        private final Integer commentId;
        @SerializedName(DbParams.KEY_CREATED_AT)
        @Nullable
        private final Long createdAt;
        @Nullable
        private final String email;
        @SerializedName("ticket_id")
        @Nullable
        private final Long ticketId;
        @SerializedName("unread_count")
        @Nullable
        private final Integer unReadCount;

        public Data(@Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Long l2, @Nullable Long l3, @Nullable Integer num2) {
            this.ticketId = l;
            this.body = str;
            this.email = str2;
            this.unReadCount = num;
            this.authorID = l2;
            this.createdAt = l3;
            this.commentId = num2;
        }

        public static /* synthetic */ Data copy$default(Data data, Long l, String str, String str2, Integer num, Long l2, Long l3, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                l = data.ticketId;
            }
            if ((i & 2) != 0) {
                str = data.body;
            }
            String str3 = str;
            if ((i & 4) != 0) {
                str2 = data.email;
            }
            String str4 = str2;
            if ((i & 8) != 0) {
                num = data.unReadCount;
            }
            Integer num3 = num;
            if ((i & 16) != 0) {
                l2 = data.authorID;
            }
            Long l4 = l2;
            if ((i & 32) != 0) {
                l3 = data.createdAt;
            }
            Long l5 = l3;
            if ((i & 64) != 0) {
                num2 = data.commentId;
            }
            return data.copy(l, str3, str4, num3, l4, l5, num2);
        }

        @Nullable
        public final Long component1() {
            return this.ticketId;
        }

        @Nullable
        public final String component2() {
            return this.body;
        }

        @Nullable
        public final String component3() {
            return this.email;
        }

        @Nullable
        public final Integer component4() {
            return this.unReadCount;
        }

        @Nullable
        public final Long component5() {
            return this.authorID;
        }

        @Nullable
        public final Long component6() {
            return this.createdAt;
        }

        @Nullable
        public final Integer component7() {
            return this.commentId;
        }

        @NotNull
        public final Data copy(@Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Long l2, @Nullable Long l3, @Nullable Integer num2) {
            return new Data(l, str, str2, num, l2, l3, num2);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Data) {
                Data data = (Data) obj;
                return cr3.a(this.ticketId, data.ticketId) && cr3.a(this.body, data.body) && cr3.a(this.email, data.email) && cr3.a(this.unReadCount, data.unReadCount) && cr3.a(this.authorID, data.authorID) && cr3.a(this.createdAt, data.createdAt) && cr3.a(this.commentId, data.commentId);
            }
            return false;
        }

        @Nullable
        public final Long getAuthorID() {
            return this.authorID;
        }

        @Nullable
        public final String getBody() {
            return this.body;
        }

        @Nullable
        public final Integer getCommentId() {
            return this.commentId;
        }

        @Nullable
        public final Long getCreatedAt() {
            return this.createdAt;
        }

        @Nullable
        public final String getEmail() {
            return this.email;
        }

        @Nullable
        public final Long getTicketId() {
            return this.ticketId;
        }

        @Nullable
        public final Integer getUnReadCount() {
            return this.unReadCount;
        }

        public int hashCode() {
            Long l = this.ticketId;
            int hashCode = (l == null ? 0 : l.hashCode()) * 31;
            String str = this.body;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.email;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.unReadCount;
            int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Long l2 = this.authorID;
            int hashCode5 = (hashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Long l3 = this.createdAt;
            int hashCode6 = (hashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
            Integer num2 = this.commentId;
            return hashCode6 + (num2 != null ? num2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            Long l = this.ticketId;
            String str = this.body;
            String str2 = this.email;
            Integer num = this.unReadCount;
            Long l2 = this.authorID;
            Long l3 = this.createdAt;
            Integer num2 = this.commentId;
            return "Data(ticketId=" + l + ", body=" + str + ", email=" + str2 + ", unReadCount=" + num + ", authorID=" + l2 + ", createdAt=" + l3 + ", commentId=" + num2 + ")";
        }
    }

    public FeedbackUnReadResponse(@Nullable Integer num, @Nullable String str, @Nullable Data data) {
        this.code = num;
        this.message = str;
        this.data = data;
    }

    public static /* synthetic */ FeedbackUnReadResponse copy$default(FeedbackUnReadResponse feedbackUnReadResponse, Integer num, String str, Data data, int i, Object obj) {
        if ((i & 1) != 0) {
            num = feedbackUnReadResponse.code;
        }
        if ((i & 2) != 0) {
            str = feedbackUnReadResponse.message;
        }
        if ((i & 4) != 0) {
            data = feedbackUnReadResponse.data;
        }
        return feedbackUnReadResponse.copy(num, str, data);
    }

    @Nullable
    public final Integer component1() {
        return this.code;
    }

    @Nullable
    public final String component2() {
        return this.message;
    }

    @Nullable
    public final Data component3() {
        return this.data;
    }

    @NotNull
    public final FeedbackUnReadResponse copy(@Nullable Integer num, @Nullable String str, @Nullable Data data) {
        return new FeedbackUnReadResponse(num, str, data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedbackUnReadResponse) {
            FeedbackUnReadResponse feedbackUnReadResponse = (FeedbackUnReadResponse) obj;
            return cr3.a(this.code, feedbackUnReadResponse.code) && cr3.a(this.message, feedbackUnReadResponse.message) && cr3.a(this.data, feedbackUnReadResponse.data);
        }
        return false;
    }

    @Nullable
    public final Integer getCode() {
        return this.code;
    }

    @Nullable
    public final Data getData() {
        return this.data;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        Integer num = this.code;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.message;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Data data = this.data;
        return hashCode2 + (data != null ? data.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Integer num = this.code;
        String str = this.message;
        Data data = this.data;
        return "FeedbackUnReadResponse(code=" + num + ", message=" + str + ", data=" + data + ")";
    }
}
