package o;

import android.text.TextUtils;
import net.pubnative.library.request.PubnativeRequest;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class fx6 {
    public static String a(String str) {
        if (TextUtils.equals(str, "today")) {
            return "d";
        }
        if (TextUtils.equals(str, "this_week")) {
            return "w";
        }
        if (TextUtils.equals(str, "this_month")) {
            return "m";
        }
        return null;
    }

    public static int b(String str) {
        if (TextUtils.equals(str, "today")) {
            return 2;
        }
        if (TextUtils.equals(str, "this_week")) {
            return 3;
        }
        if (TextUtils.equals(str, "this_month")) {
            return 4;
        }
        return 0;
    }

    public static int c(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1078030475:
                if (str.equals("medium")) {
                    c = 0;
                    break;
                }
                break;
            case 3327612:
                if (str.equals(PubnativeRequest.Parameters.LONG)) {
                    c = 1;
                    break;
                }
                break;
            case 109413500:
                if (str.equals("short")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 3;
            case 1:
                return 2;
            case 2:
                return 1;
            default:
                return 0;
        }
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str).optString("filter");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str).optString("sp");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean f(String str) {
        if (!TextUtils.isEmpty(str) && !g(str)) {
            return false;
        }
        return true;
    }

    public static boolean g(String str) {
        return TextUtils.equals(str, "none");
    }

    public static String h(String str) {
        if ("videos".equals(str)) {
            return "search_videos";
        }
        if ("playlists".equals(str)) {
            return "search_playlists";
        }
        if ("channels".equals(str)) {
            return "search_users";
        }
        if ("all".equals(str)) {
            return "search_all";
        }
        throw new RuntimeException("Unsupported searchType: " + str);
    }

    public static int i(String str) {
        if ("videos".equals(str)) {
            return 1;
        }
        if ("playlists".equals(str)) {
            return 3;
        }
        if ("channels".equals(str)) {
            return 2;
        }
        if ("all".equals(str)) {
            return 0;
        }
        throw new RuntimeException("Unsupported searchType: " + str);
    }
}
