package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/FBShortsShareAttachmentStyleInfo;", "", "fbShortsStory", "Lcom/snaptube/search/api/facebook/pojo/response/FbShortsStory;", "(Lcom/snaptube/search/api/facebook/pojo/response/FbShortsStory;)V", "getFbShortsStory", "()Lcom/snaptube/search/api/facebook/pojo/response/FbShortsStory;", "setFbShortsStory", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FBShortsShareAttachmentStyleInfo {
    @SerializedName("fb_shorts_story")
    @Nullable
    private FbShortsStory fbShortsStory;

    public FBShortsShareAttachmentStyleInfo() {
        this(null, 1, null);
    }

    public static /* synthetic */ FBShortsShareAttachmentStyleInfo copy$default(FBShortsShareAttachmentStyleInfo fBShortsShareAttachmentStyleInfo, FbShortsStory fbShortsStory, int i, Object obj) {
        if ((i & 1) != 0) {
            fbShortsStory = fBShortsShareAttachmentStyleInfo.fbShortsStory;
        }
        return fBShortsShareAttachmentStyleInfo.copy(fbShortsStory);
    }

    @Nullable
    public final FbShortsStory component1() {
        return this.fbShortsStory;
    }

    @NotNull
    public final FBShortsShareAttachmentStyleInfo copy(@Nullable FbShortsStory fbShortsStory) {
        return new FBShortsShareAttachmentStyleInfo(fbShortsStory);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FBShortsShareAttachmentStyleInfo) && cr3.a(this.fbShortsStory, ((FBShortsShareAttachmentStyleInfo) obj).fbShortsStory);
    }

    @Nullable
    public final FbShortsStory getFbShortsStory() {
        return this.fbShortsStory;
    }

    public int hashCode() {
        FbShortsStory fbShortsStory = this.fbShortsStory;
        if (fbShortsStory == null) {
            return 0;
        }
        return fbShortsStory.hashCode();
    }

    public final void setFbShortsStory(@Nullable FbShortsStory fbShortsStory) {
        this.fbShortsStory = fbShortsStory;
    }

    @NotNull
    public String toString() {
        FbShortsStory fbShortsStory = this.fbShortsStory;
        return "FBShortsShareAttachmentStyleInfo(fbShortsStory=" + fbShortsStory + ")";
    }

    public FBShortsShareAttachmentStyleInfo(@Nullable FbShortsStory fbShortsStory) {
        this.fbShortsStory = fbShortsStory;
    }

    public /* synthetic */ FBShortsShareAttachmentStyleInfo(FbShortsStory fbShortsStory, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : fbShortsStory);
    }
}
