package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/FbShortsStory;", "", "shortFormVideoContext", "Lcom/snaptube/search/api/facebook/pojo/response/ShortFormVideoContext;", "(Lcom/snaptube/search/api/facebook/pojo/response/ShortFormVideoContext;)V", "getShortFormVideoContext", "()Lcom/snaptube/search/api/facebook/pojo/response/ShortFormVideoContext;", "setShortFormVideoContext", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FbShortsStory {
    @SerializedName("short_form_video_context")
    @Nullable
    private ShortFormVideoContext shortFormVideoContext;

    public FbShortsStory() {
        this(null, 1, null);
    }

    public static /* synthetic */ FbShortsStory copy$default(FbShortsStory fbShortsStory, ShortFormVideoContext shortFormVideoContext, int i, Object obj) {
        if ((i & 1) != 0) {
            shortFormVideoContext = fbShortsStory.shortFormVideoContext;
        }
        return fbShortsStory.copy(shortFormVideoContext);
    }

    @Nullable
    public final ShortFormVideoContext component1() {
        return this.shortFormVideoContext;
    }

    @NotNull
    public final FbShortsStory copy(@Nullable ShortFormVideoContext shortFormVideoContext) {
        return new FbShortsStory(shortFormVideoContext);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FbShortsStory) && cr3.a(this.shortFormVideoContext, ((FbShortsStory) obj).shortFormVideoContext);
    }

    @Nullable
    public final ShortFormVideoContext getShortFormVideoContext() {
        return this.shortFormVideoContext;
    }

    public int hashCode() {
        ShortFormVideoContext shortFormVideoContext = this.shortFormVideoContext;
        if (shortFormVideoContext == null) {
            return 0;
        }
        return shortFormVideoContext.hashCode();
    }

    public final void setShortFormVideoContext(@Nullable ShortFormVideoContext shortFormVideoContext) {
        this.shortFormVideoContext = shortFormVideoContext;
    }

    @NotNull
    public String toString() {
        ShortFormVideoContext shortFormVideoContext = this.shortFormVideoContext;
        return "FbShortsStory(shortFormVideoContext=" + shortFormVideoContext + ")";
    }

    public FbShortsStory(@Nullable ShortFormVideoContext shortFormVideoContext) {
        this.shortFormVideoContext = shortFormVideoContext;
    }

    public /* synthetic */ FbShortsStory(ShortFormVideoContext shortFormVideoContext, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : shortFormVideoContext);
    }
}
