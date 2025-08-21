package o;

import com.wandoujia.feedback.model.Comment;
/* loaded from: classes4.dex */
public final class ld2 {
    public final long a;
    public final long b;
    public final Comment c;
    public final String d;
    public final long e;

    public ld2(long j, long j2, Comment comment, String str, long j3) {
        cr3.f(comment, "comment");
        this.a = j;
        this.b = j2;
        this.c = comment;
        this.d = str;
        this.e = j3;
    }

    public final long a() {
        return this.b;
    }

    public final Comment b() {
        return this.c;
    }

    public final String c() {
        return this.d;
    }

    public final long d() {
        return this.a;
    }

    public final long e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld2)) {
            return false;
        }
        ld2 ld2Var = (ld2) obj;
        if (this.a == ld2Var.a && this.b == ld2Var.b && cr3.a(this.c, ld2Var.c) && cr3.a(this.d, ld2Var.d) && this.e == ld2Var.e) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int a = ((((gq5.a(this.a) * 31) + gq5.a(this.b)) * 31) + this.c.hashCode()) * 31;
        String str = this.d;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return ((a + hashCode) * 31) + gq5.a(this.e);
    }

    public String toString() {
        long j = this.a;
        long j2 = this.b;
        Comment comment = this.c;
        String str = this.d;
        long j3 = this.e;
        return "FakeReply(ticketId=" + j + ", authorId=" + j2 + ", comment=" + comment + ", contract=" + str + ", zid=" + j3 + ")";
    }
}
