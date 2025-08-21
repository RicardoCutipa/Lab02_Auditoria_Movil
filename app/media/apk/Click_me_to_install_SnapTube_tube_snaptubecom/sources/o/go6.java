package o;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.SensorOnlineConfig;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class go6 {
    public static final String a = "go6";
    public static ConcurrentHashMap b = new ConcurrentHashMap();
    public static SharedPreferences.OnSharedPreferenceChangeListener c = new d();

    /* loaded from: classes4.dex */
    public class b implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Callable {
        public final /* synthetic */ SharedPreferences a;

        public c(SharedPreferences sharedPreferences) {
            this.a = sharedPreferences;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            gn6.g("config");
            go6.m(this.a);
            return null;
        }
    }

    /* loaded from: classes4.dex */
    public class d implements SharedPreferences.OnSharedPreferenceChangeListener {
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (TextUtils.equals("_version", str)) {
                go6.c(sharedPreferences);
            }
        }
    }

    public static void c(SharedPreferences sharedPreferences) {
        rx.c.K(new c(sharedPreferences)).x0(pu6.d()).s0(new a(), new b());
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str + ".*";
    }

    public static String e(SensorOnlineConfig.Event event) {
        if (event == null) {
            return null;
        }
        return f(event.eventName, event.action);
    }

    public static String f(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return str + "." + str2;
        }
        return null;
    }

    public static String g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str2 == null) {
            str2 = "*";
        }
        return str + "." + str2;
    }

    public static void h() {
        SharedPreferences sharedPreferences = PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        sharedPreferences.registerOnSharedPreferenceChangeListener(c);
        c(sharedPreferences);
    }

    public static boolean i(String str, String str2) {
        String g = g(str, str2);
        if (TextUtils.isEmpty(g)) {
            return false;
        }
        if (b.containsKey(g)) {
            return ((SensorOnlineConfig.Event) b.get(g)).enabled;
        }
        String d2 = d(str);
        if (TextUtils.isEmpty(d2) || !b.containsKey(d2)) {
            return false;
        }
        return ((SensorOnlineConfig.Event) b.get(d2)).enabled;
    }

    public static boolean j(nf3 nf3Var) {
        return i(nf3Var.getEventName(), nf3Var.getAction());
    }

    public static void k(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject2.put(next, jSONObject.get(next));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void l(String str, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(str);
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (jSONObject.has(next)) {
                    Object obj = jSONObject2.get(next);
                    Object obj2 = jSONObject.get(next);
                    if (obj2 instanceof Date) {
                        obj2 = obj2.toString();
                    }
                    if (obj2.equals(obj)) {
                        jSONObject.remove(next);
                    }
                }
            }
        } catch (AssertionError e) {
            ProductionEnv.errorLog(a, e);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public static void m(SharedPreferences sharedPreferences) {
        SensorOnlineConfig sensorOnlineConfig;
        SensorOnlineConfig.Event[] eventArr;
        String string = sharedPreferences.getString("key.sensor-realtime", "");
        if (TextUtils.isEmpty(string)) {
            ProductionEnv.debugLog(a, "data from sharePreferences null");
            return;
        }
        try {
            sensorOnlineConfig = (SensorOnlineConfig) d03.b(string, SensorOnlineConfig.class);
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging("Gson format failed:" + string, th);
            sensorOnlineConfig = null;
        }
        if (sensorOnlineConfig != null && sensorOnlineConfig.events != null) {
            b.clear();
            for (SensorOnlineConfig.Event event : sensorOnlineConfig.events) {
                if (event != null) {
                    String e = e(event);
                    if (!TextUtils.isEmpty(e)) {
                        b.put(e, event);
                    }
                }
            }
            for (String str : b.keySet()) {
                ProductionEnv.debugLog(a, ((SensorOnlineConfig.Event) b.get(str)).toString());
            }
        }
    }

    /* loaded from: classes4.dex */
    public class a implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(Void r1) {
        }
    }
}
