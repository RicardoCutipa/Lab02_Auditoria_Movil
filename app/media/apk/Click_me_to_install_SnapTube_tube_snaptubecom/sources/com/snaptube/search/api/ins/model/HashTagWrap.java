package com.snaptube.search.api.ins.model;

import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/snaptube/search/api/ins/model/HashTagWrap;", "", "position", "", "hashtag", "Lcom/snaptube/search/api/ins/model/HashTag;", "(ILcom/snaptube/search/api/ins/model/HashTag;)V", "getHashtag", "()Lcom/snaptube/search/api/ins/model/HashTag;", "getPosition", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class HashTagWrap {
    @NotNull
    private final HashTag hashtag;
    private final int position;

    public HashTagWrap(int i, @NotNull HashTag hashTag) {
        cr3.f(hashTag, "hashtag");
        this.position = i;
        this.hashtag = hashTag;
    }

    public static /* synthetic */ HashTagWrap copy$default(HashTagWrap hashTagWrap, int i, HashTag hashTag, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = hashTagWrap.position;
        }
        if ((i2 & 2) != 0) {
            hashTag = hashTagWrap.hashtag;
        }
        return hashTagWrap.copy(i, hashTag);
    }

    public final int component1() {
        return this.position;
    }

    @NotNull
    public final HashTag component2() {
        return this.hashtag;
    }

    @NotNull
    public final HashTagWrap copy(int i, @NotNull HashTag hashTag) {
        cr3.f(hashTag, "hashtag");
        return new HashTagWrap(i, hashTag);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HashTagWrap) {
            HashTagWrap hashTagWrap = (HashTagWrap) obj;
            return this.position == hashTagWrap.position && cr3.a(this.hashtag, hashTagWrap.hashtag);
        }
        return false;
    }

    @NotNull
    public final HashTag getHashtag() {
        return this.hashtag;
    }

    public final int getPosition() {
        return this.position;
    }

    public int hashCode() {
        return (this.position * 31) + this.hashtag.hashCode();
    }

    @NotNull
    public String toString() {
        int i = this.position;
        HashTag hashTag = this.hashtag;
        return "HashTagWrap(position=" + i + ", hashtag=" + hashTag + ")";
    }
}
