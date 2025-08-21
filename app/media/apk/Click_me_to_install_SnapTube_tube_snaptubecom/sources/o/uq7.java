package o;
/* loaded from: classes5.dex */
public class uq7 extends tq7 {
    public static Double j(String str) {
        cr3.f(str, "<this>");
        try {
            if (!jv6.b.matches(str)) {
                return null;
            }
            return Double.valueOf(Double.parseDouble(str));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Float k(String str) {
        cr3.f(str, "<this>");
        try {
            if (!jv6.b.matches(str)) {
                return null;
            }
            return Float.valueOf(Float.parseFloat(str));
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
