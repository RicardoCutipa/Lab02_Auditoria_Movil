package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ad.guardian.GuardianManager;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import net.pubnative.library.request.PubnativeAsset;
import o.cr3;
import o.gq5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u001aB!\u0012\u0010\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\nJ.\u0010\u0010\u001a\u00020\u00002\u0012\b\u0002\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/wandoujia/feedback/model/FeedbackSearchResponse;", "Ljava/io/Serializable;", "Lcom/squareup/wire/internal/Serializable;", "results", "", "Lcom/wandoujia/feedback/model/FeedbackSearchResponse$Result;", GuardianManager.COUNT, "", "(Ljava/util/List;Ljava/lang/Long;)V", "getCount", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getResults", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/util/List;Ljava/lang/Long;)Lcom/wandoujia/feedback/model/FeedbackSearchResponse;", "equals", "", "other", "", "hashCode", "", "toString", "", "Result", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FeedbackSearchResponse implements Serializable {
    @Nullable
    private final Long count;
    @Nullable
    private final List<Result> results;

    @Keep
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002BY\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0004HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0013\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rHÆ\u0003Jr\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0012\b\u0002\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R \u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019¨\u0006."}, d2 = {"Lcom/wandoujia/feedback/model/FeedbackSearchResponse$Result;", "Ljava/io/Serializable;", "Lcom/squareup/wire/internal/Serializable;", "id", "", "subject", "", PubnativeAsset.DESCRIPTION, "zid", "authorID", "updatedAt", "createdAt", "customFields", "", "Lcom/wandoujia/feedback/model/CustomField;", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;)V", "getAuthorID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCreatedAt", "getCustomFields", "()Ljava/util/List;", "getDescription", "()Ljava/lang/String;", "getId", "()J", "getSubject", "getUpdatedAt", "getZid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;)Lcom/wandoujia/feedback/model/FeedbackSearchResponse$Result;", "equals", "", "other", "", "hashCode", "", "toString", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Result implements Serializable {
        @SerializedName("author_id")
        @Nullable
        private final Long authorID;
        @SerializedName(DbParams.KEY_CREATED_AT)
        @Nullable
        private final Long createdAt;
        @SerializedName("custom_fields")
        @Nullable
        private final List<CustomField> customFields;
        @Nullable
        private final String description;
        private final long id;
        @Nullable
        private final String subject;
        @SerializedName("updated_at")
        @Nullable
        private final Long updatedAt;
        private final long zid;

        public Result(long j, @Nullable String str, @Nullable String str2, long j2, @Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable List<CustomField> list) {
            this.id = j;
            this.subject = str;
            this.description = str2;
            this.zid = j2;
            this.authorID = l;
            this.updatedAt = l2;
            this.createdAt = l3;
            this.customFields = list;
        }

        public final long component1() {
            return this.id;
        }

        @Nullable
        public final String component2() {
            return this.subject;
        }

        @Nullable
        public final String component3() {
            return this.description;
        }

        public final long component4() {
            return this.zid;
        }

        @Nullable
        public final Long component5() {
            return this.authorID;
        }

        @Nullable
        public final Long component6() {
            return this.updatedAt;
        }

        @Nullable
        public final Long component7() {
            return this.createdAt;
        }

        @Nullable
        public final List<CustomField> component8() {
            return this.customFields;
        }

        @NotNull
        public final Result copy(long j, @Nullable String str, @Nullable String str2, long j2, @Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable List<CustomField> list) {
            return new Result(j, str, str2, j2, l, l2, l3, list);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Result) {
                Result result = (Result) obj;
                return this.id == result.id && cr3.a(this.subject, result.subject) && cr3.a(this.description, result.description) && this.zid == result.zid && cr3.a(this.authorID, result.authorID) && cr3.a(this.updatedAt, result.updatedAt) && cr3.a(this.createdAt, result.createdAt) && cr3.a(this.customFields, result.customFields);
            }
            return false;
        }

        @Nullable
        public final Long getAuthorID() {
            return this.authorID;
        }

        @Nullable
        public final Long getCreatedAt() {
            return this.createdAt;
        }

        @Nullable
        public final List<CustomField> getCustomFields() {
            return this.customFields;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        public final long getId() {
            return this.id;
        }

        @Nullable
        public final String getSubject() {
            return this.subject;
        }

        @Nullable
        public final Long getUpdatedAt() {
            return this.updatedAt;
        }

        public final long getZid() {
            return this.zid;
        }

        public int hashCode() {
            int a = gq5.a(this.id) * 31;
            String str = this.subject;
            int hashCode = (a + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.description;
            int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + gq5.a(this.zid)) * 31;
            Long l = this.authorID;
            int hashCode3 = (hashCode2 + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.updatedAt;
            int hashCode4 = (hashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Long l3 = this.createdAt;
            int hashCode5 = (hashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
            List<CustomField> list = this.customFields;
            return hashCode5 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            long j = this.id;
            String str = this.subject;
            String str2 = this.description;
            long j2 = this.zid;
            Long l = this.authorID;
            Long l2 = this.updatedAt;
            Long l3 = this.createdAt;
            List<CustomField> list = this.customFields;
            return "Result(id=" + j + ", subject=" + str + ", description=" + str2 + ", zid=" + j2 + ", authorID=" + l + ", updatedAt=" + l2 + ", createdAt=" + l3 + ", customFields=" + list + ")";
        }
    }

    public FeedbackSearchResponse(@Nullable List<Result> list, @Nullable Long l) {
        this.results = list;
        this.count = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackSearchResponse copy$default(FeedbackSearchResponse feedbackSearchResponse, List list, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            list = feedbackSearchResponse.results;
        }
        if ((i & 2) != 0) {
            l = feedbackSearchResponse.count;
        }
        return feedbackSearchResponse.copy(list, l);
    }

    @Nullable
    public final List<Result> component1() {
        return this.results;
    }

    @Nullable
    public final Long component2() {
        return this.count;
    }

    @NotNull
    public final FeedbackSearchResponse copy(@Nullable List<Result> list, @Nullable Long l) {
        return new FeedbackSearchResponse(list, l);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedbackSearchResponse) {
            FeedbackSearchResponse feedbackSearchResponse = (FeedbackSearchResponse) obj;
            return cr3.a(this.results, feedbackSearchResponse.results) && cr3.a(this.count, feedbackSearchResponse.count);
        }
        return false;
    }

    @Nullable
    public final Long getCount() {
        return this.count;
    }

    @Nullable
    public final List<Result> getResults() {
        return this.results;
    }

    public int hashCode() {
        List<Result> list = this.results;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.count;
        return hashCode + (l != null ? l.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        List<Result> list = this.results;
        Long l = this.count;
        return "FeedbackSearchResponse(results=" + list + ", count=" + l + ")";
    }
}
