package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class b1 {
    public static int a = 504;
    static boolean b = false;
    public static String c = null;
    public static String d = "";
    private static long e;
    private static Context f;

    public static void a(Context context, String str) {
        a(context, str, null);
    }

    public static synchronized String b() {
        String str;
        synchronized (b1.class) {
            try {
                if (TextUtils.isEmpty(d)) {
                    d = (String) com.pgl.ssdk.ces.a.meta(303, f, null);
                }
                str = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static void c() {
        Context context = f;
        if (context != null) {
            a = 102;
            o0.b(new c1(context, null));
            com.pgl.ssdk.ces.b.h().a();
            x.a();
        }
    }

    public static void a(Context context, String str, d1 d1Var) {
        if (f == null) {
            f = context;
        }
        int i = a;
        if (i == 102 || i == 202 || i == 200) {
            return;
        }
        e = System.currentTimeMillis();
        b = false;
        c = str;
        a = 102;
        o0.b(new c1(context, d1Var));
    }

    public static synchronized Object a(byte[] bArr) {
        synchronized (b1.class) {
            if (bArr != null) {
                return com.pgl.ssdk.ces.a.meta(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE, f, bArr);
            }
            return null;
        }
    }

    public static String a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("os", "Android");
            jSONObject.put("version", "6.4.0.0.overseas-rc.5");
            String str = d;
            if (str != null && str.length() > 0) {
                jSONObject.put("token_id", d);
            } else {
                jSONObject.put("token_id", b());
            }
            jSONObject.put("code", a);
            return Base64.encodeToString(jSONObject.toString().getBytes(), 2);
        } catch (Throwable unused) {
            r0.a("getGrilock Error");
            return "";
        }
    }
}
