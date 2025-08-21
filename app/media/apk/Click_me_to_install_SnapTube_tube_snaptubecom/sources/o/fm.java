package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class fm {
    public static final fm a = new fm();
    public static JSONObject b;
    public static JSONObject c;
    public static String d;
    public static JSONObject e;
    public static JSONObject f;
    public static String g;
    public static long h;
    public static boolean i;
    public static boolean j;
    public static volatile JSONObject k;

    public static final synchronized String A(Context context) {
        String B;
        synchronized (fm.class) {
            cr3.f(context, "context");
            B = a.B(context, "source_type", "Other");
        }
        return B;
    }

    public static /* synthetic */ String C(fm fmVar, Context context, String str, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        return fmVar.B(context, str, str2);
    }

    public static final String D(Context context) {
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            return d2.optString("utm_campaign");
        }
        return null;
    }

    public static final String E(Context context) {
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            return d2.optString("utm_campaign2");
        }
        return null;
    }

    public static final String F(Context context) {
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            return d2.optString("utm_content");
        }
        return null;
    }

    public static final String G(Context context) {
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            return d2.optString("utm_content2");
        }
        return null;
    }

    public static final String H(Context context) {
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            return d2.optString("utm_medium");
        }
        return null;
    }

    public static final String I(Context context) {
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            return d2.optString("utm_medium2");
        }
        return null;
    }

    public static final String J(Context context) {
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            return d2.optString("utm_source2");
        }
        return null;
    }

    public static final String K(Context context) {
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            return d2.optString("utm_term");
        }
        return null;
    }

    public static final String L(Context context) {
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            return d2.optString("utm_term2");
        }
        return null;
    }

    public static final String M(Context context) {
        String str;
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            str = d2.optString("variant");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final boolean N(Context context) {
        cr3.f(context, "context");
        try {
            return TextUtils.equals(D(context), "share_snaptube_apk");
        } catch (JSONException unused) {
            return false;
        }
    }

    public static final boolean P(String str, final JSONObject jSONObject) {
        ProductionEnv.d("ApkUtils", new ProductionEnv.b() { // from class: o.em
            @Override // com.snaptube.util.ProductionEnv.b
            public final String message() {
                String Q;
                Q = fm.Q(jSONObject);
                return Q;
            }
        });
        if (di2.v(str) && jSONObject != null && !TextUtils.isEmpty(jSONObject.toString())) {
            try {
                qk0.a(new File(str), jSONObject.toString());
                return true;
            } catch (Throwable unused) {
                String jSONObject2 = jSONObject.toString();
                ProductionEnv.errorLog("ApkUtils", "setApkCommentV2Param param : " + jSONObject2);
            }
        }
        return false;
    }

    public static final String Q(JSONObject jSONObject) {
        String str;
        if (jSONObject != null) {
            str = jSONObject.toString();
        } else {
            str = null;
        }
        return "setApkCommentV2Param param : " + str;
    }

    public static final boolean b(Context context, String str, String str2, String str3) {
        JSONObject jSONObject;
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 == null) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = pw3.a(d2);
            } catch (Exception e2) {
                ProductionEnv.throwExceptForDebugging("CopyJSONException", e2);
                jSONObject = null;
            }
        }
        if (jSONObject != null) {
            jSONObject.put("share_user", eb8.g(context));
            jSONObject.put("share_count", jSONObject.optInt("share_count") + 1);
            jSONObject.put("vc", vv7.P(context));
            jSONObject.put("random_id", nb6.a());
            jSONObject.put("addeeplink", "");
            if (str2 != null) {
                jSONObject.put("share_apk_from", str2);
            }
            if (str3 != null) {
                jSONObject.put("share_position_source", str3);
            }
            jSONObject.put("utm_campaign", "share_snaptube_apk");
            jSONObject.put("share_type", "snaptube_app");
            jSONObject.put("ad_put_track_url", "");
            jSONObject.put("landing_id", "");
            jSONObject.put("landing_time", (Object) null);
            jSONObject.put("ga_test_id", (Object) null);
            jSONObject.put("custom_test_id", (Object) null);
            jSONObject.put("is_huawei", (Object) null);
            jSONObject.put("utm_content", "{\"source_type\":\"AppShare\",\"mark\":\"NewLink\"}");
        }
        return P(str, jSONObject);
    }

    public static final synchronized JSONObject d(Context context) {
        JSONObject jSONObject;
        String str;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        long j2;
        boolean z;
        synchronized (fm.class) {
            cr3.f(context, "context");
            JSONObject jSONObject4 = b;
            if (jSONObject4 != null) {
                return jSONObject4;
            }
            String e2 = a.e(context);
            if (e2 != null) {
                try {
                    b = new JSONObject(e2);
                } catch (JSONException e3) {
                    fm fmVar = a;
                    b = fmVar.O(e2);
                    fmVar.R("error=" + e3.getMessage() + ",json=" + e2);
                    ProductionEnv.throwExceptForDebugging("ApkUtilException", e3);
                }
                JSONObject jSONObject5 = b;
                String str2 = null;
                if (jSONObject5 != null) {
                    jSONObject = jSONObject5.optJSONObject("track");
                } else {
                    jSONObject = null;
                }
                c = jSONObject;
                if (jSONObject != null) {
                    str = jSONObject.optString("url");
                } else {
                    str = null;
                }
                d = str;
                JSONObject jSONObject6 = c;
                if (jSONObject6 != null) {
                    jSONObject2 = jSONObject6.optJSONObject("extra");
                } else {
                    jSONObject2 = null;
                }
                e = jSONObject2;
                JSONObject jSONObject7 = b;
                if (jSONObject7 != null) {
                    jSONObject3 = jSONObject7.optJSONObject("launch_intent");
                } else {
                    jSONObject3 = null;
                }
                f = jSONObject3;
                if (jSONObject3 != null) {
                    str2 = jSONObject3.optString("intent");
                }
                g = str2;
                JSONObject jSONObject8 = f;
                if (jSONObject8 != null) {
                    j2 = jSONObject8.optLong("delay");
                } else {
                    j2 = 0;
                }
                h = j2;
                JSONObject jSONObject9 = f;
                boolean z2 = false;
                if (jSONObject9 != null) {
                    z = jSONObject9.optBoolean("launch_after_guide");
                } else {
                    z = false;
                }
                i = z;
                JSONObject jSONObject10 = f;
                if (jSONObject10 != null) {
                    z2 = jSONObject10.optBoolean("launch_after_receive_region");
                }
                j = z2;
            }
            return b;
        }
    }

    public static final String k(Context context) {
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            return d2.optString("custom_test_id");
        }
        return null;
    }

    public static final String l(Context context) {
        String str;
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            str = d2.optString("addeeplink");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final String m(Context context) {
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            return d2.optString("ga_test_id");
        }
        return null;
    }

    public static final Boolean n(Context context) {
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            return Boolean.valueOf(d2.optBoolean("is_huawei"));
        }
        return null;
    }

    public static final String o(Context context) {
        String str;
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            str = d2.optString("landing_id");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final String p(Context context) {
        cr3.f(context, "context");
        return C(a, context, "latest_landing_page_host", null, 4, null);
    }

    public static final String q(Context context) {
        cr3.f(context, "context");
        return C(a, context, "latest_landing_page_url", null, 4, null);
    }

    public static final Long r(Context context) {
        Long l;
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            l = Long.valueOf(d2.optLong("landing_time", 0L));
        } else {
            l = null;
        }
        if (l == null || l.longValue() <= 0) {
            return null;
        }
        return l;
    }

    public static final String s(Context context) {
        String str;
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            str = d2.optString("share_apk_from");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final String t(Context context) {
        String str;
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            str = d2.optString("share_arg3");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final int u(Context context) {
        JSONObject d2;
        cr3.f(context, "context");
        if (TextUtils.isEmpty(x(context)) || (d2 = d(context)) == null) {
            return 0;
        }
        return d2.optInt("share_count");
    }

    public static final String v(Context context) {
        String str;
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            str = d2.optString("share_position_source");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final String w(Context context) {
        String str;
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            str = d2.optString("share_type");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final String x(Context context) {
        String str;
        cr3.f(context, "context");
        String g2 = eb8.g(context);
        JSONObject d2 = d(context);
        if (d2 != null) {
            str = d2.optString("share_user");
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        if (TextUtils.equals(g2, str)) {
            return "";
        }
        return str;
    }

    public static final int y(Context context) {
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            return d2.optInt("random_id");
        }
        return 0;
    }

    public static final String z(Context context) {
        String str;
        cr3.f(context, "context");
        JSONObject d2 = d(context);
        if (d2 != null) {
            str = d2.optString("vc");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String B(Context context, String str, String str2) {
        String str3 = null;
        if (k != null) {
            JSONObject jSONObject = k;
            if (jSONObject != null) {
                str3 = jSONObject.optString(str, str2);
            }
            if (str3 != null) {
                return str3;
            }
            return str2;
        }
        String F = F(context);
        if (F != null) {
            try {
                k = new JSONObject(F);
                JSONObject jSONObject2 = k;
                if (jSONObject2 != null) {
                    str3 = jSONObject2.optString(str, str2);
                }
                if (str3 != null) {
                    return str3;
                }
                return str2;
            } catch (Throwable unused) {
                return str2;
            }
        }
        return str2;
    }

    public final JSONObject O(String str) {
        if (wq7.M(str, "{", false, 2, null)) {
            str = str.substring(1);
            cr3.e(str, "this as java.lang.String).substring(startIndex)");
        }
        if (wq7.w(str, "}", false, 2, null)) {
            str = str.substring(0, str.length() - 1);
            cr3.e(str, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        List<String> C0 = StringsKt__StringsKt.C0(str, new String[]{RequestTimeModel.DELIMITER}, false, 0, 6, null);
        if (C0.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str2 : C0) {
            List C02 = StringsKt__StringsKt.C0(str2, new String[]{":"}, false, 0, 6, null);
            if (C02.size() == 2) {
                jSONObject.put((String) C02.get(0), C02.get(1));
            }
        }
        c(jSONObject);
        return jSONObject;
    }

    public final void R(String str) {
        new ReportPropertyBuilder().setEventName("Trigger").setAction("utm_x_json_formatting_failed").setProperty("error", str).reportEvent();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(org.json.JSONObject r6) {
        /*
            r5 = this;
            java.lang.String r0 = "landing_time"
            boolean r1 = r6.has(r0)
            if (r1 == 0) goto L2b
            r1 = 0
            kotlin.Result$a r3 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r3 = r6.get(r0)     // Catch: java.lang.Throwable -> L1e
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L1e
            long r1 = java.lang.Long.parseLong(r3)     // Catch: java.lang.Throwable -> L1e
            o.dd8 r3 = o.dd8.a     // Catch: java.lang.Throwable -> L1e
            kotlin.Result.m508constructorimpl(r3)     // Catch: java.lang.Throwable -> L1e
            goto L28
        L1e:
            r3 = move-exception
            kotlin.Result$a r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.c.a(r3)
            kotlin.Result.m508constructorimpl(r3)
        L28:
            r6.put(r0, r1)
        L2b:
            java.lang.String r0 = "is_huawei"
            boolean r1 = r6.has(r0)
            r2 = 0
            if (r1 == 0) goto L58
            kotlin.Result$a r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r1 = r6.get(r0)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L4a
            boolean r1 = java.lang.Boolean.parseBoolean(r1)     // Catch: java.lang.Throwable -> L4a
            o.dd8 r3 = o.dd8.a     // Catch: java.lang.Throwable -> L48
            kotlin.Result.m508constructorimpl(r3)     // Catch: java.lang.Throwable -> L48
            goto L55
        L48:
            r3 = move-exception
            goto L4c
        L4a:
            r3 = move-exception
            r1 = 0
        L4c:
            kotlin.Result$a r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.c.a(r3)
            kotlin.Result.m508constructorimpl(r3)
        L55:
            r6.put(r0, r1)
        L58:
            java.lang.String r0 = "share_count"
            boolean r1 = r6.has(r0)
            if (r1 == 0) goto L84
            kotlin.Result$a r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L76
            java.lang.Object r1 = r6.get(r0)     // Catch: java.lang.Throwable -> L76
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L76
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Throwable -> L76
            o.dd8 r3 = o.dd8.a     // Catch: java.lang.Throwable -> L74
            kotlin.Result.m508constructorimpl(r3)     // Catch: java.lang.Throwable -> L74
            goto L81
        L74:
            r3 = move-exception
            goto L78
        L76:
            r3 = move-exception
            r1 = 0
        L78:
            kotlin.Result$a r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.c.a(r3)
            kotlin.Result.m508constructorimpl(r3)
        L81:
            r6.put(r0, r1)
        L84:
            java.lang.String r0 = "random_id"
            boolean r1 = r6.has(r0)
            if (r1 == 0) goto Lad
            kotlin.Result$a r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> La0
            java.lang.Object r1 = r6.get(r0)     // Catch: java.lang.Throwable -> La0
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> La0
            int r2 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Throwable -> La0
            o.dd8 r1 = o.dd8.a     // Catch: java.lang.Throwable -> La0
            kotlin.Result.m508constructorimpl(r1)     // Catch: java.lang.Throwable -> La0
            goto Laa
        La0:
            r1 = move-exception
            kotlin.Result$a r3 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.c.a(r1)
            kotlin.Result.m508constructorimpl(r1)
        Laa:
            r6.put(r0, r2)
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.fm.c(org.json.JSONObject):void");
    }

    public final String e(Context context) {
        try {
            return mk0.a(new File(context.getApplicationInfo().sourceDir));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public final boolean f() {
        return j;
    }

    public final long g() {
        return h;
    }

    public final String h() {
        return g;
    }

    public final JSONObject i() {
        return e;
    }

    public final String j() {
        return d;
    }
}
