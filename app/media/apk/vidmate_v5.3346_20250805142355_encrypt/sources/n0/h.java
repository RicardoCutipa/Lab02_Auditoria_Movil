package n0;
/* loaded from: classes.dex */
public final class h extends n {

    /* renamed from: a  reason: collision with root package name */
    public final long f2691a;

    public h(long j6) {
        this.f2691a = j6;
    }

    @Override // n0.n
    public final long a() {
        return this.f2691a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof n) && this.f2691a == ((n) obj).a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f2691a;
        return 1000003 ^ ((int) (j6 ^ (j6 >>> 32)));
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("LogResponse{nextRequestWaitMillis=");
        c6.append(this.f2691a);
        c6.append("}");
        return c6.toString();
    }
}
