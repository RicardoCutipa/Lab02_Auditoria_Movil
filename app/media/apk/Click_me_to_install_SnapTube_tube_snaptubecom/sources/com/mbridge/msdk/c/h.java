package com.mbridge.msdk.c;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.al;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class h {
    public static final String a = "h";
    private static volatile h b;
    private static volatile g c;
    private static HashMap<String, k> d = new HashMap<>();

    private h() {
    }

    public static void a(Context context, String str) {
        FastKV fastKV;
        com.mbridge.msdk.foundation.controller.d.a();
        Map<String, Object> map = null;
        try {
            fastKV = new FastKV.Builder(com.mbridge.msdk.foundation.same.b.e.a(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_CONFIG), "mbridge").build();
        } catch (Exception unused) {
            fastKV = null;
        }
        if (fastKV != null) {
            try {
                map = fastKV.getAll();
            } catch (Exception unused2) {
            }
            if (map != null) {
                try {
                    for (String str2 : map.keySet()) {
                        if (str2.startsWith(str + "_")) {
                            d.put(str2, k.g((String) map.get(str2)));
                        }
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            return;
        }
        try {
            Map<String, ?> all = context.getSharedPreferences("mbridge", 0).getAll();
            for (String str3 : all.keySet()) {
                if (str3.startsWith(str + "_")) {
                    d.put(str3, k.g((String) all.get(str3)));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private k i(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = com.mbridge.msdk.foundation.controller.c.m().k();
        }
        String str3 = str + "_" + str2;
        if (d.containsKey(str3)) {
            return d.get(str3);
        }
        k kVar = null;
        try {
            kVar = k.g(com.mbridge.msdk.foundation.a.a.a.a().a(str3));
            d.put(str3, kVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return kVar;
    }

    public final g b(String str) {
        if (c == null) {
            try {
                String a2 = com.mbridge.msdk.foundation.a.a.a.a().a(str);
                if (!TextUtils.isEmpty(a2)) {
                    JSONObject jSONObject = new JSONObject(a2);
                    if (jSONObject.has("b")) {
                        jSONObject.remove("b");
                    }
                    if (jSONObject.has(com.snaptube.player_guide.c.a)) {
                        jSONObject.remove(com.snaptube.player_guide.c.a);
                    }
                    c = g.e(jSONObject.toString());
                    if (c != null) {
                        c.aK();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return c;
    }

    public final String c(String str) {
        com.mbridge.msdk.foundation.a.a.a a2 = com.mbridge.msdk.foundation.a.a.a.a();
        return a2.a("ivreward_" + str);
    }

    public final k d(String str, String str2) {
        k i = i(str, str2);
        if (i != null && i.v() == 0) {
            i.a(1);
        }
        return i;
    }

    public final boolean e(String str, String str2) {
        g b2 = b(str2);
        if (d(str2) && a(str2, 1, str)) {
            new j().a(com.mbridge.msdk.foundation.controller.c.m().c(), str2, com.mbridge.msdk.foundation.controller.c.m().b());
        }
        k d2 = d(str2, str);
        if (b2 != null && d2 != null) {
            long currentTimeMillis = System.currentTimeMillis();
            long i = d2.i() + (b2.as() * 1000);
            if (i > currentTimeMillis) {
                String str3 = a;
                ad.c(str3, "unit setting  nexttime is not ready  [settingNextRequestTime= " + i + " currentTime = " + currentTimeMillis + "]");
                return false;
            }
        }
        ad.c(a, "unit setting timeout or not exists");
        return true;
    }

    public final void f(String str, String str2) {
        com.mbridge.msdk.foundation.a.a.a a2 = com.mbridge.msdk.foundation.a.a.a.a();
        a2.a("ivreward_" + str, str2);
    }

    public final String g(String str) {
        if (str == null) {
            return "";
        }
        try {
            String a2 = com.mbridge.msdk.foundation.a.a.a.a().a(str);
            return a2 == null ? "" : a2;
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            return "";
        }
    }

    public final void h(String str, String str2) {
        try {
            com.mbridge.msdk.foundation.a.a.a a2 = com.mbridge.msdk.foundation.a.a.a.a();
            String a3 = a2.a(str + "_" + str2);
            if (!TextUtils.isEmpty(a3)) {
                JSONObject jSONObject = new JSONObject(a3);
                jSONObject.put("current_time", System.currentTimeMillis());
                a(str, str2, jSONObject.toString());
            }
        } catch (Throwable th) {
            ad.b(a, th.getMessage());
        }
    }

    public final k c(String str, String str2) {
        k d2 = d(str, str2);
        return d2 == null ? k.y() : d2;
    }

    public final void f(String str) {
        try {
            String g = g(str);
            if (TextUtils.isEmpty(g)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(g);
            jSONObject.put("current_time", System.currentTimeMillis());
            g(str, jSONObject.toString());
        } catch (Throwable th) {
            ad.b(a, th.getMessage());
        }
    }

    public final boolean d(String str) {
        g b2 = b(str);
        if (b2 != null) {
            long currentTimeMillis = System.currentTimeMillis();
            long A = b2.A() + (b2.E() * 1000);
            if (A > currentTimeMillis) {
                String str2 = a;
                ad.c(str2, "app setting nexttime is not ready  [settingNextRequestTime= " + A + " currentTime = " + currentTimeMillis + "]");
                return false;
            }
        }
        ad.c(a, "app setting timeout or not exists");
        return true;
    }

    public final void g(String str, String str2) {
        com.mbridge.msdk.foundation.a.a.a.a().a(str, str2);
        c = g.e(str2);
        if (c != null) {
            c.aK();
        }
    }

    public final void e(String str) {
        com.mbridge.msdk.foundation.a.a.a a2 = com.mbridge.msdk.foundation.a.a.a.a();
        a2.c("ivreward_" + str);
    }

    public final k b(String str, String str2) {
        return i(str, str2);
    }

    public static h a() {
        if (b == null) {
            synchronized (h.class) {
                try {
                    if (b == null) {
                        b = new h();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public final g a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return i.a();
            }
            g b2 = b(str);
            return b2 == null ? i.a() : b2;
        } catch (Exception unused) {
            return i.a();
        }
    }

    public final boolean a(String str, int i, String str2) {
        try {
            Context c2 = com.mbridge.msdk.foundation.controller.c.m().c();
            String str3 = str + "_" + i + "_" + str2;
            long currentTimeMillis = System.currentTimeMillis();
            long j = 0;
            long longValue = ((Long) al.a(c2, str3, 0L)).longValue();
            g b2 = b(str);
            if (b2 == null) {
                a();
                b2 = i.a();
            } else {
                j = longValue;
            }
            if (j + (b2.an() * 1000) > currentTimeMillis) {
                return false;
            }
            al.b(c2, str3, Long.valueOf(currentTimeMillis));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return jSONObject2;
        }
        if (jSONObject2 != null && jSONObject2.length() != 0) {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    if ("unitSetting".equals(next) && jSONObject.has("unitSetting")) {
                        JSONArray jSONArray = jSONObject.getJSONArray("unitSetting");
                        jSONArray.put(0, a((JSONObject) jSONArray.get(0), (JSONObject) jSONObject2.getJSONArray("unitSetting").get(0)));
                        jSONObject.put(next, jSONArray);
                    } else {
                        jSONObject.put(next, jSONObject2.opt(next));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return jSONObject;
    }

    public final void a(String str, String str2, String str3) {
        String str4 = str + "_" + str2;
        com.mbridge.msdk.foundation.a.a.a.a().a(str4, str3);
        d.put(str4, k.g(str3));
    }

    public final k a(String str, String str2) {
        k i = i(str, str2);
        return i == null ? k.y() : i;
    }
}
