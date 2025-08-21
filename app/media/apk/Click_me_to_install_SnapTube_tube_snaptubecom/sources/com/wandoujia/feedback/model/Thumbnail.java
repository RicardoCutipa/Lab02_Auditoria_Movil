package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import o.gq5;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/wandoujia/feedback/model/Thumbnail;", "Ljava/io/Serializable;", Format.Fields.SIZE, "", "width", "", "height", "contentType", "", "contentUrl", "(JIILjava/lang/String;Ljava/lang/String;)V", "getContentType", "()Ljava/lang/String;", "getContentUrl", "getHeight", "()I", "getSize", "()J", "getWidth", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Thumbnail implements Serializable {
    @SerializedName("content_type")
    @Nullable
    private final String contentType;
    @SerializedName("content_url")
    @Nullable
    private final String contentUrl;
    private final int height;
    private final long size;
    private final int width;

    public Thumbnail(long j, int i, int i2, @Nullable String str, @Nullable String str2) {
        this.size = j;
        this.width = i;
        this.height = i2;
        this.contentType = str;
        this.contentUrl = str2;
    }

    public static /* synthetic */ Thumbnail copy$default(Thumbnail thumbnail, long j, int i, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = thumbnail.size;
        }
        long j2 = j;
        if ((i3 & 2) != 0) {
            i = thumbnail.width;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = thumbnail.height;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            str = thumbnail.contentType;
        }
        String str3 = str;
        if ((i3 & 16) != 0) {
            str2 = thumbnail.contentUrl;
        }
        return thumbnail.copy(j2, i4, i5, str3, str2);
    }

    public final long component1() {
        return this.size;
    }

    public final int component2() {
        return this.width;
    }

    public final int component3() {
        return this.height;
    }

    @Nullable
    public final String component4() {
        return this.contentType;
    }

    @Nullable
    public final String component5() {
        return this.contentUrl;
    }

    @NotNull
    public final Thumbnail copy(long j, int i, int i2, @Nullable String str, @Nullable String str2) {
        return new Thumbnail(j, i, i2, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Thumbnail) {
            Thumbnail thumbnail = (Thumbnail) obj;
            return this.size == thumbnail.size && this.width == thumbnail.width && this.height == thumbnail.height && cr3.a(this.contentType, thumbnail.contentType) && cr3.a(this.contentUrl, thumbnail.contentUrl);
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

    public final int getHeight() {
        return this.height;
    }

    public final long getSize() {
        return this.size;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int a = ((((gq5.a(this.size) * 31) + this.width) * 31) + this.height) * 31;
        String str = this.contentType;
        int hashCode = (a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contentUrl;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        long j = this.size;
        int i = this.width;
        int i2 = this.height;
        String str = this.contentType;
        String str2 = this.contentUrl;
        return "Thumbnail(size=" + j + ", width=" + i + ", height=" + i2 + ", contentType=" + str + ", contentUrl=" + str2 + ")";
    }

    public /* synthetic */ Thumbnail(long j, int i, int i2, String str, String str2, int i3, nf1 nf1Var) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, str, str2);
    }
}
