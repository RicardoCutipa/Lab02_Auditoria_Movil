package com.bytedance.sdk.openadsdk.multipro.Zd;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.bTk.EW.bTk;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.seu;
import java.util.HashSet;
import net.pubnative.library.request.PubnativeRequest;
/* loaded from: classes.dex */
public class EW {
    public static HashSet<String> EW = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.multipro.Zd.EW.1
        {
            add("app_id");
            add("global_coppa");
            add("tt_gdpr");
            add("global_ccpa");
            add(PubnativeRequest.Parameters.KEYWORDS);
            add("extra_data");
            add("sdk_app_sha1");
            add("uuid");
            add("android_system_ua");
            add("sdk_local_web_ua");
            add("sdk_local_rom_info");
        }
    };

    public static boolean EW() {
        if (PS.EW() == null) {
            ypP.NP("The context of SPHelper is null, please initialize sdk in main process");
            return false;
        }
        return true;
    }

    private static bTk NP() {
        try {
            if (EW()) {
                return com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(PS.EW());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String Zd() {
        return com.bytedance.sdk.openadsdk.multipro.Zd.NP + "/t_sp/";
    }

    private static Context lc() {
        return PS.EW();
    }

    public static synchronized void EW(String str, String str2, Boolean bool) {
        synchronized (EW.class) {
            if (EW()) {
                try {
                    if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                        NP.EW(lc(), str, str2, bool);
                        return;
                    }
                    bTk NP = NP();
                    if (NP != null) {
                        Uri parse = Uri.parse(Zd() + "boolean/" + str2 + NP(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", bool);
                        NP.EW(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    private static String NP(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return "?sp_file_name=".concat(String.valueOf(str));
    }

    public static String NP(String str, String str2, String str3) {
        if (EW()) {
            if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                return EW(lc(), str, str2, str3);
            }
            bTk NP = NP();
            if (NP != null) {
                String EW2 = NP.EW(Uri.parse(Zd() + "string/" + str2 + NP(str)));
                if (EW2 != null && !EW2.equals("null")) {
                    return EW2;
                }
            }
            return str3;
        }
        return str3;
    }

    public static void NP(String str, String str2) {
        if (EW()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                    NP.NP(lc(), str, str2);
                    return;
                }
                bTk NP = NP();
                if (NP != null) {
                    NP.EW(Uri.parse(Zd() + "long/" + str2 + NP(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void EW(String str, String str2, String str3) {
        synchronized (EW.class) {
            if (EW()) {
                try {
                    if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                        NP.EW(lc(), str, str2, str3);
                        return;
                    }
                    bTk NP = NP();
                    if (NP != null) {
                        Uri parse = Uri.parse(Zd() + "string/" + str2 + NP(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", str3);
                        NP.EW(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static synchronized void EW(String str, String str2, Integer num) {
        synchronized (EW.class) {
            if (EW()) {
                try {
                    if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                        NP.EW(lc(), str, str2, num);
                        return;
                    }
                    bTk NP = NP();
                    if (NP != null) {
                        Uri parse = Uri.parse(Zd() + "int/" + str2 + NP(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", num);
                        NP.EW(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static synchronized void EW(String str, String str2, Long l) {
        synchronized (EW.class) {
            if (EW()) {
                try {
                    if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                        NP.EW(lc(), str, str2, l);
                        return;
                    }
                    bTk NP = NP();
                    if (NP != null) {
                        Uri parse = Uri.parse(Zd() + "long/" + str2 + NP(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", l);
                        NP.EW(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static synchronized void EW(String str, String str2, Float f) {
        synchronized (EW.class) {
            if (EW()) {
                try {
                    if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                        NP.EW(lc(), str, str2, f);
                        return;
                    }
                    bTk NP = NP();
                    if (NP != null) {
                        Uri parse = Uri.parse(Zd() + "float/" + str2 + NP(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", f);
                        NP.EW(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static String EW(Context context, String str, String str2, String str3) {
        String EW2 = EW(str, str2);
        if (seu.oIF(EW2)) {
            return com.bytedance.sdk.component.NP.EW(context, EW2).EW(str2, str3);
        }
        SharedPreferences EW3 = NP.EW(context, EW2);
        return EW3 == null ? str3 : EW3.getString(str2, str3);
    }

    public static String EW(String str, String str2) {
        return EW.contains(str2) ? "pag_sp_bad_par" : str;
    }

    public static int EW(String str, String str2, int i) {
        if (EW()) {
            if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                return EW(lc(), str, str2, i);
            }
            bTk NP = NP();
            if (NP != null) {
                String EW2 = NP.EW(Uri.parse(Zd() + "int/" + str2 + NP(str)));
                if (EW2 != null && !EW2.equals("null")) {
                    return Integer.parseInt(EW2);
                }
            }
            return i;
        }
        return i;
    }

    public static int EW(Context context, String str, String str2, int i) {
        String EW2 = EW(str, str2);
        if (seu.oIF(EW2)) {
            return com.bytedance.sdk.component.NP.EW(context, EW2).EW(str2, i);
        }
        SharedPreferences EW3 = NP.EW(context, EW2);
        return EW3 == null ? i : EW3.getInt(str2, i);
    }

    public static float EW(Context context, String str, String str2, float f) {
        String EW2 = EW(str, str2);
        if (seu.oIF(EW2)) {
            return com.bytedance.sdk.component.NP.EW(context, EW2).EW(str2, f);
        }
        SharedPreferences EW3 = NP.EW(context, EW2);
        return EW3 == null ? f : EW3.getFloat(str2, f);
    }

    public static boolean EW(String str, String str2, boolean z) {
        if (EW()) {
            if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                return EW(lc(), str, str2, z);
            }
            bTk NP = NP();
            if (NP != null) {
                String EW2 = NP.EW(Uri.parse(Zd() + "boolean/" + str2 + NP(str)));
                if (EW2 != null && !EW2.equals("null")) {
                    return Boolean.parseBoolean(EW2);
                }
            }
            return z;
        }
        return z;
    }

    public static boolean EW(Context context, String str, String str2, boolean z) {
        String EW2 = EW(str, str2);
        if (seu.oIF(EW2)) {
            return com.bytedance.sdk.component.NP.EW(context, EW2).EW(str2, z);
        }
        SharedPreferences EW3 = NP.EW(context, EW2);
        return EW3 == null ? z : EW3.getBoolean(str2, z);
    }

    public static long EW(String str, String str2, long j) {
        if (EW()) {
            if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                return EW(lc(), str, str2, j);
            }
            bTk NP = NP();
            if (NP != null) {
                String EW2 = NP.EW(Uri.parse(Zd() + "long/" + str2 + NP(str)));
                if (EW2 != null && !EW2.equals("null")) {
                    return Long.parseLong(EW2);
                }
            }
            return j;
        }
        return j;
    }

    public static long EW(Context context, String str, String str2, long j) {
        String EW2 = EW(str, str2);
        if (seu.oIF(EW2)) {
            return com.bytedance.sdk.component.NP.EW(context, EW2).EW(str2, j);
        }
        SharedPreferences EW3 = NP.EW(context, EW2);
        return EW3 == null ? j : EW3.getLong(str2, j);
    }

    public static void EW(String str) {
        if (EW()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                    NP.NP(lc(), str);
                    return;
                }
                bTk NP = NP();
                if (NP != null) {
                    NP.EW(Uri.parse(Zd() + "clean" + NP(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
