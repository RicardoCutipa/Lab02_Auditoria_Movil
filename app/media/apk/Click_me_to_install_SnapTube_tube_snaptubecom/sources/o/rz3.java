package o;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import java.util.Locale;
/* loaded from: classes4.dex */
public class rz3 {
    public static String a() {
        return qz3.a();
    }

    public static Locale b(String str) {
        return qz3.b(str);
    }

    public static String c() {
        return qz3.c();
    }

    public static String d(String str) {
        Locale b = b(str);
        if ("zh".equals(str)) {
            String country = b.getCountry();
            if (!country.equalsIgnoreCase("TW") && !country.equalsIgnoreCase("HK") && !country.equalsIgnoreCase("MO")) {
                return "zh-Hans";
            }
            return "zh-Hant";
        }
        return str;
    }

    public static String e() {
        return d(c());
    }

    public static boolean f(String str, String str2) {
        return qz3.f(str, str2);
    }

    public static void g(Activity activity) {
        Resources resources = activity.getBaseContext().getResources();
        Locale locale = resources.getConfiguration().locale;
        Locale b = b(a());
        if (locale != null && b != null && locale.equals(b)) {
            return;
        }
        Configuration configuration = new Configuration();
        configuration.locale = b;
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        try {
            resources.updateConfiguration(configuration, displayMetrics);
            activity.getApplication().getBaseContext().getResources().updateConfiguration(configuration, displayMetrics);
        } catch (Exception e) {
            String str = "updateLanguage failed config: " + configuration + " displayMetrics:" + displayMetrics;
            if (activity.getIntent() != null) {
                str = str + " intent:" + activity.getIntent().toUri(1);
            }
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(str, e));
        }
    }

    public static void h(String str) {
        bo6.K().e(str);
        PhoenixApplication.B().F().s("updateYouTubeLanguage");
        Config.O6("");
        a84.c(str);
    }
}
