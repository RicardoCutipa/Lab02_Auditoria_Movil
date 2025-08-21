package com.bytedance.sdk.openadsdk.multipro.Zd;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.NP;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.seu;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.pubnative.library.request.PubnativeRequest;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class NP {
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> EW;

    @Nullable
    public static SharedPreferences EW(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(EW(str), 0);
        } catch (Throwable th) {
            ypP.EW("SPMultiHelperImpl", "getSharedPreferences error ", th.getMessage());
            return null;
        }
    }

    private static void NP(String str) {
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = EW;
        if (softReference == null || softReference.get() == null || (map = EW.get().get(EW(str))) == null) {
            return;
        }
        map.clear();
    }

    public static Map<String, ?> lc(Context context, String str) {
        SharedPreferences EW2 = EW(context, str);
        if (EW2 == null) {
            return null;
        }
        return EW2.getAll();
    }

    private static String EW(String str) {
        return TextUtils.isEmpty(str) ? "sphelper_ttopenadsdk" : str;
    }

    private static Object EW(String str, String str2) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = EW;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = concurrentHashMap.get(EW(str))) == null) {
            return null;
        }
        return map.get(str2);
    }

    private static Object NP(Context context, String str, String str2, String str3) {
        String EW2 = EW(str);
        if (EW(context, EW2, str2)) {
            if (str3.equalsIgnoreCase("string")) {
                return EW.EW(context, EW2, str2, (String) null);
            }
            if (str3.equalsIgnoreCase(AttributeType.BOOLEAN)) {
                return Boolean.valueOf(EW.EW(context, EW2, str2, false));
            }
            if (str3.equalsIgnoreCase("int")) {
                return Integer.valueOf(EW.EW(context, EW2, str2, 0));
            }
            if (str3.equalsIgnoreCase(PubnativeRequest.Parameters.LONG)) {
                return Long.valueOf(EW.EW(context, EW2, str2, 0L));
            }
            if (str3.equalsIgnoreCase(AttributeType.FLOAT)) {
                return Float.valueOf(EW.EW(context, EW2, str2, 0.0f));
            }
            if (str3.equalsIgnoreCase("string_set")) {
                return EW.EW(context, EW2, str2, (String) null);
            }
            return null;
        }
        return null;
    }

    private static void EW(String str, String str2, Object obj) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = EW;
        if (softReference == null || softReference.get() == null) {
            EW = new SoftReference<>(new ConcurrentHashMap());
        }
        String EW2 = EW(str);
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = EW.get();
        if (concurrentHashMap.get(EW2) == null) {
            concurrentHashMap.put(EW2, new HashMap());
        }
        concurrentHashMap.get(EW2).put(str2, obj);
    }

    public static synchronized <T> void EW(Context context, String str, String str2, T t) {
        synchronized (NP.class) {
            String EW2 = EW.EW(str, str2);
            if (seu.oIF(EW2)) {
                com.bytedance.sdk.component.NP EW3 = com.bytedance.sdk.component.NP.EW(context, EW2);
                if (t.equals(EW(EW2, str2))) {
                    return;
                }
                NP.lc NP = EW3.NP();
                EW(NP, str2, (Object) t);
                NP.apply();
                EW(EW2, str2, t);
                return;
            }
            SharedPreferences EW4 = EW(context, EW2);
            if (EW4 == null) {
                return;
            }
            if (t.equals(EW(EW2, str2))) {
                return;
            }
            SharedPreferences.Editor edit = EW4.edit();
            EW(edit, str2, t);
            edit.apply();
            EW(EW2, str2, t);
        }
    }

    public static void NP(Context context, String str, String str2) {
        try {
            String EW2 = EW.EW(str, str2);
            if (seu.oIF(EW2)) {
                com.bytedance.sdk.component.NP.EW(context, EW2).NP().remove(str2).apply();
                return;
            }
            SharedPreferences EW3 = EW(context, EW2);
            if (EW3 == null) {
                return;
            }
            SharedPreferences.Editor edit = EW3.edit();
            edit.remove(str2);
            edit.apply();
            SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = EW;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            Map<String, Object> map = EW.get().get(EW(EW2));
            if (map != null && map.size() != 0) {
                map.remove(str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void NP(Context context, String str) {
        if (seu.oIF(str)) {
            com.bytedance.sdk.component.NP.EW(context, str).NP().clear().apply();
            NP(str);
            return;
        }
        SharedPreferences EW2 = EW(context, str);
        if (EW2 == null) {
            return;
        }
        SharedPreferences.Editor edit = EW2.edit();
        edit.clear();
        edit.apply();
        NP(str);
    }

    public static <T> void EW(SharedPreferences.Editor editor, String str, T t) {
        if (t instanceof Integer) {
            editor.putInt(str, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            editor.putLong(str, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            editor.putFloat(str, ((Float) t).floatValue());
        }
        if (t instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            editor.putString(str, (String) t);
        }
    }

    public static <T> void EW(NP.lc lcVar, String str, T t) {
        if (t instanceof Integer) {
            lcVar.putInt(str, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            lcVar.putLong(str, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            lcVar.putFloat(str, ((Float) t).floatValue());
        }
        if (t instanceof Boolean) {
            lcVar.putBoolean(str, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            lcVar.putString(str, (String) t);
        }
    }

    public static String EW(Context context, String str, String str2, String str3) {
        Object EW2 = EW(str, str2);
        if (EW2 != null) {
            return String.valueOf(EW2);
        }
        Object NP = NP(context, str, str2, str3);
        EW(str, str2, NP);
        return String.valueOf(NP);
    }

    public static boolean EW(Context context, String str, String str2) {
        String EW2 = EW.EW(str, str2);
        if (seu.oIF(EW2)) {
            return com.bytedance.sdk.component.NP.EW(context, EW2).EW(str2);
        }
        SharedPreferences EW3 = EW(context, EW2);
        return EW3 != null && EW3.contains(str2);
    }
}
