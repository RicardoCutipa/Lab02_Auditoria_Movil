package o;

import o.vn7;
/* loaded from: classes2.dex */
public final class dz extends vn7.a {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final jl1 f;

    public dz(String str, String str2, String str3, String str4, int i, jl1 jl1Var) {
        if (str != null) {
            this.a = str;
            if (str2 != null) {
                this.b = str2;
                if (str3 != null) {
                    this.c = str3;
                    if (str4 != null) {
                        this.d = str4;
                        this.e = i;
                        if (jl1Var != null) {
                            this.f = jl1Var;
                            return;
                        }
                        throw new NullPointerException("Null developmentPlatformProvider");
                    }
                    throw new NullPointerException("Null installUuid");
                }
                throw new NullPointerException("Null versionName");
            }
            throw new NullPointerException("Null versionCode");
        }
        throw new NullPointerException("Null appIdentifier");
    }

    @Override // o.vn7.a
    public String a() {
        return this.a;
    }

    @Override // o.vn7.a
    public int c() {
        return this.e;
    }

    @Override // o.vn7.a
    public jl1 d() {
        return this.f;
    }

    @Override // o.vn7.a
    public String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vn7.a)) {
            return false;
        }
        vn7.a aVar = (vn7.a) obj;
        if (this.a.equals(aVar.a()) && this.b.equals(aVar.f()) && this.c.equals(aVar.g()) && this.d.equals(aVar.e()) && this.e == aVar.c() && this.f.equals(aVar.d())) {
            return true;
        }
        return false;
    }

    @Override // o.vn7.a
    public String f() {
        return this.b;
    }

    @Override // o.vn7.a
    public String g() {
        return this.c;
    }

    public int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode();
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + this.e + ", developmentPlatformProvider=" + this.f + "}";
    }
}
