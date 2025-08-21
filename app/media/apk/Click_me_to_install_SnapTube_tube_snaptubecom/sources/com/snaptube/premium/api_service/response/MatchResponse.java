package com.snaptube.premium.api_service.response;

import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/snaptube/premium/api_service/response/MatchResponse;", "", "searchId", "", "data", "Lcom/snaptube/premium/api_service/response/MediaInfo;", "(ILcom/snaptube/premium/api_service/response/MediaInfo;)V", "getData", "()Lcom/snaptube/premium/api_service/response/MediaInfo;", "setData", "(Lcom/snaptube/premium/api_service/response/MediaInfo;)V", "getSearchId", "()I", "setSearchId", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MatchResponse {
    @Nullable
    private MediaInfo data;
    private int searchId;

    public MatchResponse(int i, @Nullable MediaInfo mediaInfo) {
        this.searchId = i;
        this.data = mediaInfo;
    }

    public static /* synthetic */ MatchResponse copy$default(MatchResponse matchResponse, int i, MediaInfo mediaInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = matchResponse.searchId;
        }
        if ((i2 & 2) != 0) {
            mediaInfo = matchResponse.data;
        }
        return matchResponse.copy(i, mediaInfo);
    }

    public final int component1() {
        return this.searchId;
    }

    @Nullable
    public final MediaInfo component2() {
        return this.data;
    }

    @NotNull
    public final MatchResponse copy(int i, @Nullable MediaInfo mediaInfo) {
        return new MatchResponse(i, mediaInfo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MatchResponse) {
            MatchResponse matchResponse = (MatchResponse) obj;
            return this.searchId == matchResponse.searchId && cr3.a(this.data, matchResponse.data);
        }
        return false;
    }

    @Nullable
    public final MediaInfo getData() {
        return this.data;
    }

    public final int getSearchId() {
        return this.searchId;
    }

    public int hashCode() {
        int i = this.searchId * 31;
        MediaInfo mediaInfo = this.data;
        return i + (mediaInfo == null ? 0 : mediaInfo.hashCode());
    }

    public final void setData(@Nullable MediaInfo mediaInfo) {
        this.data = mediaInfo;
    }

    public final void setSearchId(int i) {
        this.searchId = i;
    }

    @NotNull
    public String toString() {
        int i = this.searchId;
        MediaInfo mediaInfo = this.data;
        return "MatchResponse(searchId=" + i + ", data=" + mediaInfo + ")";
    }

    public /* synthetic */ MatchResponse(int i, MediaInfo mediaInfo, int i2, nf1 nf1Var) {
        this(i, (i2 & 2) != 0 ? null : mediaInfo);
    }
}
