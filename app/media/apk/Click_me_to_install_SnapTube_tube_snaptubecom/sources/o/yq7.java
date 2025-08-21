package o;

import java.util.NoSuchElementException;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes5.dex */
public class yq7 extends xq7 {
    public static String b1(String str, int i) {
        cr3.f(str, "<this>");
        if (i >= 0) {
            String substring = str.substring(tb6.g(i, str.length()));
            cr3.e(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    public static String c1(String str, int i) {
        cr3.f(str, "<this>");
        if (i >= 0) {
            return f1(str, tb6.c(str.length() - i, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    public static char d1(CharSequence charSequence) {
        cr3.f(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(StringsKt__StringsKt.W(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static char e1(CharSequence charSequence) {
        cr3.f(charSequence, "<this>");
        int length = charSequence.length();
        if (length != 0) {
            if (length == 1) {
                return charSequence.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static String f1(String str, int i) {
        cr3.f(str, "<this>");
        if (i >= 0) {
            String substring = str.substring(0, tb6.g(i, str.length()));
            cr3.e(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }
}
