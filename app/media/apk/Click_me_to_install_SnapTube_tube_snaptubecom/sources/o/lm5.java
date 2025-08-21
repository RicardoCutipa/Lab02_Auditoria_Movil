package o;
/* loaded from: classes2.dex */
public class lm5 {
    public final String a;
    public final String b;

    public lm5(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static lm5 a(String str, String str2) {
        bi9.e(str, "Name is null or empty");
        bi9.e(str2, "Version is null or empty");
        return new lm5(str, str2);
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }
}
