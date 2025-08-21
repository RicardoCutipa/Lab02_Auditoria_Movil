package o;

import android.text.TextUtils;
/* loaded from: classes4.dex */
public class qj7 {
    public static String a(String str) {
        int lastIndexOf;
        if (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf(".")) < 0 || lastIndexOf >= str.length() - 1) {
            return "";
        }
        String upperCase = str.substring(lastIndexOf + 1).toUpperCase();
        if (".spf".regionMatches(true, 1, upperCase, 0, upperCase.length())) {
            int i = lastIndexOf - 1;
            int lastIndexOf2 = str.lastIndexOf(".", i);
            if (lastIndexOf2 < 0 || lastIndexOf2 >= i) {
                return "";
            }
            return str.substring(lastIndexOf2 + 1, lastIndexOf).toUpperCase();
        }
        return upperCase;
    }
}
