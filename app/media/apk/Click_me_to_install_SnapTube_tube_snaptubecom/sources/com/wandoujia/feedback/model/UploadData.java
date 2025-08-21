package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/wandoujia/feedback/model/UploadData;", "Ljava/io/Serializable;", BidResponsed.KEY_TOKEN, "", "attachment", "Lcom/wandoujia/feedback/model/Attachment;", AdFbPostKey.ATTACHMENTS, "", "(Ljava/lang/String;Lcom/wandoujia/feedback/model/Attachment;Ljava/util/List;)V", "getAttachment", "()Lcom/wandoujia/feedback/model/Attachment;", "getAttachments", "()Ljava/util/List;", "getToken", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class UploadData implements Serializable {
    @Nullable
    private final Attachment attachment;
    @Nullable
    private final List<Attachment> attachments;
    @Nullable
    private final String token;

    public UploadData(@Nullable String str, @Nullable Attachment attachment, @Nullable List<Attachment> list) {
        this.token = str;
        this.attachment = attachment;
        this.attachments = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UploadData copy$default(UploadData uploadData, String str, Attachment attachment, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uploadData.token;
        }
        if ((i & 2) != 0) {
            attachment = uploadData.attachment;
        }
        if ((i & 4) != 0) {
            list = uploadData.attachments;
        }
        return uploadData.copy(str, attachment, list);
    }

    @Nullable
    public final String component1() {
        return this.token;
    }

    @Nullable
    public final Attachment component2() {
        return this.attachment;
    }

    @Nullable
    public final List<Attachment> component3() {
        return this.attachments;
    }

    @NotNull
    public final UploadData copy(@Nullable String str, @Nullable Attachment attachment, @Nullable List<Attachment> list) {
        return new UploadData(str, attachment, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UploadData) {
            UploadData uploadData = (UploadData) obj;
            return cr3.a(this.token, uploadData.token) && cr3.a(this.attachment, uploadData.attachment) && cr3.a(this.attachments, uploadData.attachments);
        }
        return false;
    }

    @Nullable
    public final Attachment getAttachment() {
        return this.attachment;
    }

    @Nullable
    public final List<Attachment> getAttachments() {
        return this.attachments;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.token;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Attachment attachment = this.attachment;
        int hashCode2 = (hashCode + (attachment == null ? 0 : attachment.hashCode())) * 31;
        List<Attachment> list = this.attachments;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.token;
        Attachment attachment = this.attachment;
        List<Attachment> list = this.attachments;
        return "UploadData(token=" + str + ", attachment=" + attachment + ", attachments=" + list + ")";
    }
}
