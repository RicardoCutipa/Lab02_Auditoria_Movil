package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/wandoujia/feedback/model/UploadResult;", "Ljava/io/Serializable;", "upload", "Lcom/wandoujia/feedback/model/UploadData;", "(Lcom/wandoujia/feedback/model/UploadData;)V", "getUpload", "()Lcom/wandoujia/feedback/model/UploadData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class UploadResult implements Serializable {
    @Nullable
    private final UploadData upload;

    public UploadResult(@Nullable UploadData uploadData) {
        this.upload = uploadData;
    }

    public static /* synthetic */ UploadResult copy$default(UploadResult uploadResult, UploadData uploadData, int i, Object obj) {
        if ((i & 1) != 0) {
            uploadData = uploadResult.upload;
        }
        return uploadResult.copy(uploadData);
    }

    @Nullable
    public final UploadData component1() {
        return this.upload;
    }

    @NotNull
    public final UploadResult copy(@Nullable UploadData uploadData) {
        return new UploadResult(uploadData);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UploadResult) && cr3.a(this.upload, ((UploadResult) obj).upload);
    }

    @Nullable
    public final UploadData getUpload() {
        return this.upload;
    }

    public int hashCode() {
        UploadData uploadData = this.upload;
        if (uploadData == null) {
            return 0;
        }
        return uploadData.hashCode();
    }

    @NotNull
    public String toString() {
        UploadData uploadData = this.upload;
        return "UploadResult(upload=" + uploadData + ")";
    }
}
