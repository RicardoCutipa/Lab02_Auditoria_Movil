package o;

import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes4.dex */
public final class ek1 {
    public static final a p = new a(null);
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;
    public final String g;
    public final String h;
    public final String i;
    public final int j;
    public final int k;
    public final String l;
    public boolean m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f557o;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public ek1(long j, long j2, String str, String str2, long j3, long j4, String str3, String str4, String str5, int i, int i2, String str6) {
        cr3.f(str, Format.Fields.DOWNLOAD_URL);
        cr3.f(str2, "title");
        cr3.f(str5, SnaptubeAdModel.KEY_FORMAT);
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = j3;
        this.f = j4;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = i;
        this.k = i2;
        this.l = str6;
        this.m = i == 0;
        this.n = i == 1;
        this.f557o = i == 2;
    }

    public final String a() {
        return this.g;
    }

    public final String b() {
        return this.h;
    }

    public final int c() {
        return this.k;
    }

    public final long d() {
        return this.b;
    }

    public final String e() {
        String str = this.h;
        if (str != null && str.length() != 0 && this.j != ep4.a.a() && this.k != 1) {
            String b = rh2.b(this.h);
            cr3.e(b, "{\n      FileNameUtil.getBaseName(deletePath)\n    }");
            return b;
        }
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ek1)) {
            return false;
        }
        ek1 ek1Var = (ek1) obj;
        if (this.a == ek1Var.a && this.b == ek1Var.b && cr3.a(this.c, ek1Var.c) && cr3.a(this.d, ek1Var.d) && this.e == ek1Var.e && this.f == ek1Var.f && cr3.a(this.g, ek1Var.g) && cr3.a(this.h, ek1Var.h) && cr3.a(this.i, ek1Var.i) && this.j == ek1Var.j && this.k == ek1Var.k && cr3.a(this.l, ek1Var.l)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.c;
    }

    public final long g() {
        return this.f;
    }

    public final long h() {
        return this.e;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int a2 = ((((((((((gq5.a(this.a) * 31) + gq5.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + gq5.a(this.e)) * 31) + gq5.a(this.f)) * 31;
        String str = this.g;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = (a2 + hashCode) * 31;
        String str2 = this.h;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int hashCode3 = (((((((i2 + hashCode2) * 31) + this.i.hashCode()) * 31) + this.j) * 31) + this.k) * 31;
        String str3 = this.l;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode3 + i;
    }

    public final String i() {
        return this.i;
    }

    public final long j() {
        return this.a;
    }

    public final int k() {
        return this.j;
    }

    public final String l() {
        return this.l;
    }

    public final String m() {
        return this.d;
    }

    public final boolean n() {
        return this.n;
    }

    public final boolean o() {
        return this.f557o;
    }

    public final boolean p() {
        return this.m;
    }

    public final void q(boolean z) {
        this.n = z;
    }

    public final void r(boolean z) {
        this.f557o = z;
    }

    public final void s(boolean z) {
        this.m = z;
    }

    public String toString() {
        long j = this.a;
        long j2 = this.b;
        String str = this.c;
        String str2 = this.d;
        long j3 = this.e;
        long j4 = this.f;
        String str3 = this.g;
        String str4 = this.h;
        String str5 = this.i;
        int i = this.j;
        int i2 = this.k;
        String str6 = this.l;
        return "DeleteRecord(id=" + j + ", deleteTime=" + j2 + ", downloadUrl=" + str + ", title=" + str2 + ", fileSize=" + j3 + ", duration=" + j4 + ", cover=" + str3 + ", deletePath=" + str4 + ", format=" + str5 + ", mediaType=" + i + ", deleteSource=" + i2 + ", pluginMessage=" + str6 + ")";
    }

    public /* synthetic */ ek1(long j, long j2, String str, String str2, long j3, long j4, String str3, String str4, String str5, int i, int i2, String str6, int i3, nf1 nf1Var) {
        this(j, j2, str, str2, j3, j4, str3, str4, str5, i, i2, (i3 & 2048) != 0 ? "" : str6);
    }
}
