package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.gq5;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003Jg\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\rHÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006+"}, d2 = {"Lcom/wandoujia/feedback/model/Attachment;", "Ljava/io/Serializable;", "id", "", "fileName", "", "contentUrl", "contentType", "thumbnails", "", "Lcom/wandoujia/feedback/model/Thumbnail;", Format.Fields.SIZE, "width", "", "height", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JII)V", "getContentType", "()Ljava/lang/String;", "getContentUrl", "getFileName", "getHeight", "()I", "getId", "()J", "getSize", "getThumbnails", "()Ljava/util/List;", "getWidth", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Attachment implements Serializable {
    @SerializedName("content_type")
    @Nullable
    private final String contentType;
    @SerializedName("content_url")
    @Nullable
    private final String contentUrl;
    @SerializedName(DownloadModel.FILE_NAME)
    @Nullable
    private final String fileName;
    private final int height;
    private final long id;
    private final long size;
    @Nullable
    private final List<Thumbnail> thumbnails;
    private final int width;

    public Attachment(long j, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<Thumbnail> list, long j2, int i, int i2) {
        this.id = j;
        this.fileName = str;
        this.contentUrl = str2;
        this.contentType = str3;
        this.thumbnails = list;
        this.size = j2;
        this.width = i;
        this.height = i2;
    }

    public final long component1() {
        return this.id;
    }

    @Nullable
    public final String component2() {
        return this.fileName;
    }

    @Nullable
    public final String component3() {
        return this.contentUrl;
    }

    @Nullable
    public final String component4() {
        return this.contentType;
    }

    @Nullable
    public final List<Thumbnail> component5() {
        return this.thumbnails;
    }

    public final long component6() {
        return this.size;
    }

    public final int component7() {
        return this.width;
    }

    public final int component8() {
        return this.height;
    }

    @NotNull
    public final Attachment copy(long j, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<Thumbnail> list, long j2, int i, int i2) {
        return new Attachment(j, str, str2, str3, list, j2, i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Attachment) {
            Attachment attachment = (Attachment) obj;
            return this.id == attachment.id && cr3.a(this.fileName, attachment.fileName) && cr3.a(this.contentUrl, attachment.contentUrl) && cr3.a(this.contentType, attachment.contentType) && cr3.a(this.thumbnails, attachment.thumbnails) && this.size == attachment.size && this.width == attachment.width && this.height == attachment.height;
        }
        return false;
    }

    @Nullable
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    public final String getContentUrl() {
        return this.contentUrl;
    }

    @Nullable
    public final String getFileName() {
        return this.fileName;
    }

    public final int getHeight() {
        return this.height;
    }

    public final long getId() {
        return this.id;
    }

    public final long getSize() {
        return this.size;
    }

    @Nullable
    public final List<Thumbnail> getThumbnails() {
        return this.thumbnails;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int a = gq5.a(this.id) * 31;
        String str = this.fileName;
        int hashCode = (a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contentUrl;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contentType;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Thumbnail> list = this.thumbnails;
        return ((((((hashCode3 + (list != null ? list.hashCode() : 0)) * 31) + gq5.a(this.size)) * 31) + this.width) * 31) + this.height;
    }

    @NotNull
    public String toString() {
        long j = this.id;
        String str = this.fileName;
        String str2 = this.contentUrl;
        String str3 = this.contentType;
        List<Thumbnail> list = this.thumbnails;
        long j2 = this.size;
        int i = this.width;
        int i2 = this.height;
        return "Attachment(id=" + j + ", fileName=" + str + ", contentUrl=" + str2 + ", contentType=" + str3 + ", thumbnails=" + list + ", size=" + j2 + ", width=" + i + ", height=" + i2 + ")";
    }

    public /* synthetic */ Attachment(long j, String str, String str2, String str3, List list, long j2, int i, int i2, int i3, nf1 nf1Var) {
        this(j, str, str2, str3, list, (i3 & 32) != 0 ? 0L : j2, (i3 & 64) != 0 ? 0 : i, (i3 & 128) != 0 ? 0 : i2);
    }
}
