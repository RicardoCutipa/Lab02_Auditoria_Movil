package o;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
/* loaded from: classes3.dex */
public class ab2 {
    public static String a(String str, Context context) {
        if (!hb9.B(str) && !d(str, context)) {
            return str;
        }
        if (TextUtils.equals(c(str), "player")) {
            return str;
        }
        return Uri.parse(str).buildUpon().appendQueryParameter("extract_from", "player").build().toString();
    }

    public static String b(Uri uri) {
        return uri.getQueryParameter("extract_from");
    }

    public static String c(String str) {
        return b(Uri.parse(str));
    }

    public static boolean d(String str, Context context) {
        return gm3.d().g().d(str, context);
    }

    public static String e(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String queryParameter = Uri.parse(str).getQueryParameter(str2);
            if (queryParameter == null) {
                queryParameter = "";
            }
            String str3 = "&" + str2 + "=" + queryParameter;
            if (!str.contains(str3)) {
                str3 = str2 + "=" + queryParameter;
            }
            String replace = str.replace(str3, "");
            if (replace.endsWith("?")) {
                return replace.replace("?", "");
            }
            return replace;
        }
        return str;
    }
}
