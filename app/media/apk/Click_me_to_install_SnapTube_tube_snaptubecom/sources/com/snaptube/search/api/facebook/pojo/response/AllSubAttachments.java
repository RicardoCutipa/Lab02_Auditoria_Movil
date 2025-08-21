package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/AllSubAttachments;", "", "nodes", "", "Lcom/snaptube/search/api/facebook/pojo/response/ListNode;", "(Ljava/util/List;)V", "getNodes", "()Ljava/util/List;", "setNodes", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AllSubAttachments {
    @Nullable
    private List<ListNode> nodes;

    public AllSubAttachments() {
        this(null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AllSubAttachments copy$default(AllSubAttachments allSubAttachments, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = allSubAttachments.nodes;
        }
        return allSubAttachments.copy(list);
    }

    @Nullable
    public final List<ListNode> component1() {
        return this.nodes;
    }

    @NotNull
    public final AllSubAttachments copy(@Nullable List<ListNode> list) {
        return new AllSubAttachments(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AllSubAttachments) && cr3.a(this.nodes, ((AllSubAttachments) obj).nodes);
    }

    @Nullable
    public final List<ListNode> getNodes() {
        return this.nodes;
    }

    public int hashCode() {
        List<ListNode> list = this.nodes;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setNodes(@Nullable List<ListNode> list) {
        this.nodes = list;
    }

    @NotNull
    public String toString() {
        List<ListNode> list = this.nodes;
        return "AllSubAttachments(nodes=" + list + ")";
    }

    public AllSubAttachments(@Nullable List<ListNode> list) {
        this.nodes = list;
    }

    public /* synthetic */ AllSubAttachments(List list, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : list);
    }
}
