package m2;
/* compiled from: com.google.firebase:firebase-installations-interop@@16.0.0 */
/* loaded from: classes.dex */
public final class a extends g {

    /* renamed from: a  reason: collision with root package name */
    public final String f2476a;

    /* renamed from: b  reason: collision with root package name */
    public final long f2477b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2478c;

    public a(String str, long j6, long j7) {
        this.f2476a = str;
        this.f2477b = j6;
        this.f2478c = j7;
    }

    @Override // m2.g
    public final String a() {
        return this.f2476a;
    }

    @Override // m2.g
    public final long b() {
        return this.f2478c;
    }

    @Override // m2.g
    public final long c() {
        return this.f2477b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f2476a.equals(gVar.a()) && this.f2477b == gVar.c() && this.f2478c == gVar.b()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f2477b;
        long j7 = this.f2478c;
        return ((((this.f2476a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)));
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("InstallationTokenResult{token=");
        c6.append(this.f2476a);
        c6.append(", tokenExpirationTimestamp=");
        c6.append(this.f2477b);
        c6.append(", tokenCreationTimestamp=");
        c6.append(this.f2478c);
        c6.append("}");
        return c6.toString();
    }
}
