package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/wandoujia/feedback/model/FeedbackCreateUpdateRequest;", "Ljava/io/Serializable;", "Lcom/squareup/wire/internal/Serializable;", "ticket", "Lcom/wandoujia/feedback/model/Ticket;", "(Lcom/wandoujia/feedback/model/Ticket;)V", "getTicket", "()Lcom/wandoujia/feedback/model/Ticket;", "setTicket", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FeedbackCreateUpdateRequest implements Serializable {
    @Nullable
    private Ticket ticket;

    public FeedbackCreateUpdateRequest() {
        this(null, 1, null);
    }

    public static /* synthetic */ FeedbackCreateUpdateRequest copy$default(FeedbackCreateUpdateRequest feedbackCreateUpdateRequest, Ticket ticket, int i, Object obj) {
        if ((i & 1) != 0) {
            ticket = feedbackCreateUpdateRequest.ticket;
        }
        return feedbackCreateUpdateRequest.copy(ticket);
    }

    @Nullable
    public final Ticket component1() {
        return this.ticket;
    }

    @NotNull
    public final FeedbackCreateUpdateRequest copy(@Nullable Ticket ticket) {
        return new FeedbackCreateUpdateRequest(ticket);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FeedbackCreateUpdateRequest) && cr3.a(this.ticket, ((FeedbackCreateUpdateRequest) obj).ticket);
    }

    @Nullable
    public final Ticket getTicket() {
        return this.ticket;
    }

    public int hashCode() {
        Ticket ticket = this.ticket;
        if (ticket == null) {
            return 0;
        }
        return ticket.hashCode();
    }

    public final void setTicket(@Nullable Ticket ticket) {
        this.ticket = ticket;
    }

    @NotNull
    public String toString() {
        Ticket ticket = this.ticket;
        return "FeedbackCreateUpdateRequest(ticket=" + ticket + ")";
    }

    public FeedbackCreateUpdateRequest(@Nullable Ticket ticket) {
        this.ticket = ticket;
    }

    public /* synthetic */ FeedbackCreateUpdateRequest(Ticket ticket, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : ticket);
    }
}
