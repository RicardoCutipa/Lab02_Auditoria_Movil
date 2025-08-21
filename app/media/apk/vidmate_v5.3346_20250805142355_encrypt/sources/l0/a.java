package l0;
/* compiled from: AutoValue_Event.java */
/* loaded from: classes.dex */
public final class a<T> extends c<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Integer f2237a = null;

    /* renamed from: b  reason: collision with root package name */
    public final T f2238b;

    /* renamed from: c  reason: collision with root package name */
    public final d f2239c;

    /* JADX WARN: Multi-variable type inference failed */
    public a(Object obj, d dVar) {
        if (obj != 0) {
            this.f2238b = obj;
            this.f2239c = dVar;
            return;
        }
        throw new NullPointerException("Null payload");
    }

    @Override // l0.c
    public final Integer a() {
        return this.f2237a;
    }

    @Override // l0.c
    public final T b() {
        return this.f2238b;
    }

    @Override // l0.c
    public final d c() {
        return this.f2239c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        Integer num = this.f2237a;
        if (num != null ? num.equals(cVar.a()) : cVar.a() == null) {
            if (this.f2238b.equals(cVar.b()) && this.f2239c.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Integer num = this.f2237a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return ((((hashCode ^ 1000003) * 1000003) ^ this.f2238b.hashCode()) * 1000003) ^ this.f2239c.hashCode();
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("Event{code=");
        c6.append(this.f2237a);
        c6.append(", payload=");
        c6.append(this.f2238b);
        c6.append(", priority=");
        c6.append(this.f2239c);
        c6.append("}");
        return c6.toString();
    }
}
