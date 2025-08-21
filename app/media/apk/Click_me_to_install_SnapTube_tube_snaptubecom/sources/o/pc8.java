package o;

import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes4.dex */
public final class pc8 {
    public final String a;
    public final String b;
    public final String c;

    public pc8(String str, String str2, String str3) {
        cr3.f(str, "itag");
        cr3.f(str2, Format.Fields.LAST_MODIFIED);
        cr3.f(str3, "playbackConfig");
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pc8)) {
            return false;
        }
        pc8 pc8Var = (pc8) obj;
        if (cr3.a(this.a, pc8Var.a) && cr3.a(this.b, pc8Var.b) && cr3.a(this.c, pc8Var.c)) {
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
        return "UmpParams(itag=" + str + ", lastModified=" + str2 + ", playbackConfig=" + str3 + ")";
    }
}
