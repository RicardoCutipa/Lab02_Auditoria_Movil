package com.snaptube.dataadapter.plugin.push.util;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import o.nx5;
/* loaded from: classes3.dex */
public class MIUIUtil {
    public static String GENERIC_CONFIG_PREFERENCE_NAME = "com.snaptube.premium";
    private static final String KEY_CUSTOM_ROM_NAME = "KEY_CUSTOM_ROM_NAME";
    private static final String KEY_MIUI_INTERNAL_STORAGE = "ro.miui.internal.storage";
    private static final String KEY_MIUI_VERSION_CODE = "ro.miui.ui.version.code";
    private static final String KEY_MIUI_VERSION_CODE_TIME = "ro.miui.version.code_time";
    private static final String KEY_MIUI_VERSION_NAME = "ro.miui.ui.version.name";
    private static final String PHONE_OTHERS = "others";
    private static final String PHONE_XIAOMI = "xiaomi";
    private static final String VALUE_REMOVED = "_removed_";

    private static void appendMIUIInfo(StringBuilder sb, String... strArr) {
        for (String str : strArr) {
            String systemProperty = getSystemProperty(str, null);
            if (KEY_MIUI_VERSION_CODE_TIME.equals(str) && !TextUtils.isEmpty(systemProperty)) {
                try {
                    systemProperty = getMIUICodeTime(systemProperty);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            sb.append(", ");
            sb.append(str);
            sb.append(" = ");
            sb.append(systemProperty);
        }
    }

    private static String getCustomRomName() {
        if (nx5.a() == null) {
            return "";
        }
        return getSharedPreferences().getString(KEY_CUSTOM_ROM_NAME, "");
    }

    private static String getMIUICodeTime(@NonNull String str) throws NumberFormatException {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(TimeUnit.SECONDS.toMillis(Long.parseLong(str)));
        return String.format(Locale.US, "%d%02d%02d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2)), Integer.valueOf(calendar.get(5)));
    }

    public static String getMIUIInfo() {
        if (!isMIUI()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("manufacturer = ");
        sb.append(Build.MANUFACTURER);
        sb.append("， mode = ");
        sb.append(Build.MODEL);
        sb.append(", os version = ");
        sb.append(Build.VERSION.SDK_INT);
        appendMIUIInfo(sb, KEY_MIUI_VERSION_CODE, KEY_MIUI_VERSION_NAME, KEY_MIUI_INTERNAL_STORAGE, KEY_MIUI_VERSION_CODE_TIME);
        return sb.toString();
    }

    private static SharedPreferences getSharedPreferences() {
        return nx5.a().getSharedPreferences(GENERIC_CONFIG_PREFERENCE_NAME, 0);
    }

    public static String getSystemProperty(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getDeclaredMethod(QuickDownloadConfigProvider.METHOD_GET, String.class).invoke(null, str);
            if (VALUE_REMOVED.equals(str3)) {
                return str2;
            }
            return str3;
        } catch (Throwable th) {
            th.printStackTrace();
            return str2;
        }
    }

    public static boolean isMIUI() {
        String customRomName = getCustomRomName();
        boolean isEmpty = TextUtils.isEmpty(customRomName);
        String str = PHONE_XIAOMI;
        if (isEmpty) {
            boolean isPropertiesExist = isPropertiesExist(KEY_MIUI_VERSION_CODE, KEY_MIUI_VERSION_NAME, KEY_MIUI_INTERNAL_STORAGE);
            if (!isPropertiesExist) {
                str = PHONE_OTHERS;
            }
            saveCustomRomName(str);
            return isPropertiesExist;
        }
        return PHONE_XIAOMI.equalsIgnoreCase(customRomName);
    }

    public static boolean isMIUIMayCrashWhenPush() {
        int i;
        if (isMIUI() && (i = Build.VERSION.SDK_INT) >= 23 && i <= 27) {
            return true;
        }
        return false;
    }

    private static boolean isPropertiesExist(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(getSystemProperty(str, null))) {
                    return true;
                }
            }
        }
        return false;
    }

    private static void saveCustomRomName(String str) {
        if (nx5.a() == null) {
            return;
        }
        getSharedPreferences().edit().putString(KEY_CUSTOM_ROM_NAME, str).apply();
    }
}
