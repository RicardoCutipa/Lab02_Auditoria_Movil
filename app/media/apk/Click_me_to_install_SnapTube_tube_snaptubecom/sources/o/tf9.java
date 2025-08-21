package o;

import android.os.Build;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public abstract class tf9 {
    public static String a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    public static String b() {
        return "Android";
    }

    public static String c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    public static JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        sg9.h(jSONObject, "deviceType", a());
        sg9.h(jSONObject, "osVersion", c());
        sg9.h(jSONObject, "os", b());
        return jSONObject;
    }
}
