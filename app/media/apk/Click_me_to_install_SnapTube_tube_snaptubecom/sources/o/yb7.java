package o;

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.dataadapter.utils.YtbUtil;
import com.wandoujia.base.config.GlobalConfig;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public class yb7 {
    public static int a() {
        return b().getInt("key_bucket_id", -1);
    }

    public static SharedPreferences b() {
        return GlobalConfig.getAppContext().getSharedPreferences(fk5.a, 0);
    }

    public static String c(String str) {
        try {
            String host = Uri.parse(str).getHost();
            if (TextUtils.isEmpty(host)) {
                return str;
            }
            int lastIndexOf = host.lastIndexOf(46);
            if (lastIndexOf == -1) {
                return host;
            }
            int lastIndexOf2 = host.lastIndexOf(46, lastIndexOf - 1);
            if (lastIndexOf2 == -1) {
                return host;
            }
            return host.substring(lastIndexOf2 + 1);
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String c = c(str);
        if (!TextUtils.equals(c, YtbUtil.YOUTUBE_COM) && !TextUtils.equals(c, YtbUtil.YOUTU_BE)) {
            return false;
        }
        return true;
    }

    public static boolean e(String str) {
        if (!d(str) || a() == 0) {
            return false;
        }
        if (System.currentTimeMillis() - b().getLong("last_live_chat_time", -1L) < TimeUnit.DAYS.toMillis(GlobalConfig.getDisableLiveChatSampleDays())) {
            return false;
        }
        return !GlobalConfig.isExtractReportSampleDisabled();
    }
}
