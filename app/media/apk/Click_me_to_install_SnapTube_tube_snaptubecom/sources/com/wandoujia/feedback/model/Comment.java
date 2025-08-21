package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002Bk\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u000eJ\u0010\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\tHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u0014Jt\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0006HÖ\u0001R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR&\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010\u0012¨\u00064"}, d2 = {"Lcom/wandoujia/feedback/model/Comment;", "Ljava/io/Serializable;", "Lcom/squareup/wire/internal/Serializable;", "authorId", "", "body", "", "role", "uploads", "", "uploadDetail", "Lcom/wandoujia/feedback/model/Attachment;", AdFbPostKey.ATTACHMENTS, "createdAt", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;)V", "getAttachments", "()Ljava/util/List;", "setAttachments", "(Ljava/util/List;)V", "getAuthorId", "()Ljava/lang/Long;", "setAuthorId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getBody", "()Ljava/lang/String;", "setBody", "(Ljava/lang/String;)V", "getCreatedAt", "setCreatedAt", "getRole", "setRole", "getUploadDetail", "setUploadDetail", "getUploads", "setUploads", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;)Lcom/wandoujia/feedback/model/Comment;", "equals", "", "other", "", "hashCode", "", "toString", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Comment implements Serializable {
    @Nullable
    private List<Attachment> attachments;
    @SerializedName("author_id")
    @Nullable
    private Long authorId;
    @Nullable
    private String body;
    @SerializedName(DbParams.KEY_CREATED_AT)
    @Nullable
    private Long createdAt;
    @Nullable
    private String role;
    @SerializedName("upload_detail")
    @Nullable
    private List<Attachment> uploadDetail;
    @Nullable
    private List<String> uploads;

    public Comment() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ Comment copy$default(Comment comment, Long l, String str, String str2, List list, List list2, List list3, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            l = comment.authorId;
        }
        if ((i & 2) != 0) {
            str = comment.body;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = comment.role;
        }
        String str4 = str2;
        List<String> list4 = list;
        if ((i & 8) != 0) {
            list4 = comment.uploads;
        }
        List list5 = list4;
        List<Attachment> list6 = list2;
        if ((i & 16) != 0) {
            list6 = comment.uploadDetail;
        }
        List list7 = list6;
        List<Attachment> list8 = list3;
        if ((i & 32) != 0) {
            list8 = comment.attachments;
        }
        List list9 = list8;
        if ((i & 64) != 0) {
            l2 = comment.createdAt;
        }
        return comment.copy(l, str3, str4, list5, list7, list9, l2);
    }

    @Nullable
    public final Long component1() {
        return this.authorId;
    }

    @Nullable
    public final String component2() {
        return this.body;
    }

    @Nullable
    public final String component3() {
        return this.role;
    }

    @Nullable
    public final List<String> component4() {
        return this.uploads;
    }

    @Nullable
    public final List<Attachment> component5() {
        return this.uploadDetail;
    }

    @Nullable
    public final List<Attachment> component6() {
        return this.attachments;
    }

    @Nullable
    public final Long component7() {
        return this.createdAt;
    }

    @NotNull
    public final Comment copy(@Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable List<String> list, @Nullable List<Attachment> list2, @Nullable List<Attachment> list3, @Nullable Long l2) {
        return new Comment(l, str, str2, list, list2, list3, l2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Comment) {
            Comment comment = (Comment) obj;
            return cr3.a(this.authorId, comment.authorId) && cr3.a(this.body, comment.body) && cr3.a(this.role, comment.role) && cr3.a(this.uploads, comment.uploads) && cr3.a(this.uploadDetail, comment.uploadDetail) && cr3.a(this.attachments, comment.attachments) && cr3.a(this.createdAt, comment.createdAt);
        }
        return false;
    }

    @Nullable
    public final List<Attachment> getAttachments() {
        return this.attachments;
    }

    @Nullable
    public final Long getAuthorId() {
        return this.authorId;
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    @Nullable
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    @Nullable
    public final String getRole() {
        return this.role;
    }

    @Nullable
    public final List<Attachment> getUploadDetail() {
        return this.uploadDetail;
    }

    @Nullable
    public final List<String> getUploads() {
        return this.uploads;
    }

    public int hashCode() {
        Long l = this.authorId;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.body;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.role;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.uploads;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<Attachment> list2 = this.uploadDetail;
        int hashCode5 = (hashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Attachment> list3 = this.attachments;
        int hashCode6 = (hashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Long l2 = this.createdAt;
        return hashCode6 + (l2 != null ? l2.hashCode() : 0);
    }

    public final void setAttachments(@Nullable List<Attachment> list) {
        this.attachments = list;
    }

    public final void setAuthorId(@Nullable Long l) {
        this.authorId = l;
    }

    public final void setBody(@Nullable String str) {
        this.body = str;
    }

    public final void setCreatedAt(@Nullable Long l) {
        this.createdAt = l;
    }

    public final void setRole(@Nullable String str) {
        this.role = str;
    }

    public final void setUploadDetail(@Nullable List<Attachment> list) {
        this.uploadDetail = list;
    }

    public final void setUploads(@Nullable List<String> list) {
        this.uploads = list;
    }

    @NotNull
    public String toString() {
        Long l = this.authorId;
        String str = this.body;
        String str2 = this.role;
        List<String> list = this.uploads;
        List<Attachment> list2 = this.uploadDetail;
        List<Attachment> list3 = this.attachments;
        Long l2 = this.createdAt;
        return "Comment(authorId=" + l + ", body=" + str + ", role=" + str2 + ", uploads=" + list + ", uploadDetail=" + list2 + ", attachments=" + list3 + ", createdAt=" + l2 + ")";
    }

    public Comment(@Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable List<String> list, @Nullable List<Attachment> list2, @Nullable List<Attachment> list3, @Nullable Long l2) {
        this.authorId = l;
        this.body = str;
        this.role = str2;
        this.uploads = list;
        this.uploadDetail = list2;
        this.attachments = list3;
        this.createdAt = l2;
    }

    public /* synthetic */ Comment(Long l, String str, String str2, List list, List list2, List list3, Long l2, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? 0L : l, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : list2, (i & 32) == 0 ? list3 : null, (i & 64) != 0 ? 0L : l2);
    }
}
