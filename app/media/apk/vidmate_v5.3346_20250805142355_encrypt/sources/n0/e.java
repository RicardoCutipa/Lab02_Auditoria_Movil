package n0;

import n0.k;
/* loaded from: classes.dex */
public final class e extends k {

    /* renamed from: a  reason: collision with root package name */
    public final k.a f2671a;

    /* renamed from: b  reason: collision with root package name */
    public final a f2672b;

    public /* synthetic */ e(k.a aVar, a aVar2) {
        this.f2671a = aVar;
        this.f2672b = aVar2;
    }

    @Override // n0.k
    public final a a() {
        return this.f2672b;
    }

    @Override // n0.k
    public final k.a b() {
        return this.f2671a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k.a aVar = this.f2671a;
        if (aVar != null ? aVar.equals(((e) obj).f2671a) : ((e) obj).f2671a == null) {
            a aVar2 = this.f2672b;
            if (aVar2 == null) {
                if (((e) obj).f2672b == null) {
                    return true;
                }
            } else if (aVar2.equals(((e) obj).f2672b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        k.a aVar = this.f2671a;
        int i6 = 0;
        if (aVar == null) {
            hashCode = 0;
        } else {
            hashCode = aVar.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        a aVar2 = this.f2672b;
        if (aVar2 != null) {
            i6 = aVar2.hashCode();
        }
        return i7 ^ i6;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("ClientInfo{clientType=");
        c6.append(this.f2671a);
        c6.append(", androidClientInfo=");
        c6.append(this.f2672b);
        c6.append("}");
        return c6.toString();
    }
}
