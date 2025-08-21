package com.snaptube.premium.api_service.response;

import androidx.annotation.Keep;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\fJF\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006 "}, d2 = {"Lcom/snaptube/premium/api_service/response/BatchInfoReq;", "", "songId", "", "searchId", "", "musicName", "url", IntentUtil.DURATION, "", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMusicName", "()Ljava/lang/String;", "getSearchId", "()I", "getSongId", "getUrl", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/snaptube/premium/api_service/response/BatchInfoReq;", "equals", "", "other", "hashCode", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BatchInfoReq {
    @Nullable
    private final Long duration;
    @Nullable
    private final String musicName;
    private final int searchId;
    @Nullable
    private final String songId;
    @NotNull
    private final String url;

    public BatchInfoReq(@Nullable String str, int i, @Nullable String str2, @NotNull String str3, @Nullable Long l) {
        cr3.f(str3, "url");
        this.songId = str;
        this.searchId = i;
        this.musicName = str2;
        this.url = str3;
        this.duration = l;
    }

    public static /* synthetic */ BatchInfoReq copy$default(BatchInfoReq batchInfoReq, String str, int i, String str2, String str3, Long l, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = batchInfoReq.songId;
        }
        if ((i2 & 2) != 0) {
            i = batchInfoReq.searchId;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = batchInfoReq.musicName;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            str3 = batchInfoReq.url;
        }
        String str5 = str3;
        if ((i2 & 16) != 0) {
            l = batchInfoReq.duration;
        }
        return batchInfoReq.copy(str, i3, str4, str5, l);
    }

    @Nullable
    public final String component1() {
        return this.songId;
    }

    public final int component2() {
        return this.searchId;
    }

    @Nullable
    public final String component3() {
        return this.musicName;
    }

    @NotNull
    public final String component4() {
        return this.url;
    }

    @Nullable
    public final Long component5() {
        return this.duration;
    }

    @NotNull
    public final BatchInfoReq copy(@Nullable String str, int i, @Nullable String str2, @NotNull String str3, @Nullable Long l) {
        cr3.f(str3, "url");
        return new BatchInfoReq(str, i, str2, str3, l);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BatchInfoReq) {
            BatchInfoReq batchInfoReq = (BatchInfoReq) obj;
            return cr3.a(this.songId, batchInfoReq.songId) && this.searchId == batchInfoReq.searchId && cr3.a(this.musicName, batchInfoReq.musicName) && cr3.a(this.url, batchInfoReq.url) && cr3.a(this.duration, batchInfoReq.duration);
        }
        return false;
    }

    @Nullable
    public final Long getDuration() {
        return this.duration;
    }

    @Nullable
    public final String getMusicName() {
        return this.musicName;
    }

    public final int getSearchId() {
        return this.searchId;
    }

    @Nullable
    public final String getSongId() {
        return this.songId;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.songId;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.searchId) * 31;
        String str2 = this.musicName;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.url.hashCode()) * 31;
        Long l = this.duration;
        return hashCode2 + (l != null ? l.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.songId;
        int i = this.searchId;
        String str2 = this.musicName;
        String str3 = this.url;
        Long l = this.duration;
        return "BatchInfoReq(songId=" + str + ", searchId=" + i + ", musicName=" + str2 + ", url=" + str3 + ", duration=" + l + ")";
    }

    public /* synthetic */ BatchInfoReq(String str, int i, String str2, String str3, Long l, int i2, nf1 nf1Var) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : str2, str3, (i2 & 16) != 0 ? 0L : l);
    }
}
