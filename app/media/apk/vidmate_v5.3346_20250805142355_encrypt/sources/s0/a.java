package s0;
/* compiled from: AutoValue_EventStoreConfig.java */
/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: b  reason: collision with root package name */
    public final long f4332b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4333c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4334d;
    public final long e;

    /* renamed from: f  reason: collision with root package name */
    public final int f4335f;

    public a(long j6, int i6, int i7, long j7, int i8) {
        this.f4332b = j6;
        this.f4333c = i6;
        this.f4334d = i7;
        this.e = j7;
        this.f4335f = i8;
    }

    @Override // s0.d
    public final int a() {
        return this.f4334d;
    }

    @Override // s0.d
    public final long b() {
        return this.e;
    }

    @Override // s0.d
    public final int c() {
        return this.f4333c;
    }

    @Override // s0.d
    public final int d() {
        return this.f4335f;
    }

    @Override // s0.d
    public final long e() {
        return this.f4332b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f4332b == dVar.e() && this.f4333c == dVar.c() && this.f4334d == dVar.a() && this.e == dVar.b() && this.f4335f == dVar.d()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f4332b;
        long j7 = this.e;
        return this.f4335f ^ ((((((((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ this.f4333c) * 1000003) ^ this.f4334d) * 1000003) ^ ((int) ((j7 >>> 32) ^ j7))) * 1000003);
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("EventStoreConfig{maxStorageSizeInBytes=");
        c6.append(this.f4332b);
        c6.append(", loadBatchSize=");
        c6.append(this.f4333c);
        c6.append(", criticalSectionEnterTimeoutMs=");
        c6.append(this.f4334d);
        c6.append(", eventCleanUpAge=");
        c6.append(this.e);
        c6.append(", maxBlobByteSizePerRow=");
        c6.append(this.f4335f);
        c6.append("}");
        return c6.toString();
    }
}
