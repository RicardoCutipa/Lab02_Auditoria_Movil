package o2;

import p.i;
/* compiled from: AutoValue_TokenResult.java */
/* loaded from: classes.dex */
public final class b extends f {

    /* renamed from: a  reason: collision with root package name */
    public final String f3296a;

    /* renamed from: b  reason: collision with root package name */
    public final long f3297b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3298c;

    public b(String str, long j6, int i6) {
        this.f3296a = str;
        this.f3297b = j6;
        this.f3298c = i6;
    }

    @Override // o2.f
    public final int a() {
        return this.f3298c;
    }

    @Override // o2.f
    public final String b() {
        return this.f3296a;
    }

    @Override // o2.f
    public final long c() {
        return this.f3297b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.f3296a;
        if (str != null ? str.equals(fVar.b()) : fVar.b() == null) {
            if (this.f3297b == fVar.c()) {
                int i6 = this.f3298c;
                if (i6 == 0) {
                    if (fVar.a() == 0) {
                        return true;
                    }
                } else if (i.a(i6, fVar.a())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f3296a;
        int i6 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        long j6 = this.f3297b;
        int i7 = (((hashCode ^ 1000003) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        int i8 = this.f3298c;
        if (i8 != 0) {
            i6 = i.b(i8);
        }
        return i7 ^ i6;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("TokenResult{token=");
        c6.append(this.f3296a);
        c6.append(", tokenExpirationTimestamp=");
        c6.append(this.f3297b);
        c6.append(", responseCode=");
        c6.append(c.b.f(this.f3298c));
        c6.append("}");
        return c6.toString();
    }
}
