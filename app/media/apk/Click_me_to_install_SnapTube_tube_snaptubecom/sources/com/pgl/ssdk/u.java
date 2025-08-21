package com.pgl.ssdk;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.mozilla.javascript.Token;
/* loaded from: classes3.dex */
public class u {
    private static String a;
    private static long[][] b;
    private static String c;

    /* loaded from: classes3.dex */
    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(u.c)) {
                String unused = u.c = u.b();
                u0.b(x.b(), "romtype", u.c);
            }
        }
    }

    public static /* synthetic */ String b() {
        return d();
    }

    public static JSONArray[] c(Context context) {
        if (b == null) {
            b = (long[][]) com.pgl.ssdk.ces.a.meta(Token.SETCONSTVAR, context, null);
        }
        long[][] jArr = b;
        if (jArr != null && jArr.length == 2) {
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            long[][] jArr2 = b;
            long[] jArr3 = jArr2[0];
            long[] jArr4 = jArr2[1];
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            for (int i = 0; i < jArr3.length; i++) {
                try {
                    jSONArray.put(i, currentTimeMillis - jArr3[i]);
                    jSONArray2.put(i, currentTimeMillis - jArr4[i]);
                } catch (JSONException unused) {
                }
            }
            return new JSONArray[]{jSONArray, jSONArray2};
        }
        b = null;
        return null;
    }

    public static boolean d(Context context) {
        Object meta = com.pgl.ssdk.ces.a.meta(Token.CONST, context, null);
        if (meta instanceof Boolean) {
            return ((Boolean) meta).booleanValue();
        }
        return false;
    }

    public static int e() {
        return ((Integer) com.pgl.ssdk.ces.a.meta(Token.COMMENT, null, null)).intValue();
    }

    public static boolean b(Context context) {
        Object meta = com.pgl.ssdk.ces.a.meta(Token.SETCONST, context, null);
        if (meta instanceof Boolean) {
            return ((Boolean) meta).booleanValue();
        }
        return false;
    }

    public static String a(Context context) {
        String str = a;
        if (str != null) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            a = Settings.Global.getString(context.getContentResolver(), "boot_count");
        } else {
            a = "lowapi";
        }
        return a;
    }

    private static String d() {
        return (b("com.samsung.android.knox.SemPersonaManager") || b("com.samsung.android.knoxguard.KnoxGuardManager")) ? "samsung" : (b("androidhnext.Manifest") || b("androidhnext.R")) ? "honor" : (b("androidhwext.Manifest") || b("androidhwext.R")) ? "huawei" : (b("oppo.Manifest") || b("oppo.R") || b("oplus.Manifest") || b("oplus.R") || b("com.oneplus.Manifest") || b("com.oneplus.R")) ? "oppo" : (b("vivo.Manifest") || b("vivo.R")) ? "vivo" : (b("miui.Manifest") || b("miui.R") || b("miui.os.Build")) ? "xiaomi" : (b("lineageos.platform.Manifest") || b("lineageos.platform.R")) ? "lineage" : c("/system/framework/com.motorola.motosignature.jar") ? "moto" : (c("/system/framework/transsion-framework.jar") || c("/system/framework/transsion-services.jar")) ? "transsion" : "other";
    }

    private static boolean b(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean c(String str) {
        try {
            return new File(str).exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String c() {
        if (!TextUtils.isEmpty(c)) {
            return c;
        }
        String a2 = u0.a(x.b(), "romtype", (String) null);
        c = a2;
        if (!TextUtils.isEmpty(a2)) {
            return c;
        }
        o0.b(new a());
        return "";
    }
}
