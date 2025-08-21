package com.bytedance.sdk.component.adexpress.Zd;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.du;
import java.lang.reflect.Method;
import java.util.Locale;
/* loaded from: classes.dex */
public class dZO {
    private static boolean EW;

    public static int EW(float f, float f2, float f3, float f4) {
        return (((int) ((f * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16) | (((int) ((f3 * 255.0f) + 0.5f)) << 8) | ((int) ((f4 * 255.0f) + 0.5f));
    }

    public static int NP(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().NP();
        }
        float Zd = Zd(context);
        if (Zd <= 0.0f) {
            Zd = 1.0f;
        }
        return (int) ((f / Zd) + 0.5f);
    }

    private static float Zd(Context context) {
        try {
            if (EW) {
                Class<?> loadClass = context.getClassLoader().loadClass("android.util.DisplayMetrics");
                Method declaredMethod = loadClass.getDeclaredMethod("getDeviceDensity", null);
                declaredMethod.setAccessible(true);
                return ((Integer) declaredMethod.invoke(loadClass, null)).intValue() / 160.0f;
            }
        } catch (Exception unused) {
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static float lc(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().NP();
        }
        return f * Zd(context);
    }

    public static float EW(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().NP();
        }
        return (f * Zd(context)) + 0.5f;
    }

    public static int NP(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().NP();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static String lc(@NonNull Context context) {
        String str;
        Locale locale;
        LocaleList locales;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locales = du.NP(context).getConfiguration().getLocales();
                locale = locales.get(0);
            } else {
                locale = Locale.getDefault();
            }
            str = locale.getLanguage();
            try {
                if (locale.getCountry().equals("TW")) {
                    str = "zhHant";
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str = "";
        }
        return EW(str);
    }

    public static int EW(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().NP();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    private static String EW(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 3121:
                if (str.equals("ar")) {
                    c = 0;
                    break;
                }
                break;
            case 3383:
                if (str.equals("ja")) {
                    c = 1;
                    break;
                }
                break;
            case 3428:
                if (str.equals("ko")) {
                    c = 2;
                    break;
                }
                break;
            case 3494:
                if (str.equals("ms")) {
                    c = 3;
                    break;
                }
                break;
            case 3886:
                if (str.equals("zh")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "aa";
            case 1:
                return "japan";
            case 2:
                return "korea";
            case 3:
                return "my";
            case 4:
                return "cn";
            default:
                return str;
        }
    }
}
