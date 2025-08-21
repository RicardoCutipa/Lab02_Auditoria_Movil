package o;

import android.text.TextUtils;
import android.util.Pair;
import net.pubnative.library.request.PubnativeRequest;
/* loaded from: classes4.dex */
public class y59 {
    public static Pair a(String str, String str2) {
        String str3;
        String str4;
        if (c(str2)) {
            str4 = str;
            str3 = str2;
        } else {
            str3 = str;
            str4 = str2;
        }
        if (!b(str)) {
            str2 = str3;
            str = str4;
        }
        return new Pair(str2, str);
    }

    public static boolean b(String str) {
        if (!TextUtils.equals(str, "short") && !TextUtils.equals(str, "medium") && !TextUtils.equals(str, PubnativeRequest.Parameters.LONG)) {
            return false;
        }
        return true;
    }

    public static boolean c(String str) {
        if (!TextUtils.equals(str, "today") && !TextUtils.equals(str, "this_week") && !TextUtils.equals(str, "this_month")) {
            return false;
        }
        return true;
    }
}
