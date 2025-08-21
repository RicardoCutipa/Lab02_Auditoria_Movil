package o2;

import p.i;
/* compiled from: AutoValue_InstallationResponse.java */
/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: a  reason: collision with root package name */
    public final String f3292a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3293b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3294c;

    /* renamed from: d  reason: collision with root package name */
    public final f f3295d;
    public final int e;

    public a(String str, String str2, String str3, f fVar, int i6) {
        this.f3292a = str;
        this.f3293b = str2;
        this.f3294c = str3;
        this.f3295d = fVar;
        this.e = i6;
    }

    @Override // o2.d
    public final f a() {
        return this.f3295d;
    }

    @Override // o2.d
    public final String b() {
        return this.f3293b;
    }

    @Override // o2.d
    public final String c() {
        return this.f3294c;
    }

    @Override // o2.d
    public final int d() {
        return this.e;
    }

    @Override // o2.d
    public final String e() {
        return this.f3292a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f3292a;
        if (str != null ? str.equals(dVar.e()) : dVar.e() == null) {
            String str2 = this.f3293b;
            if (str2 != null ? str2.equals(dVar.b()) : dVar.b() == null) {
                String str3 = this.f3294c;
                if (str3 != null ? str3.equals(dVar.c()) : dVar.c() == null) {
                    f fVar = this.f3295d;
                    if (fVar != null ? fVar.equals(dVar.a()) : dVar.a() == null) {
                        int i6 = this.e;
                        if (i6 == 0) {
                            if (dVar.d() == 0) {
                                return true;
                            }
                        } else if (i.a(i6, dVar.d())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String str = this.f3292a;
        int i6 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        String str2 = this.f3293b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i8 = (i7 ^ hashCode2) * 1000003;
        String str3 = this.f3294c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i9 = (i8 ^ hashCode3) * 1000003;
        f fVar = this.f3295d;
        if (fVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = fVar.hashCode();
        }
        int i10 = (i9 ^ hashCode4) * 1000003;
        int i11 = this.e;
        if (i11 != 0) {
            i6 = i.b(i11);
        }
        return i10 ^ i6;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("InstallationResponse{uri=");
        c6.append(this.f3292a);
        c6.append(", fid=");
        c6.append(this.f3293b);
        c6.append(", refreshToken=");
        c6.append(this.f3294c);
        c6.append(", authToken=");
        c6.append(this.f3295d);
        c6.append(", responseCode=");
        c6.append(k3.e.j(this.e));
        c6.append("}");
        return c6.toString();
    }
}
