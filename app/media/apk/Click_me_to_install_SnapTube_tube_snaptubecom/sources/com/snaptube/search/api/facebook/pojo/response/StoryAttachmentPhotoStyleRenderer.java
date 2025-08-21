package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/StoryAttachmentPhotoStyleRenderer;", "", "attachment", "Lcom/snaptube/search/api/facebook/pojo/response/AttachmentMetaData;", "(Lcom/snaptube/search/api/facebook/pojo/response/AttachmentMetaData;)V", "getAttachment", "()Lcom/snaptube/search/api/facebook/pojo/response/AttachmentMetaData;", "setAttachment", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class StoryAttachmentPhotoStyleRenderer {
    @Nullable
    private AttachmentMetaData attachment;

    public StoryAttachmentPhotoStyleRenderer() {
        this(null, 1, null);
    }

    public static /* synthetic */ StoryAttachmentPhotoStyleRenderer copy$default(StoryAttachmentPhotoStyleRenderer storyAttachmentPhotoStyleRenderer, AttachmentMetaData attachmentMetaData, int i, Object obj) {
        if ((i & 1) != 0) {
            attachmentMetaData = storyAttachmentPhotoStyleRenderer.attachment;
        }
        return storyAttachmentPhotoStyleRenderer.copy(attachmentMetaData);
    }

    @Nullable
    public final AttachmentMetaData component1() {
        return this.attachment;
    }

    @NotNull
    public final StoryAttachmentPhotoStyleRenderer copy(@Nullable AttachmentMetaData attachmentMetaData) {
        return new StoryAttachmentPhotoStyleRenderer(attachmentMetaData);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StoryAttachmentPhotoStyleRenderer) && cr3.a(this.attachment, ((StoryAttachmentPhotoStyleRenderer) obj).attachment);
    }

    @Nullable
    public final AttachmentMetaData getAttachment() {
        return this.attachment;
    }

    public int hashCode() {
        AttachmentMetaData attachmentMetaData = this.attachment;
        if (attachmentMetaData == null) {
            return 0;
        }
        return attachmentMetaData.hashCode();
    }

    public final void setAttachment(@Nullable AttachmentMetaData attachmentMetaData) {
        this.attachment = attachmentMetaData;
    }

    @NotNull
    public String toString() {
        AttachmentMetaData attachmentMetaData = this.attachment;
        return "StoryAttachmentPhotoStyleRenderer(attachment=" + attachmentMetaData + ")";
    }

    public StoryAttachmentPhotoStyleRenderer(@Nullable AttachmentMetaData attachmentMetaData) {
        this.attachment = attachmentMetaData;
    }

    public /* synthetic */ StoryAttachmentPhotoStyleRenderer(AttachmentMetaData attachmentMetaData, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : attachmentMetaData);
    }
}
