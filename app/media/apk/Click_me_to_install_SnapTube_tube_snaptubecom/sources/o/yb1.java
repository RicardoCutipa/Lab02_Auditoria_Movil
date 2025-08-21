package o;

import java.util.List;
/* loaded from: classes4.dex */
public final class yb1 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public boolean g;

    public yb1(String str, int i, String str2, String str3, String str4, List list, boolean z) {
        cr3.f(str, "id");
        cr3.f(str2, "mimeType");
        cr3.f(str4, "baseUrl");
        cr3.f(list, "segmentUrls");
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = list;
        this.g = z;
    }

    public final boolean a() {
        return this.g;
    }

    public final List b() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yb1)) {
            return false;
        }
        yb1 yb1Var = (yb1) obj;
        if (cr3.a(this.a, yb1Var.a) && this.b == yb1Var.b && cr3.a(this.c, yb1Var.c) && cr3.a(this.d, yb1Var.d) && cr3.a(this.e, yb1Var.e) && cr3.a(this.f, yb1Var.f) && this.g == yb1Var.g) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode;
        int hashCode2 = ((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31;
        String str = this.d;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode3 = (((((hashCode2 + hashCode) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31;
        boolean z = this.g;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode3 + i;
    }

    public String toString() {
        return "DashRepresentation(id=" + this.a + ", bandwidth=" + this.b + ", mimeType=" + this.c + ", codecs=" + this.d + ", baseUrl=" + this.e + ", segmentUrls=" + this.f + ", needDownload=" + this.g + ')';
    }
}
