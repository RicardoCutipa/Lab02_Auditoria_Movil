package o;
/* loaded from: classes2.dex */
public class mm5 {
    public final String a;
    public final String b;

    public mm5(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static mm5 a(String str, String str2) {
        zh9.e(str, "Name is null or empty");
        zh9.e(str2, "Version is null or empty");
        return new mm5(str, str2);
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }
}
