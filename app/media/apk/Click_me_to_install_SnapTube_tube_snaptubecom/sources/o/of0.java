package o;

import kotlin.text.Regex;
/* loaded from: classes3.dex */
public abstract class of0 {
    public static final Regex a = new Regex("^http.+/.+[\\\\.][^/\\d]+$");
    public static final Regex b = new Regex("[0-9a-fA-F]{16,32}");
    public static final Regex c = new Regex("(?!.*[/]).+(?=[\\\\.].*)");
    public static final Regex d = new Regex("[^\\\\.]+$");
    public static final Regex e = new Regex(".*[\\\\.][\\S]+");
    public static final Regex f = new Regex("^[^?]+");

    public static final String a(String str) {
        String value;
        qi4 find$default;
        String value2;
        String d2;
        cr3.f(str, "<this>");
        qi4 find$default2 = Regex.find$default(e, str, 0, 2, null);
        if (find$default2 == null || (value = find$default2.getValue()) == null || (find$default = Regex.find$default(c, value, 0, 2, null)) == null || (value2 = find$default.getValue()) == null || (d2 = d(value2)) == null) {
            return "";
        }
        return d2;
    }

    public static final String b(String str) {
        String value;
        qi4 find$default;
        String value2;
        cr3.f(str, "<this>");
        qi4 find$default2 = Regex.find$default(e, str, 0, 2, null);
        if (find$default2 == null || (value = find$default2.getValue()) == null || (find$default = Regex.find$default(d, value, 0, 2, null)) == null || (value2 = find$default.getValue()) == null) {
            return "";
        }
        return value2;
    }

    public static final String c(String str) {
        cr3.f(str, "<this>");
        qi4 find$default = Regex.find$default(f, str, 0, 2, null);
        if (find$default == null) {
            return null;
        }
        return find$default.getValue();
    }

    public static final String d(String str) {
        cr3.f(str, "<this>");
        if (!b.matches(str)) {
            String e2 = ng4.e(str);
            cr3.e(e2, "md5Digest(this)");
            return e2;
        }
        return str;
    }
}
