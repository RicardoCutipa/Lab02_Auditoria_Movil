package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/ListNode;", "", "media", "Lcom/snaptube/search/api/facebook/pojo/response/MetaData;", "(Lcom/snaptube/search/api/facebook/pojo/response/MetaData;)V", "getMedia", "()Lcom/snaptube/search/api/facebook/pojo/response/MetaData;", "setMedia", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ListNode {
    @Nullable
    private MetaData media;

    public ListNode() {
        this(null, 1, null);
    }

    public static /* synthetic */ ListNode copy$default(ListNode listNode, MetaData metaData, int i, Object obj) {
        if ((i & 1) != 0) {
            metaData = listNode.media;
        }
        return listNode.copy(metaData);
    }

    @Nullable
    public final MetaData component1() {
        return this.media;
    }

    @NotNull
    public final ListNode copy(@Nullable MetaData metaData) {
        return new ListNode(metaData);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ListNode) && cr3.a(this.media, ((ListNode) obj).media);
    }

    @Nullable
    public final MetaData getMedia() {
        return this.media;
    }

    public int hashCode() {
        MetaData metaData = this.media;
        if (metaData == null) {
            return 0;
        }
        return metaData.hashCode();
    }

    public final void setMedia(@Nullable MetaData metaData) {
        this.media = metaData;
    }

    @NotNull
    public String toString() {
        MetaData metaData = this.media;
        return "ListNode(media=" + metaData + ")";
    }

    public ListNode(@Nullable MetaData metaData) {
        this.media = metaData;
    }

    public /* synthetic */ ListNode(MetaData metaData, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : metaData);
    }
}
