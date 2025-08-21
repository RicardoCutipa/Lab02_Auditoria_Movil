package o;

import java.util.Locale;
/* loaded from: classes3.dex */
public final class a84 {
    public static final a84 a = new a84();
    public static volatile Locale b;

    public static final Locale a() {
        Locale locale;
        Locale locale2 = b;
        if (locale2 == null) {
            a84 a84Var = a;
            synchronized (a84Var) {
                locale = b;
                if (locale == null) {
                    locale = a84Var.b();
                    b = locale;
                }
            }
            return locale;
        }
        return locale2;
    }

    public static final void c(String str) {
        cr3.f(str, "newLanguage");
        b = qz3.b(str);
    }

    public final Locale b() {
        Locale b2 = qz3.b(qz3.a());
        cr3.e(b2, "getLocaleByLanguage(LanguageUtil.getLanguage())");
        return b2;
    }
}
