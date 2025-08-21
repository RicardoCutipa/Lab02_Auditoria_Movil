package o;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes4.dex */
public class l7 {
    public static final Set a = new HashSet();
    public static final Set b = new HashSet();

    static {
        h();
        g();
    }

    public static boolean a() {
        if (b() && c().getBoolean("key.enable_ad_block", true)) {
            return true;
        }
        return false;
    }

    public static boolean b() {
        return GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean("key.enable_ad_block", true);
    }

    public static SharedPreferences c() {
        return GlobalConfig.getAppContext().getSharedPreferences("ad_blocker", 0);
    }

    public static boolean d(String str) {
        return f(str, b);
    }

    public static boolean e(String str) {
        return f(str, a);
    }

    public static boolean f(String str, Set set) {
        if (!TextUtils.isEmpty(str) && set != null) {
            try {
                String a2 = aj8.a(str);
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    if (a2.contains((String) it2.next())) {
                        return true;
                    }
                }
                return false;
            } catch (URISyntaxException e) {
                ProductionEnv.throwExceptForDebugging(e);
                return false;
            }
        }
        return false;
    }

    public static void g() {
        i(b, "key.ad_block_blacklist", null);
    }

    public static void h() {
        i(a, "key.ad_block_whitelist", "youtube.com,snaptube.in,snaptubeapp.com,hello-game.cn");
    }

    public static void i(Set set, String str, String str2) {
        String string = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString(str, str2);
        if (!TextUtils.isEmpty(string)) {
            set.addAll(Arrays.asList(string.split(RequestTimeModel.DELIMITER)));
        }
    }
}
