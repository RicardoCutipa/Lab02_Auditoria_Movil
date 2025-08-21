package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006¢\u0006\u0002\u0010\rJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006HÆ\u0003JQ\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u000bHÖ\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R&\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015¨\u0006-"}, d2 = {"Lcom/wandoujia/feedback/model/Ticket;", "Ljava/io/Serializable;", "Lcom/squareup/wire/internal/Serializable;", "comment", "Lcom/wandoujia/feedback/model/Comment;", "customFields", "", "Lcom/wandoujia/feedback/model/CustomField;", "requester", "Lcom/wandoujia/feedback/model/Requester;", "subject", "", "tags", "(Lcom/wandoujia/feedback/model/Comment;Ljava/util/List;Lcom/wandoujia/feedback/model/Requester;Ljava/lang/String;Ljava/util/List;)V", "getComment", "()Lcom/wandoujia/feedback/model/Comment;", "setComment", "(Lcom/wandoujia/feedback/model/Comment;)V", "getCustomFields", "()Ljava/util/List;", "setCustomFields", "(Ljava/util/List;)V", "getRequester", "()Lcom/wandoujia/feedback/model/Requester;", "setRequester", "(Lcom/wandoujia/feedback/model/Requester;)V", "getSubject", "()Ljava/lang/String;", "setSubject", "(Ljava/lang/String;)V", "getTags", "setTags", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Ticket implements Serializable {
    @Nullable
    private Comment comment;
    @SerializedName("custom_fields")
    @Nullable
    private List<CustomField> customFields;
    @Nullable
    private Requester requester;
    @Nullable
    private String subject;
    @Nullable
    private List<String> tags;

    public Ticket() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ Ticket copy$default(Ticket ticket, Comment comment, List list, Requester requester, String str, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            comment = ticket.comment;
        }
        List<CustomField> list3 = list;
        if ((i & 2) != 0) {
            list3 = ticket.customFields;
        }
        List list4 = list3;
        if ((i & 4) != 0) {
            requester = ticket.requester;
        }
        Requester requester2 = requester;
        if ((i & 8) != 0) {
            str = ticket.subject;
        }
        String str2 = str;
        List<String> list5 = list2;
        if ((i & 16) != 0) {
            list5 = ticket.tags;
        }
        return ticket.copy(comment, list4, requester2, str2, list5);
    }

    @Nullable
    public final Comment component1() {
        return this.comment;
    }

    @Nullable
    public final List<CustomField> component2() {
        return this.customFields;
    }

    @Nullable
    public final Requester component3() {
        return this.requester;
    }

    @Nullable
    public final String component4() {
        return this.subject;
    }

    @Nullable
    public final List<String> component5() {
        return this.tags;
    }

    @NotNull
    public final Ticket copy(@Nullable Comment comment, @Nullable List<CustomField> list, @Nullable Requester requester, @Nullable String str, @Nullable List<String> list2) {
        return new Ticket(comment, list, requester, str, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Ticket) {
            Ticket ticket = (Ticket) obj;
            return cr3.a(this.comment, ticket.comment) && cr3.a(this.customFields, ticket.customFields) && cr3.a(this.requester, ticket.requester) && cr3.a(this.subject, ticket.subject) && cr3.a(this.tags, ticket.tags);
        }
        return false;
    }

    @Nullable
    public final Comment getComment() {
        return this.comment;
    }

    @Nullable
    public final List<CustomField> getCustomFields() {
        return this.customFields;
    }

    @Nullable
    public final Requester getRequester() {
        return this.requester;
    }

    @Nullable
    public final String getSubject() {
        return this.subject;
    }

    @Nullable
    public final List<String> getTags() {
        return this.tags;
    }

    public int hashCode() {
        Comment comment = this.comment;
        int hashCode = (comment == null ? 0 : comment.hashCode()) * 31;
        List<CustomField> list = this.customFields;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        Requester requester = this.requester;
        int hashCode3 = (hashCode2 + (requester == null ? 0 : requester.hashCode())) * 31;
        String str = this.subject;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.tags;
        return hashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setComment(@Nullable Comment comment) {
        this.comment = comment;
    }

    public final void setCustomFields(@Nullable List<CustomField> list) {
        this.customFields = list;
    }

    public final void setRequester(@Nullable Requester requester) {
        this.requester = requester;
    }

    public final void setSubject(@Nullable String str) {
        this.subject = str;
    }

    public final void setTags(@Nullable List<String> list) {
        this.tags = list;
    }

    @NotNull
    public String toString() {
        Comment comment = this.comment;
        List<CustomField> list = this.customFields;
        Requester requester = this.requester;
        String str = this.subject;
        List<String> list2 = this.tags;
        return "Ticket(comment=" + comment + ", customFields=" + list + ", requester=" + requester + ", subject=" + str + ", tags=" + list2 + ")";
    }

    public Ticket(@Nullable Comment comment, @Nullable List<CustomField> list, @Nullable Requester requester, @Nullable String str, @Nullable List<String> list2) {
        this.comment = comment;
        this.customFields = list;
        this.requester = requester;
        this.subject = str;
        this.tags = list2;
    }

    public /* synthetic */ Ticket(Comment comment, List list, Requester requester, String str, List list2, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : comment, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : requester, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : list2);
    }
}
