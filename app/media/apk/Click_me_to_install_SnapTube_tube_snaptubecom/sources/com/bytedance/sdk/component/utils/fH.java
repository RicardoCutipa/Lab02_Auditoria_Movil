package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public class fH {
    public static Method EW(String str, String str2, Class<?>... clsArr) {
        Class<?> EW;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!TextUtils.isEmpty(str2)) {
            try {
                EW = EW(str);
                if (EW == null) {
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return EW.getMethod(str2, clsArr);
    }

    public static Class<?> EW(String str) {
        try {
            try {
                try {
                    return Class.forName(str, true, EW());
                } catch (ClassNotFoundException unused) {
                    return Class.forName(str);
                }
            } catch (ClassNotFoundException unused2) {
                return null;
            }
        } catch (ClassNotFoundException unused3) {
            return Class.forName(str, true, fH.class.getClassLoader());
        }
    }

    private static ClassLoader EW() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        return contextClassLoader == null ? fH.class.getClassLoader() : contextClassLoader;
    }
}
