package o;

import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.ReportPropertyBuilder;
import java.util.Map;
/* loaded from: classes4.dex */
public class zf6 {
    public static boolean a = false;
    public static int b = 5;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                Map<String, ?> all = PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getAll();
                StringBuilder sb = new StringBuilder();
                if (all != null) {
                    int min = Math.min(all.keySet().size(), zf6.b);
                    if (all.keySet().size() < zf6.b) {
                        min = all.keySet().size();
                    }
                    int i = 1;
                    for (String str : all.keySet()) {
                        sb.append(str);
                        i++;
                        if (i > min) {
                            break;
                        }
                        sb.append("|");
                    }
                }
                bo6.K().g(new ReportPropertyBuilder().setEventName("Config").setAction("client_use_config").setProperty("name", sb.toString()).setProperty("resume_from_background", Boolean.valueOf(zf6.a)).setProperty("config_client_receive_time", Long.valueOf(System.currentTimeMillis() - (System.currentTimeMillis() % 3600000))));
            } catch (Exception unused) {
            }
        }
    }

    public static void c(String str, int i, String str2) {
        try {
            nf3 property = new ReportPropertyBuilder().setEventName("Config").setAction("client_receive_config").setProperty("status_code", Integer.valueOf(i)).setProperty("resume_from_background", Boolean.valueOf(a)).setProperty("error", str2).setProperty("config_client_receive_time", Long.valueOf(System.currentTimeMillis() - (System.currentTimeMillis() % 3600000)));
            if (!TextUtils.isEmpty(str)) {
                property.setProperty("name", str);
            }
            bo6.K().g(property);
        } catch (Exception unused) {
        }
    }

    public static void d(String str) {
        try {
            bo6.K().g(new ReportPropertyBuilder().setEventName("Config").setAction("client_request_config").setProperty("scene", str).setProperty("resume_from_background", Boolean.valueOf(a)).setProperty("config_client_request_time", Long.valueOf(System.currentTimeMillis() - (System.currentTimeMillis() % 3600000))));
        } catch (Exception unused) {
        }
    }

    public static void e() {
        o18.h(new a());
    }

    public static void f() {
        a = true;
        e();
    }
}
