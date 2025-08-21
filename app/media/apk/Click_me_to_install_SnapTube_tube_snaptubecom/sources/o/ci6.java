package o;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.config.GlobalConfig;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import o.m73;
/* loaded from: classes4.dex */
public class ci6 {
    public static volatile String a;
    public static volatile String b;
    public static volatile String c;
    public static volatile String d;
    public static volatile String e;
    public static volatile String f;
    public static volatile String g;

    public static m73 a(m73 m73Var) {
        int i;
        if (m73Var == null) {
            return null;
        }
        if (m73Var.j() && (m73Var.d().endsWith("recommend/video") || TextUtils.equals("analytics.snaptube.app", m73Var.i()))) {
            i = 3;
        } else {
            i = 1;
        }
        Map e2 = e(i);
        m73.a k = m73Var.k();
        for (Map.Entry entry : e2.entrySet()) {
            k.N((String) entry.getKey(), (String) entry.getValue());
        }
        return k.f();
    }

    public static m73 b(m73 m73Var) {
        if (m73Var == null) {
            return null;
        }
        g(PhoenixApplication.y());
        return m73Var.k().N("ch", b).f();
    }

    public static String c(String str) {
        try {
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            for (Map.Entry entry : e(1).entrySet()) {
                if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                    buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
            }
            return buildUpon.build().toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public static String d() {
        String str = "";
        for (Map.Entry<String, String> entry : PluginId.getPluginCurrentVersionMap().entrySet()) {
            str = str + entry.getKey() + "/" + entry.getValue() + " ";
        }
        return str;
    }

    public static Map e(int i) {
        Context y = PhoenixApplication.y();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i == 0) {
            return linkedHashMap;
        }
        g(y);
        if ((i & 1) == 1) {
            linkedHashMap.put("v", c);
            linkedHashMap.put("vc", d);
            linkedHashMap.put("u", e);
            linkedHashMap.put("ch", a);
            linkedHashMap.put("last_ch", b);
            linkedHashMap.put("pn", y.getPackageName());
            linkedHashMap.put(GuardianManager.LANG, rz3.a());
            linkedHashMap.put("region", i56.c(y));
            linkedHashMap.put("networkCountryIso", vv7.C(y));
            linkedHashMap.put("locale", Locale.getDefault().getLanguage() + "_" + Locale.getDefault().getCountry());
            linkedHashMap.put("apiVersion", "12");
            linkedHashMap.put("installDays", bw2.d());
            linkedHashMap.put("lastInstallDays", bw2.f());
            linkedHashMap.put("random_id", String.valueOf(Config.x1()));
            linkedHashMap.put("ytb", String.valueOf(true));
            linkedHashMap.put("bucket", String.valueOf(Config.s()));
            linkedHashMap.put("os", String.valueOf(Build.VERSION.SDK_INT));
            linkedHashMap.put("gaid", GlobalConfig.getGAID());
            linkedHashMap.put("cpu_abi", g);
            f = PhoenixApplication.B().z();
            if (!TextUtils.isEmpty(f)) {
                linkedHashMap.put("uid", f);
            }
            int h0 = Config.h0();
            if (h0 > 0) {
                linkedHashMap.put("install_vc", String.valueOf(h0));
            }
        }
        if ((i & 2) == 2) {
            linkedHashMap.put("local_time", rd1.f());
            linkedHashMap.put("local_timezone", rd1.g());
        }
        if (Config.Q6()) {
            linkedHashMap.put("debug", "true");
        }
        return linkedHashMap;
    }

    public static boolean f() {
        if (c != null && d != null && e != null) {
            return true;
        }
        return false;
    }

    public static void g(Context context) {
        if (!f()) {
            synchronized (ci6.class) {
                try {
                    if (!f()) {
                        c = vv7.Q(context);
                        d = String.valueOf(vv7.P(context));
                        e = eb8.g(context);
                        a = Config.T();
                        b = Config.u0();
                        g = vv7.g("_");
                    }
                } finally {
                }
            }
        }
    }
}
