package o;

import java.util.Locale;
/* loaded from: classes5.dex */
public abstract class oe9 {
    public static final String a(char c) {
        String valueOf = String.valueOf(c);
        cr3.d(valueOf, "null cannot be cast to non-null type java.lang.String");
        Locale locale = Locale.ROOT;
        String upperCase = valueOf.toUpperCase(locale);
        cr3.e(upperCase, "toUpperCase(...)");
        if (upperCase.length() > 1) {
            if (c != 329) {
                char charAt = upperCase.charAt(0);
                cr3.d(upperCase, "null cannot be cast to non-null type java.lang.String");
                String substring = upperCase.substring(1);
                cr3.e(substring, "substring(...)");
                cr3.d(substring, "null cannot be cast to non-null type java.lang.String");
                String lowerCase = substring.toLowerCase(locale);
                cr3.e(lowerCase, "toLowerCase(...)");
                return charAt + lowerCase;
            }
            return upperCase;
        }
        return String.valueOf(Character.toTitleCase(c));
    }
}
