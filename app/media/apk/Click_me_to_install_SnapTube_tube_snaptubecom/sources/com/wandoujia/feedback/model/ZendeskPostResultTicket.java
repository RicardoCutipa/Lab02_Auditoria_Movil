package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import o.gq5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/wandoujia/feedback/model/ZendeskPostResultTicket;", "Ljava/io/Serializable;", "id", "", "subject", "", "(JLjava/lang/String;)V", "getId", "()J", "getSubject", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ZendeskPostResultTicket implements Serializable {
    private final long id;
    @Nullable
    private final String subject;

    public ZendeskPostResultTicket(long j, @Nullable String str) {
        this.id = j;
        this.subject = str;
    }

    public static /* synthetic */ ZendeskPostResultTicket copy$default(ZendeskPostResultTicket zendeskPostResultTicket, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = zendeskPostResultTicket.id;
        }
        if ((i & 2) != 0) {
            str = zendeskPostResultTicket.subject;
        }
        return zendeskPostResultTicket.copy(j, str);
    }

    public final long component1() {
        return this.id;
    }

    @Nullable
    public final String component2() {
        return this.subject;
    }

    @NotNull
    public final ZendeskPostResultTicket copy(long j, @Nullable String str) {
        return new ZendeskPostResultTicket(j, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZendeskPostResultTicket) {
            ZendeskPostResultTicket zendeskPostResultTicket = (ZendeskPostResultTicket) obj;
            return this.id == zendeskPostResultTicket.id && cr3.a(this.subject, zendeskPostResultTicket.subject);
        }
        return false;
    }

    public final long getId() {
        return this.id;
    }

    @Nullable
    public final String getSubject() {
        return this.subject;
    }

    public int hashCode() {
        int a = gq5.a(this.id) * 31;
        String str = this.subject;
        return a + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        long j = this.id;
        String str = this.subject;
        return "ZendeskPostResultTicket(id=" + j + ", subject=" + str + ")";
    }
}
