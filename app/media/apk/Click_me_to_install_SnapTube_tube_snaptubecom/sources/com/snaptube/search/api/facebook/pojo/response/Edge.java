package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/Edge;", "", "node", "Lcom/snaptube/search/api/facebook/pojo/response/Node;", "relayRenderingStrategy", "Lcom/snaptube/search/api/facebook/pojo/response/RelayRenderingStrategy;", "(Lcom/snaptube/search/api/facebook/pojo/response/Node;Lcom/snaptube/search/api/facebook/pojo/response/RelayRenderingStrategy;)V", "getNode", "()Lcom/snaptube/search/api/facebook/pojo/response/Node;", "setNode", "(Lcom/snaptube/search/api/facebook/pojo/response/Node;)V", "getRelayRenderingStrategy", "()Lcom/snaptube/search/api/facebook/pojo/response/RelayRenderingStrategy;", "setRelayRenderingStrategy", "(Lcom/snaptube/search/api/facebook/pojo/response/RelayRenderingStrategy;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Edge {
    @Nullable
    private Node node;
    @SerializedName("relay_rendering_strategy")
    @Nullable
    private RelayRenderingStrategy relayRenderingStrategy;

    public Edge() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ Edge copy$default(Edge edge, Node node, RelayRenderingStrategy relayRenderingStrategy, int i, Object obj) {
        if ((i & 1) != 0) {
            node = edge.node;
        }
        if ((i & 2) != 0) {
            relayRenderingStrategy = edge.relayRenderingStrategy;
        }
        return edge.copy(node, relayRenderingStrategy);
    }

    @Nullable
    public final Node component1() {
        return this.node;
    }

    @Nullable
    public final RelayRenderingStrategy component2() {
        return this.relayRenderingStrategy;
    }

    @NotNull
    public final Edge copy(@Nullable Node node, @Nullable RelayRenderingStrategy relayRenderingStrategy) {
        return new Edge(node, relayRenderingStrategy);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Edge) {
            Edge edge = (Edge) obj;
            return cr3.a(this.node, edge.node) && cr3.a(this.relayRenderingStrategy, edge.relayRenderingStrategy);
        }
        return false;
    }

    @Nullable
    public final Node getNode() {
        return this.node;
    }

    @Nullable
    public final RelayRenderingStrategy getRelayRenderingStrategy() {
        return this.relayRenderingStrategy;
    }

    public int hashCode() {
        Node node = this.node;
        int hashCode = (node == null ? 0 : node.hashCode()) * 31;
        RelayRenderingStrategy relayRenderingStrategy = this.relayRenderingStrategy;
        return hashCode + (relayRenderingStrategy != null ? relayRenderingStrategy.hashCode() : 0);
    }

    public final void setNode(@Nullable Node node) {
        this.node = node;
    }

    public final void setRelayRenderingStrategy(@Nullable RelayRenderingStrategy relayRenderingStrategy) {
        this.relayRenderingStrategy = relayRenderingStrategy;
    }

    @NotNull
    public String toString() {
        Node node = this.node;
        RelayRenderingStrategy relayRenderingStrategy = this.relayRenderingStrategy;
        return "Edge(node=" + node + ", relayRenderingStrategy=" + relayRenderingStrategy + ")";
    }

    public Edge(@Nullable Node node, @Nullable RelayRenderingStrategy relayRenderingStrategy) {
        this.node = node;
        this.relayRenderingStrategy = relayRenderingStrategy;
    }

    public /* synthetic */ Edge(Node node, RelayRenderingStrategy relayRenderingStrategy, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : node, (i & 2) != 0 ? null : relayRenderingStrategy);
    }
}
