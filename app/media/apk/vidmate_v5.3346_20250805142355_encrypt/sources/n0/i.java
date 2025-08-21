package n0;

import n0.o;
/* loaded from: classes.dex */
public final class i extends o {

    /* renamed from: a  reason: collision with root package name */
    public final o.b f2692a;

    /* renamed from: b  reason: collision with root package name */
    public final o.a f2693b;

    public /* synthetic */ i(o.b bVar, o.a aVar) {
        this.f2692a = bVar;
        this.f2693b = aVar;
    }

    @Override // n0.o
    public final o.a a() {
        return this.f2693b;
    }

    @Override // n0.o
    public final o.b b() {
        return this.f2692a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o.b bVar = this.f2692a;
        if (bVar != null ? bVar.equals(((i) obj).f2692a) : ((i) obj).f2692a == null) {
            o.a aVar = this.f2693b;
            if (aVar == null) {
                if (((i) obj).f2693b == null) {
                    return true;
                }
            } else if (aVar.equals(((i) obj).f2693b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        o.b bVar = this.f2692a;
        int i6 = 0;
        if (bVar == null) {
            hashCode = 0;
        } else {
            hashCode = bVar.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        o.a aVar = this.f2693b;
        if (aVar != null) {
            i6 = aVar.hashCode();
        }
        return i7 ^ i6;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("NetworkConnectionInfo{networkType=");
        c6.append(this.f2692a);
        c6.append(", mobileSubtype=");
        c6.append(this.f2693b);
        c6.append("}");
        return c6.toString();
    }
}
