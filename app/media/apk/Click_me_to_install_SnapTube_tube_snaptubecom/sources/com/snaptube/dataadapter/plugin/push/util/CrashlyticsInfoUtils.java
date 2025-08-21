package com.snaptube.dataadapter.plugin.push.util;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;
import java.util.TimeZone;
import o.p71;
/* loaded from: classes3.dex */
public class CrashlyticsInfoUtils {
    private static final String CLASS_BUILD_CONFIG = "com.snaptube.dataadapter.youtube.plugin.BuildConfig";
    private static final String CRASHLYTICS_KEY_MIUI_INFO = "miui_info";
    private static final String CRASHLYTICS_KEY_PLUGIN_VERSION = "youtube_data_adapter_version";
    private static final String FIELD_VERSION_NAME = "VERSION_NAME";
    private static final String NOTIFICATION_KEY = "notification";
    private static final String NOTIFICATION_TIME_KEY = "notification_time";
    private static final String SET_CRASHLYTICS_INFO_CLASS_NAME = "com.snaptube.premium.app.CrashlyticsUtils";
    private static final String SET_CRASHLYTICS_INFO_METHOD_NAME = "setString";

    public static void setCrashlyticsInfo(String str, String str2) {
        try {
            Map map = p71.a;
            Method declaredMethod = p71.class.getDeclaredMethod(SET_CRASHLYTICS_INFO_METHOD_NAME, String.class, String.class);
            if (!declaredMethod.isAccessible()) {
                declaredMethod.setAccessible(true);
            }
            declaredMethod.invoke(null, str, str2);
        } catch (Throwable th) {
            Log.e(CrashlyticsInfoUtils.class.getSimpleName(), "", th);
        }
    }

    public static void setFabricNotificationInfo(String str) {
        String date;
        try {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace != null && stackTrace.length > 10) {
                str = Arrays.toString(Arrays.copyOf(stackTrace, 10));
            } else {
                str = Arrays.toString(stackTrace);
            }
        } catch (Throwable unused) {
            str = str + " && error";
        }
        setCrashlyticsInfo(NOTIFICATION_KEY, str);
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            date = simpleDateFormat.format(new Date());
        } catch (Throwable unused2) {
            date = new Date().toString();
        }
        setCrashlyticsInfo(NOTIFICATION_TIME_KEY, date);
    }

    public static void setMIUIInfo() {
        setCrashlyticsInfo(CRASHLYTICS_KEY_MIUI_INFO, "isMIUI = " + MIUIUtil.isMIUI() + ", " + MIUIUtil.getMIUIInfo());
    }

    public static void setYoutubeDataAdapterVersion() {
        try {
            Field declaredField = Class.forName(CLASS_BUILD_CONFIG).getDeclaredField(FIELD_VERSION_NAME);
            declaredField.setAccessible(true);
            setCrashlyticsInfo(CRASHLYTICS_KEY_PLUGIN_VERSION, (String) declaredField.get(null));
        } catch (Throwable th) {
            Log.e(CrashlyticsInfoUtils.class.getSimpleName(), "", th);
        }
    }
}
