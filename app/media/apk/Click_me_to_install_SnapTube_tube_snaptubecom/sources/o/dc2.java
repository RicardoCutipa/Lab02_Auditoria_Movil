package o;
/* loaded from: classes4.dex */
public class dc2 {
    public String a;
    public String b;
    public String c;
    public String d;

    public dc2(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.a;
    }

    public boolean e() {
        if (h08.b(this.a) && h08.b(this.b) && h08.b(this.c)) {
            return false;
        }
        return true;
    }

    public dc2(String str, String str2) {
        this.c = str;
        this.d = str2;
    }
}
