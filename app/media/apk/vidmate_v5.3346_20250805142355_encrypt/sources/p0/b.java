package p0;
/* compiled from: AutoValue_BackendResponse.java */
/* loaded from: classes.dex */
public final class b extends g {

    /* renamed from: a  reason: collision with root package name */
    public final int f3404a;

    /* renamed from: b  reason: collision with root package name */
    public final long f3405b;

    public b(int i6, long j6) {
        if (i6 != 0) {
            this.f3404a = i6;
            this.f3405b = j6;
            return;
        }
        throw new NullPointerException("Null status");
    }

    @Override // p0.g
    public final long a() {
        return this.f3405b;
    }

    @Override // p0.g
    public final int b() {
        return this.f3404a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (p.i.a(this.f3404a, gVar.b()) && this.f3405b == gVar.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f3405b;
        return ((p.i.b(this.f3404a) ^ 1000003) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)));
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("BackendResponse{status=");
        c6.append(k3.e.k(this.f3404a));
        c6.append(", nextRequestWaitMillis=");
        c6.append(this.f3405b);
        c6.append("}");
        return c6.toString();
    }
}
