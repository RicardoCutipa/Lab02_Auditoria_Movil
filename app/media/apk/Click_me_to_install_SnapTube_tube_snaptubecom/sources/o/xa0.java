package o;

import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes4.dex */
public final class xa0 {
    public final String a;
    public final String b;
    public final String c;

    public xa0(String str, String str2, String str3) {
        cr3.f(str, "source");
        cr3.f(str2, "url");
        cr3.f(str3, Format.Fields.MIME);
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xa0)) {
            return false;
        }
        xa0 xa0Var = (xa0) obj;
        if (cr3.a(this.a, xa0Var.a) && cr3.a(this.b, xa0Var.b) && cr3.a(this.c, xa0Var.c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        return "BlobResult(source=" + str + ", url=" + str2 + ", mime=" + str3 + ")";
    }
}
