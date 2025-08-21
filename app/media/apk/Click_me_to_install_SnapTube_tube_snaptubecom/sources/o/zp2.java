package o;
/* loaded from: classes3.dex */
public final class zp2 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final Integer e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;

    public zp2(int i, String str, String str2, int i2, Integer num, String str3, String str4, String str5, String str6) {
        cr3.f(str, "name");
        cr3.f(str2, "kind");
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = num;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = str6;
    }

    public final String a() {
        return this.f;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.h;
    }

    public final String d() {
        return this.i;
    }

    public final String e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zp2)) {
            return false;
        }
        zp2 zp2Var = (zp2) obj;
        if (this.a == zp2Var.a && cr3.a(this.b, zp2Var.b) && cr3.a(this.c, zp2Var.c) && this.d == zp2Var.d && cr3.a(this.e, zp2Var.e) && cr3.a(this.f, zp2Var.f) && cr3.a(this.g, zp2Var.g) && cr3.a(this.h, zp2Var.h) && cr3.a(this.i, zp2Var.i)) {
            return true;
        }
        return false;
    }

    public final Integer f() {
        return this.e;
    }

    public final String g() {
        return this.b;
    }

    public final int h() {
        return this.d;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5 = ((((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d) * 31;
        Integer num = this.e;
        int i = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i2 = (hashCode5 + hashCode) * 31;
        String str = this.f;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        String str2 = this.g;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i4 = (i3 + hashCode3) * 31;
        String str3 = this.h;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i5 = (i4 + hashCode4) * 31;
        String str4 = this.i;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return i5 + i;
    }

    public String toString() {
        int i = this.a;
        String str = this.b;
        String str2 = this.c;
        int i2 = this.d;
        Integer num = this.e;
        String str3 = this.f;
        String str4 = this.g;
        String str5 = this.h;
        String str6 = this.i;
        return "FormatInfo(icon=" + i + ", name=" + str + ", kind=" + str2 + ", qualityType=" + i2 + ", mimeType=" + num + ", alias=" + str3 + ", mime=" + str4 + ", info=" + str5 + ", label=" + str6 + ")";
    }

    public /* synthetic */ zp2(int i, String str, String str2, int i2, Integer num, String str3, String str4, String str5, String str6, int i3, nf1 nf1Var) {
        this(i, str, str2, i2, (i3 & 16) != 0 ? null : num, (i3 & 32) != 0 ? null : str3, (i3 & 64) != 0 ? null : str4, (i3 & 128) != 0 ? null : str5, (i3 & 256) != 0 ? null : str6);
    }
}
