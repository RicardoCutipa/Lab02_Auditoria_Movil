package com.bytedance.sdk.component.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;
/* loaded from: classes.dex */
public class seu {
    @SuppressLint({"StaticFieldLeak"})
    private static Context EW;

    public static void EW(Context context, String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        try {
            EW = context.createConfigurationContext(NP(context, str, str2));
        } catch (Throwable th) {
            ypP.NP(th.getMessage());
        }
        du.EW(EW);
    }

    private static Configuration NP(Context context, String str, String str2) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(new Locale(str, str2));
        return configuration;
    }
}
