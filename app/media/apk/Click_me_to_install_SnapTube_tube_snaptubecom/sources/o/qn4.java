package o;

import com.google.android.exoplayer2.source.g;
/* loaded from: classes2.dex */
public final class qn4 {
    public final g.a a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;

    public qn4(g.a aVar, long j, long j2, long j3, long j4, boolean z, boolean z2) {
        this.a = aVar;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
    }

    public qn4 a(long j) {
        if (j == this.c) {
            return this;
        }
        return new qn4(this.a, this.b, j, this.d, this.e, this.f, this.g);
    }

    public qn4 b(long j) {
        if (j == this.b) {
            return this;
        }
        return new qn4(this.a, j, this.c, this.d, this.e, this.f, this.g);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qn4.class != obj.getClass()) {
            return false;
        }
        qn4 qn4Var = (qn4) obj;
        if (this.b == qn4Var.b && this.c == qn4Var.c && this.d == qn4Var.d && this.e == qn4Var.e && this.f == qn4Var.f && this.g == qn4Var.g && ni8.e(this.a, qn4Var.a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((527 + this.a.hashCode()) * 31) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0);
    }
}
