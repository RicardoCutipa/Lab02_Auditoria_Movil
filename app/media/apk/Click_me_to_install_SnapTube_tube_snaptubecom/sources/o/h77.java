package o;

import androidx.fragment.app.FragmentTransaction;
/* loaded from: classes4.dex */
public final class h77 {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public String f571o;
    public String p;
    public boolean q;
    public boolean r;

    public h77() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 262143, null);
    }

    public final void a(String str) {
        this.e = str;
    }

    public final void b(String str) {
        this.j = str;
    }

    public final void c(String str) {
        this.f = str;
    }

    public final void d(String str) {
        this.h = str;
    }

    public final void e(String str) {
        this.f571o = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h77)) {
            return false;
        }
        h77 h77Var = (h77) obj;
        if (cr3.a(this.a, h77Var.a) && cr3.a(this.b, h77Var.b) && cr3.a(this.c, h77Var.c) && cr3.a(this.d, h77Var.d) && cr3.a(this.e, h77Var.e) && cr3.a(this.f, h77Var.f) && cr3.a(this.g, h77Var.g) && cr3.a(this.h, h77Var.h) && cr3.a(this.i, h77Var.i) && cr3.a(this.j, h77Var.j) && cr3.a(this.k, h77Var.k) && cr3.a(this.l, h77Var.l) && cr3.a(this.m, h77Var.m) && cr3.a(this.n, h77Var.n) && cr3.a(this.f571o, h77Var.f571o) && cr3.a(this.p, h77Var.p) && this.q == h77Var.q && this.r == h77Var.r) {
            return true;
        }
        return false;
    }

    public final void f(String str) {
        this.p = str;
    }

    public final void g(String str) {
        this.c = str;
    }

    public final void h(String str) {
        this.l = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        int hashCode13;
        int hashCode14;
        int hashCode15;
        String str = this.a;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = hashCode * 31;
        String str2 = this.b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        String str3 = this.c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i4 = (i3 + hashCode3) * 31;
        String str4 = this.d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i5 = (i4 + hashCode4) * 31;
        String str5 = this.e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i6 = (i5 + hashCode5) * 31;
        String str6 = this.f;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i7 = (i6 + hashCode6) * 31;
        String str7 = this.g;
        if (str7 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str7.hashCode();
        }
        int i8 = (i7 + hashCode7) * 31;
        String str8 = this.h;
        if (str8 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str8.hashCode();
        }
        int i9 = (i8 + hashCode8) * 31;
        String str9 = this.i;
        if (str9 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str9.hashCode();
        }
        int i10 = (i9 + hashCode9) * 31;
        String str10 = this.j;
        if (str10 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str10.hashCode();
        }
        int i11 = (i10 + hashCode10) * 31;
        String str11 = this.k;
        if (str11 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str11.hashCode();
        }
        int i12 = (i11 + hashCode11) * 31;
        String str12 = this.l;
        if (str12 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str12.hashCode();
        }
        int i13 = (i12 + hashCode12) * 31;
        String str13 = this.m;
        if (str13 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str13.hashCode();
        }
        int i14 = (i13 + hashCode13) * 31;
        String str14 = this.n;
        if (str14 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str14.hashCode();
        }
        int i15 = (i14 + hashCode14) * 31;
        String str15 = this.f571o;
        if (str15 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str15.hashCode();
        }
        int i16 = (i15 + hashCode15) * 31;
        String str16 = this.p;
        if (str16 != null) {
            i = str16.hashCode();
        }
        int i17 = (i16 + i) * 31;
        boolean z = this.q;
        int i18 = 1;
        int i19 = z;
        if (z != 0) {
            i19 = 1;
        }
        int i20 = (i17 + i19) * 31;
        boolean z2 = this.r;
        if (!z2) {
            i18 = z2 ? 1 : 0;
        }
        return i20 + i18;
    }

    public final void i(String str) {
        this.a = str;
    }

    public final void j(String str) {
        this.m = str;
    }

    public final void k(String str) {
        this.i = str;
    }

    public final void l(String str) {
        this.d = str;
    }

    public final void m(String str) {
        this.g = str;
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        String str5 = this.e;
        String str6 = this.f;
        String str7 = this.g;
        String str8 = this.h;
        String str9 = this.i;
        String str10 = this.j;
        String str11 = this.k;
        String str12 = this.l;
        String str13 = this.m;
        String str14 = this.n;
        String str15 = this.f571o;
        String str16 = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        return "ShareInfo(shareEntrance=" + str + ", requestLinkType=" + str2 + ", referrer=" + str3 + ", title=" + str4 + ", cover=" + str5 + ", duration=" + str6 + ", videoId=" + str7 + ", feedSourceId=" + str8 + ", specialId=" + str9 + ", creatorId=" + str10 + ", snaplistId=" + str11 + ", reportMeta=" + str12 + ", shareStyle=" + str13 + ", cta=" + str14 + ", query=" + str15 + ", queryFrom=" + str16 + ", hideShareFile=" + z + ", hideShareLink=" + z2 + ")";
    }

    public h77(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, boolean z, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        this.m = str13;
        this.n = str14;
        this.f571o = str15;
        this.p = str16;
        this.q = z;
        this.r = z2;
    }

    public /* synthetic */ h77(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, boolean z, boolean z2, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) != 0 ? null : str11, (i & 2048) != 0 ? null : str12, (i & 4096) != 0 ? null : str13, (i & FragmentTransaction.TRANSIT_EXIT_MASK) != 0 ? null : str14, (i & 16384) != 0 ? null : str15, (i & 32768) != 0 ? null : str16, (i & 65536) != 0 ? false : z, (i & 131072) == 0 ? z2 : false);
    }
}
