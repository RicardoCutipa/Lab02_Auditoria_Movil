package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/ShortFormVideoContext;", "", "firstFrameThumbnail", "", "(Ljava/lang/String;)V", "getFirstFrameThumbnail", "()Ljava/lang/String;", "setFirstFrameThumbnail", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ShortFormVideoContext {
    @SerializedName("first_frame_thumbnail")
    @Nullable
    private String firstFrameThumbnail;

    public ShortFormVideoContext() {
        this(null, 1, null);
    }

    public static /* synthetic */ ShortFormVideoContext copy$default(ShortFormVideoContext shortFormVideoContext, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shortFormVideoContext.firstFrameThumbnail;
        }
        return shortFormVideoContext.copy(str);
    }

    @Nullable
    public final String component1() {
        return this.firstFrameThumbnail;
    }

    @NotNull
    public final ShortFormVideoContext copy(@Nullable String str) {
        return new ShortFormVideoContext(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShortFormVideoContext) && cr3.a(this.firstFrameThumbnail, ((ShortFormVideoContext) obj).firstFrameThumbnail);
    }

    @Nullable
    public final String getFirstFrameThumbnail() {
        return this.firstFrameThumbnail;
    }

    public int hashCode() {
        String str = this.firstFrameThumbnail;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setFirstFrameThumbnail(@Nullable String str) {
        this.firstFrameThumbnail = str;
    }

    @NotNull
    public String toString() {
        String str = this.firstFrameThumbnail;
        return "ShortFormVideoContext(firstFrameThumbnail=" + str + ")";
    }

    public ShortFormVideoContext(@Nullable String str) {
        this.firstFrameThumbnail = str;
    }

    public /* synthetic */ ShortFormVideoContext(String str, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : str);
    }
}
