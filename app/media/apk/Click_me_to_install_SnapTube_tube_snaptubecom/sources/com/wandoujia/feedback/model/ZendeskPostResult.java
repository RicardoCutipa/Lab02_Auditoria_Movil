package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/wandoujia/feedback/model/ZendeskPostResult;", "Ljava/io/Serializable;", "ticket", "Lcom/wandoujia/feedback/model/ZendeskPostResultTicket;", "(Lcom/wandoujia/feedback/model/ZendeskPostResultTicket;)V", "getTicket", "()Lcom/wandoujia/feedback/model/ZendeskPostResultTicket;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ZendeskPostResult implements Serializable {
    @Nullable
    private final ZendeskPostResultTicket ticket;

    public ZendeskPostResult(@Nullable ZendeskPostResultTicket zendeskPostResultTicket) {
        this.ticket = zendeskPostResultTicket;
    }

    public static /* synthetic */ ZendeskPostResult copy$default(ZendeskPostResult zendeskPostResult, ZendeskPostResultTicket zendeskPostResultTicket, int i, Object obj) {
        if ((i & 1) != 0) {
            zendeskPostResultTicket = zendeskPostResult.ticket;
        }
        return zendeskPostResult.copy(zendeskPostResultTicket);
    }

    @Nullable
    public final ZendeskPostResultTicket component1() {
        return this.ticket;
    }

    @NotNull
    public final ZendeskPostResult copy(@Nullable ZendeskPostResultTicket zendeskPostResultTicket) {
        return new ZendeskPostResult(zendeskPostResultTicket);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZendeskPostResult) && cr3.a(this.ticket, ((ZendeskPostResult) obj).ticket);
    }

    @Nullable
    public final ZendeskPostResultTicket getTicket() {
        return this.ticket;
    }

    public int hashCode() {
        ZendeskPostResultTicket zendeskPostResultTicket = this.ticket;
        if (zendeskPostResultTicket == null) {
            return 0;
        }
        return zendeskPostResultTicket.hashCode();
    }

    @NotNull
    public String toString() {
        ZendeskPostResultTicket zendeskPostResultTicket = this.ticket;
        return "ZendeskPostResult(ticket=" + zendeskPostResultTicket + ")";
    }
}
