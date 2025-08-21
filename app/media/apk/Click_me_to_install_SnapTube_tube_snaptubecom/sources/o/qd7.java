package o;

import android.net.Uri;
/* loaded from: classes3.dex */
public class qd7 {
    public static boolean a(String str) {
        Uri parse;
        if (str == null) {
            return false;
        }
        try {
            parse = Uri.parse(str);
        } catch (Exception unused) {
        }
        if (parse.getHost() == null || !parse.getHost().contains("facebook.com")) {
            return false;
        }
        return true;
    }
}
