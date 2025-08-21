package com.snaptube.search.api.ins.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\nHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\nHÖ\u0001R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/snaptube/search/api/ins/model/InsSearchResult;", "", "users", "", "Lcom/snaptube/search/api/ins/model/InsUserWrap;", "hashtags", "Lcom/snaptube/search/api/ins/model/HashTagWrap;", "hasMore", "", "states", "", "(Ljava/util/List;Ljava/util/List;ZLjava/lang/String;)V", "getHasMore", "()Z", "getHashtags", "()Ljava/util/List;", "getStates", "()Ljava/lang/String;", "getUsers", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class InsSearchResult {
    @SerializedName("has_more")
    private final boolean hasMore;
    @SerializedName("hashtags")
    @NotNull
    private final List<HashTagWrap> hashtags;
    @SerializedName("states")
    @NotNull
    private final String states;
    @SerializedName("users")
    @NotNull
    private final List<InsUserWrap> users;

    public InsSearchResult(@NotNull List<InsUserWrap> list, @NotNull List<HashTagWrap> list2, boolean z, @NotNull String str) {
        cr3.f(list, "users");
        cr3.f(list2, "hashtags");
        cr3.f(str, "states");
        this.users = list;
        this.hashtags = list2;
        this.hasMore = z;
        this.states = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InsSearchResult copy$default(InsSearchResult insSearchResult, List list, List list2, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = insSearchResult.users;
        }
        if ((i & 2) != 0) {
            list2 = insSearchResult.hashtags;
        }
        if ((i & 4) != 0) {
            z = insSearchResult.hasMore;
        }
        if ((i & 8) != 0) {
            str = insSearchResult.states;
        }
        return insSearchResult.copy(list, list2, z, str);
    }

    @NotNull
    public final List<InsUserWrap> component1() {
        return this.users;
    }

    @NotNull
    public final List<HashTagWrap> component2() {
        return this.hashtags;
    }

    public final boolean component3() {
        return this.hasMore;
    }

    @NotNull
    public final String component4() {
        return this.states;
    }

    @NotNull
    public final InsSearchResult copy(@NotNull List<InsUserWrap> list, @NotNull List<HashTagWrap> list2, boolean z, @NotNull String str) {
        cr3.f(list, "users");
        cr3.f(list2, "hashtags");
        cr3.f(str, "states");
        return new InsSearchResult(list, list2, z, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InsSearchResult) {
            InsSearchResult insSearchResult = (InsSearchResult) obj;
            return cr3.a(this.users, insSearchResult.users) && cr3.a(this.hashtags, insSearchResult.hashtags) && this.hasMore == insSearchResult.hasMore && cr3.a(this.states, insSearchResult.states);
        }
        return false;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @NotNull
    public final List<HashTagWrap> getHashtags() {
        return this.hashtags;
    }

    @NotNull
    public final String getStates() {
        return this.states;
    }

    @NotNull
    public final List<InsUserWrap> getUsers() {
        return this.users;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((this.users.hashCode() * 31) + this.hashtags.hashCode()) * 31;
        boolean z = this.hasMore;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((hashCode + i) * 31) + this.states.hashCode();
    }

    @NotNull
    public String toString() {
        List<InsUserWrap> list = this.users;
        List<HashTagWrap> list2 = this.hashtags;
        boolean z = this.hasMore;
        String str = this.states;
        return "InsSearchResult(users=" + list + ", hashtags=" + list2 + ", hasMore=" + z + ", states=" + str + ")";
    }
}
