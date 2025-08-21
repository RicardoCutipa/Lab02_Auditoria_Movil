package o;

import com.snaptube.ads.feedback.data.AdFbPostKey;
/* loaded from: classes4.dex */
public final class kn3 {
    public final String a;
    public final int b;
    public long c;
    public long d;

    public kn3(String str, int i, long j, long j2) {
        cr3.f(str, AdFbPostKey.AD_POS);
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = j2;
    }

    public final String a() {
        return this.a;
    }

    public final long b() {
        return this.c;
    }

    public final long c() {
        return this.d;
    }

    public final int d() {
        return this.b;
    }

    public final void e(long j) {
        this.c = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kn3)) {
            return false;
        }
        kn3 kn3Var = (kn3) obj;
        if (cr3.a(this.a, kn3Var.a) && this.b == kn3Var.b && this.c == kn3Var.c && this.d == kn3Var.d) {
            return true;
        }
        return false;
    }

    public final void f(long j) {
        this.d = j;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b) * 31) + gq5.a(this.c)) * 31) + gq5.a(this.d);
    }

    public String toString() {
        String str = this.a;
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        return "InsertAdPosInfo(adPos=" + str + ", flavor=" + i + ", createTime=" + j + ", finishTime=" + j2 + ")";
    }
}
