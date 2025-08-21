package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wandoujia/feedback/model/FeedbackCreateResponse;", "", "code", "", "message", "", "data", "(ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()I", "getData", "()Ljava/lang/String;", "getMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FeedbackCreateResponse {
    private final int code;
    @Nullable
    private final String data;
    @Nullable
    private final String message;

    public FeedbackCreateResponse(int i, @Nullable String str, @Nullable String str2) {
        this.code = i;
        this.message = str;
        this.data = str2;
    }

    public static /* synthetic */ FeedbackCreateResponse copy$default(FeedbackCreateResponse feedbackCreateResponse, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = feedbackCreateResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = feedbackCreateResponse.message;
        }
        if ((i2 & 4) != 0) {
            str2 = feedbackCreateResponse.data;
        }
        return feedbackCreateResponse.copy(i, str, str2);
    }

    public final int component1() {
        return this.code;
    }

    @Nullable
    public final String component2() {
        return this.message;
    }

    @Nullable
    public final String component3() {
        return this.data;
    }

    @NotNull
    public final FeedbackCreateResponse copy(int i, @Nullable String str, @Nullable String str2) {
        return new FeedbackCreateResponse(i, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedbackCreateResponse) {
            FeedbackCreateResponse feedbackCreateResponse = (FeedbackCreateResponse) obj;
            return this.code == feedbackCreateResponse.code && cr3.a(this.message, feedbackCreateResponse.message) && cr3.a(this.data, feedbackCreateResponse.data);
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final String getData() {
        return this.data;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int i = this.code * 31;
        String str = this.message;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.data;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i = this.code;
        String str = this.message;
        String str2 = this.data;
        return "FeedbackCreateResponse(code=" + i + ", message=" + str + ", data=" + str2 + ")";
    }

    public /* synthetic */ FeedbackCreateResponse(int i, String str, String str2, int i2, nf1 nf1Var) {
        this((i2 & 1) != 0 ? 0 : i, str, str2);
    }
}
