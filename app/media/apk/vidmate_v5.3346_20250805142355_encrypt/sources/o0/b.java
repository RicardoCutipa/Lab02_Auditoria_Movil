package o0;
/* compiled from: AutoValue_SendRequest.java */
/* loaded from: classes.dex */
public final class b extends i {

    /* renamed from: a  reason: collision with root package name */
    public final j f3258a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3259b;

    /* renamed from: c  reason: collision with root package name */
    public final l0.c<?> f3260c;

    /* renamed from: d  reason: collision with root package name */
    public final l0.e<?, byte[]> f3261d;
    public final l0.b e;

    public b(j jVar, String str, l0.c cVar, l0.e eVar, l0.b bVar) {
        this.f3258a = jVar;
        this.f3259b = str;
        this.f3260c = cVar;
        this.f3261d = eVar;
        this.e = bVar;
    }

    @Override // o0.i
    public final l0.b a() {
        return this.e;
    }

    @Override // o0.i
    public final l0.c<?> b() {
        return this.f3260c;
    }

    @Override // o0.i
    public final l0.e<?, byte[]> c() {
        return this.f3261d;
    }

    @Override // o0.i
    public final j d() {
        return this.f3258a;
    }

    @Override // o0.i
    public final String e() {
        return this.f3259b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f3258a.equals(iVar.d()) && this.f3259b.equals(iVar.e()) && this.f3260c.equals(iVar.b()) && this.f3261d.equals(iVar.c()) && this.e.equals(iVar.a())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f3258a.hashCode() ^ 1000003) * 1000003) ^ this.f3259b.hashCode()) * 1000003) ^ this.f3260c.hashCode()) * 1000003) ^ this.f3261d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("SendRequest{transportContext=");
        c6.append(this.f3258a);
        c6.append(", transportName=");
        c6.append(this.f3259b);
        c6.append(", event=");
        c6.append(this.f3260c);
        c6.append(", transformer=");
        c6.append(this.f3261d);
        c6.append(", encoding=");
        c6.append(this.e);
        c6.append("}");
        return c6.toString();
    }
}
