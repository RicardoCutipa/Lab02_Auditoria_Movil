package o;
/* loaded from: classes4.dex */
public final class w57 {
    public final int a;
    public final String b;
    public String c;
    public int d;
    public final String e;
    public final String f;

    public w57(int i, String str, String str2, int i2, String str3, String str4) {
        cr3.f(str, "key");
        cr3.f(str2, "summary");
        cr3.f(str3, "highLightSummary");
        cr3.f(str4, "normalSummary");
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = str3;
        this.f = str4;
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.f;
    }

    public final int d() {
        return this.a;
    }

    public final int e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w57)) {
            return false;
        }
        w57 w57Var = (w57) obj;
        if (this.a == w57Var.a && cr3.a(this.b, w57Var.b) && cr3.a(this.c, w57Var.c) && this.d == w57Var.d && cr3.a(this.e, w57Var.e) && cr3.a(this.f, w57Var.f)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.c;
    }

    public final void g(int i) {
        this.d = i;
    }

    public final void h(String str) {
        cr3.f(str, "<set-?>");
        this.c = str;
    }

    public int hashCode() {
        return (((((((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    public String toString() {
        int i = this.a;
        String str = this.b;
        String str2 = this.c;
        int i2 = this.d;
        String str3 = this.e;
        String str4 = this.f;
        return "SettingsJunkData(priority=" + i + ", key=" + str + ", summary=" + str2 + ", state=" + i2 + ", highLightSummary=" + str3 + ", normalSummary=" + str4 + ")";
    }

    public /* synthetic */ w57(int i, String str, String str2, int i2, String str3, String str4, int i3, nf1 nf1Var) {
        this(i, str, str2, (i3 & 8) != 0 ? 2 : i2, (i3 & 16) != 0 ? str2 : str3, (i3 & 32) != 0 ? str2 : str4);
    }
}
