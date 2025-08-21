package s0;
/* compiled from: AutoValue_PersistedEvent.java */
/* loaded from: classes.dex */
public final class b extends e {

    /* renamed from: a  reason: collision with root package name */
    public final long f4336a;

    /* renamed from: b  reason: collision with root package name */
    public final o0.j f4337b;

    /* renamed from: c  reason: collision with root package name */
    public final o0.g f4338c;

    public b(long j6, o0.j jVar, o0.g gVar) {
        this.f4336a = j6;
        if (jVar != null) {
            this.f4337b = jVar;
            if (gVar != null) {
                this.f4338c = gVar;
                return;
            }
            throw new NullPointerException("Null event");
        }
        throw new NullPointerException("Null transportContext");
    }

    @Override // s0.e
    public final o0.g a() {
        return this.f4338c;
    }

    @Override // s0.e
    public final long b() {
        return this.f4336a;
    }

    @Override // s0.e
    public final o0.j c() {
        return this.f4337b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f4336a == eVar.b() && this.f4337b.equals(eVar.c()) && this.f4338c.equals(eVar.a())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f4336a;
        return this.f4338c.hashCode() ^ ((((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ this.f4337b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("PersistedEvent{id=");
        c6.append(this.f4336a);
        c6.append(", transportContext=");
        c6.append(this.f4337b);
        c6.append(", event=");
        c6.append(this.f4338c);
        c6.append("}");
        return c6.toString();
    }
}
