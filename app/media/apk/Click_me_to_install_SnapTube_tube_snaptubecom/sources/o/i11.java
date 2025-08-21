package o;

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.share.request.SharelinkResponse;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Locale;
/* loaded from: classes4.dex */
public class i11 implements c87 {
    public static String c(String str) {
        int indexOf;
        int i;
        if (TextUtils.isEmpty(str) || (indexOf = str.indexOf("channel/")) < 0 || (i = indexOf + 8) >= str.length()) {
            return "";
        }
        int indexOf2 = str.indexOf("/", i);
        if (indexOf2 < 0) {
            return str.substring(i);
        }
        return str.substring(i, indexOf2);
    }

    public static String e(String str, String str2, String str3) {
        if (TextUtils.equals(str, "change_log")) {
            if (TextUtils.isEmpty(str2)) {
                return "";
            }
            return PhoenixApplication.y().getString(R.string.share_snaptube_from_changelog) + " " + vv7.Q(PhoenixApplication.y()) + " " + PhoenixApplication.y().getString(R.string.change_log_feature_title) + " " + str2;
        } else if (TextUtils.isEmpty(str3)) {
            return "";
        } else {
            return str3;
        }
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return Uri.parse(str).getQueryParameter("list");
    }

    public static String h(String str) {
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0);
        if (j(str)) {
            return sharedPreferences.getString("key.share_channel_url_format", "");
        }
        if (k(str)) {
            return sharedPreferences.getString("key.share_playlist_url_format", "");
        }
        return sharedPreferences.getString("key.share_video_url_format", "https://www.snaptubeapp.com/watch?v=%s");
    }

    public static String i(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return hb9.k(str);
    }

    public static boolean j(String str) {
        if (!TextUtils.isEmpty(str) && str.contains("/channel/")) {
            return true;
        }
        return false;
    }

    public static boolean k(String str) {
        if (!TextUtils.isEmpty(str) && str.contains("/playlist?list=")) {
            return true;
        }
        return false;
    }

    @Override // o.c87
    public rx.c a(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9) {
        return b(str, str2, str3, str4, i, str5, str6, str7, str8, null, null, str9, true);
    }

    @Override // o.c87
    public rx.c b(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z) {
        String g = g(str2, str3);
        return rx.c.O(new SharelinkResponse(g, e(str5, g, str4)));
    }

    public final String d(String str) {
        if (j(str)) {
            return c(str);
        }
        if (k(str)) {
            return f(str);
        }
        return i(str);
    }

    public final String g(String str, String str2) {
        if (!"watch_video".equals(str)) {
            return str2;
        }
        String h = h(str2);
        if (TextUtils.isEmpty(h)) {
            return str2;
        }
        String d = d(str2);
        if (TextUtils.isEmpty(d)) {
            return str2;
        }
        return String.format(Locale.US, h, d);
    }
}
