package o;

import android.content.Context;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes5.dex */
public class rh6 implements of3 {
    public static SimpleDateFormat d;
    public final Map a = new HashMap();
    public String b;
    public Class c;

    public JSONObject a() {
        return new JSONObject(this.a);
    }

    public String b() {
        return this.b;
    }

    public final synchronized String c(Date date) {
        try {
            if (d == null) {
                d = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS", Locale.US);
            }
        } catch (Throwable th) {
            throw th;
        }
        return d.format(date);
    }

    public void d(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (this.c == null) {
                this.c = applicationContext.getClassLoader().loadClass("com.sensorsdata.analytics.android.sdk.SensorsDataAPI");
            }
            this.c.getMethod("track", String.class, JSONObject.class).invoke(this.c.getMethod("sharedInstance", Context.class).invoke(null, applicationContext), b(), a());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public of3 e(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a.put("action", str);
        }
        return this;
    }

    public of3 f(String str) {
        this.b = str;
        return this;
    }

    public of3 g(String str, Object obj) {
        if (obj == null) {
            return this;
        }
        if (obj instanceof Date) {
            try {
                obj = c((Date) obj);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        this.a.put(str, obj);
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("event name = " + b());
        sb.append(", action = " + this.a.get("action") + "\n");
        for (String str : this.a.keySet()) {
            if (!TextUtils.equals(str, "action")) {
                String obj = this.a.get(str).toString();
                sb.append(str + "=" + obj + ", ");
            }
        }
        return sb.toString();
    }
}
