package o;

import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes4.dex */
public final class y23 {
    public final String a;
    public final String b;
    public final long c;
    public final int d;
    public final long e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final int l;
    public final String m;
    public final long n;

    public y23(String str, String str2, long j, int i, long j2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, String str9, long j3) {
        cr3.f(str, "id");
        cr3.f(str2, "title");
        cr3.f(str3, Format.Fields.DOWNLOAD_URL);
        cr3.f(str4, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = str7;
        this.k = str8;
        this.l = i2;
        this.m = str9;
        this.n = j3;
    }

    public final String a() {
        return this.j;
    }

    public final long b() {
        return this.e;
    }

    public final String c() {
        return this.f;
    }

    public final long d() {
        return this.n;
    }

    public final String e() {
        return this.k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y23)) {
            return false;
        }
        y23 y23Var = (y23) obj;
        if (cr3.a(this.a, y23Var.a) && cr3.a(this.b, y23Var.b) && this.c == y23Var.c && this.d == y23Var.d && this.e == y23Var.e && cr3.a(this.f, y23Var.f) && cr3.a(this.g, y23Var.g) && cr3.a(this.h, y23Var.h) && cr3.a(this.i, y23Var.i) && cr3.a(this.j, y23Var.j) && cr3.a(this.k, y23Var.k) && this.l == y23Var.l && cr3.a(this.m, y23Var.m) && this.n == y23Var.n) {
            return true;
        }
        return false;
    }

    public final long f() {
        return this.c;
    }

    public final String g() {
        return this.i;
    }

    public final String h() {
        return this.a;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5 = ((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + gq5.a(this.c)) * 31) + this.d) * 31) + gq5.a(this.e)) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31;
        String str = this.h;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = (hashCode5 + hashCode) * 31;
        String str2 = this.i;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        String str3 = this.j;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i4 = (i3 + hashCode3) * 31;
        String str4 = this.k;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i5 = (((i4 + hashCode4) * 31) + this.l) * 31;
        String str5 = this.m;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return ((i5 + i) * 31) + gq5.a(this.n);
    }

    public final int i() {
        return this.d;
    }

    public final String j() {
        return this.g;
    }

    public final String k() {
        return this.m;
    }

    public final String l() {
        return this.h;
    }

    public final String m() {
        return this.b;
    }

    public final int n() {
        return this.l;
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        long j = this.c;
        int i = this.d;
        long j2 = this.e;
        String str3 = this.f;
        String str4 = this.g;
        String str5 = this.h;
        String str6 = this.i;
        String str7 = this.j;
        String str8 = this.k;
        int i2 = this.l;
        String str9 = this.m;
        long j3 = this.n;
        return "History(id=" + str + ", title=" + str2 + ", fileSize=" + j + ", mediaType=" + i + ", downloadTime=" + j2 + ", downloadUrl=" + str3 + ", path=" + str4 + ", referrer=" + str5 + ", format=" + str6 + ", cover=" + str7 + ", extra=" + str8 + ", isLock=" + i2 + ", pluginMessage=" + str9 + ", duration=" + j3 + ")";
    }
}
