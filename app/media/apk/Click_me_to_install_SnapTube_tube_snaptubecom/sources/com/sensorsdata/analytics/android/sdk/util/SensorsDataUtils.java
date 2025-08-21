package com.sensorsdata.analytics.android.sdk.util;

import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import com.sensorsdata.analytics.android.sdk.R;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.ScreenAutoTracker;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackAppViewScreenUrl;
import com.sensorsdata.analytics.android.sdk.plugin.encrypt.SAStoreManager;
import com.sensorsdata.analytics.android.sdk.visual.snap.SnapCache;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class SensorsDataUtils {
    public static final String COMMAND_HARMONYOS_VERSION = "getprop hw_sc.build.platform.version";
    private static final String SHARED_PREF_APP_VERSION = "sensorsdata.app.version";
    private static final String SHARED_PREF_DEVICE_ID_KEY = "sensorsdata.device.id";
    private static final String SHARED_PREF_EDITS_FILE = "sensorsdata";
    private static final String SHARED_PREF_USER_AGENT_KEY = "sensorsdata.user.agent";
    private static final String TAG = "SA.SensorsDataUtils";
    private static final String marshmallowMacAddress = "02:00:00:00:00:00";
    private static final Set<String> mPermissionGrantedSet = new HashSet();
    private static final Map<String, String> deviceUniqueIdentifiersMap = new HashMap();
    private static boolean isUniApp = false;
    private static String androidID = "";
    private static String mCurrentCarrier = null;
    private static final Map<String, String> sCarrierMap = new HashMap();
    private static final List<String> mInvalidAndroidId = new ArrayList<String>() { // from class: com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils.1
        {
            add("9774d56d682e549c");
            add("0123456789abcdef");
            add("0000000000000000");
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:16:0x0020 A[Catch: Exception -> 0x0026, TRY_ENTER, TryCatch #1 {Exception -> 0x0026, blocks: (B:3:0x0007, B:16:0x0020, B:20:0x0028, B:22:0x004a, B:24:0x0064), top: B:30:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0028 A[Catch: Exception -> 0x0026, TryCatch #1 {Exception -> 0x0026, blocks: (B:3:0x0007, B:16:0x0020, B:20:0x0028, B:22:0x004a, B:24:0x0064), top: B:30:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean checkHasPermission(android.content.Context r9, java.lang.String r10) {
        /*
            r0 = 2
            r1 = 0
            r2 = 1
            java.lang.String r3 = "SA.SensorsDataUtils"
            java.lang.Class<androidx.core.content.ContextCompat> r4 = androidx.core.content.ContextCompat.class
            java.util.Set<java.lang.String> r5 = com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils.mPermissionGrantedSet     // Catch: java.lang.Exception -> L26
            boolean r5 = r5.contains(r10)     // Catch: java.lang.Exception -> L26
            if (r5 == 0) goto L10
            return r2
        L10:
            r5 = 0
            int r6 = androidx.core.content.ContextCompat.RECEIVER_VISIBLE_TO_INSTANT_APPS     // Catch: java.lang.Exception -> L15
            r6 = r4
            goto L17
        L15:
            r6 = r5
        L17:
            if (r6 != 0) goto L1d
            int r6 = androidx.core.content.ContextCompat.RECEIVER_VISIBLE_TO_INSTANT_APPS     // Catch: java.lang.Exception -> L1c
            goto L1e
        L1c:
        L1d:
            r4 = r6
        L1e:
            if (r4 != 0) goto L28
            java.util.Set<java.lang.String> r9 = com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils.mPermissionGrantedSet     // Catch: java.lang.Exception -> L26
            r9.add(r10)     // Catch: java.lang.Exception -> L26
            return r2
        L26:
            r9 = move-exception
            goto L6a
        L28:
            java.lang.String r6 = "checkSelfPermission"
            java.lang.Class[] r7 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> L26
            java.lang.Class<android.content.Context> r8 = android.content.Context.class
            r7[r1] = r8     // Catch: java.lang.Exception -> L26
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            r7[r2] = r8     // Catch: java.lang.Exception -> L26
            java.lang.reflect.Method r4 = r4.getMethod(r6, r7)     // Catch: java.lang.Exception -> L26
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L26
            r0[r1] = r9     // Catch: java.lang.Exception -> L26
            r0[r2] = r10     // Catch: java.lang.Exception -> L26
            java.lang.Object r9 = r4.invoke(r5, r0)     // Catch: java.lang.Exception -> L26
            java.lang.Integer r9 = (java.lang.Integer) r9     // Catch: java.lang.Exception -> L26
            int r9 = r9.intValue()     // Catch: java.lang.Exception -> L26
            if (r9 == 0) goto L64
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L26
            r9.<init>()     // Catch: java.lang.Exception -> L26
            java.lang.String r0 = "You can fix this by adding the following to your AndroidManifest.xml file:\n<uses-permission android:name=\""
            r9.append(r0)     // Catch: java.lang.Exception -> L26
            r9.append(r10)     // Catch: java.lang.Exception -> L26
            java.lang.String r10 = "\" />"
            r9.append(r10)     // Catch: java.lang.Exception -> L26
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> L26
            com.sensorsdata.analytics.android.sdk.SALog.i(r3, r9)     // Catch: java.lang.Exception -> L26
            return r1
        L64:
            java.util.Set<java.lang.String> r9 = com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils.mPermissionGrantedSet     // Catch: java.lang.Exception -> L26
            r9.add(r10)     // Catch: java.lang.Exception -> L26
            return r2
        L6a:
            java.lang.String r9 = r9.toString()
            com.sensorsdata.analytics.android.sdk.SALog.i(r3, r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils.checkHasPermission(android.content.Context, java.lang.String):boolean");
    }

    public static boolean checkVersionIsNew(Context context, String str) {
        try {
            String string = SAStoreManager.getInstance().getString(SHARED_PREF_APP_VERSION, "");
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SAStoreManager.getInstance().setString(SHARED_PREF_APP_VERSION, str);
                return true;
            }
            return false;
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return true;
        }
    }

    private static Class<?> compatActivity() {
        Class<?> cls;
        try {
            cls = ReflectUtil.getClassByName("androidx.appcompat.app.AppCompatActivity");
        } catch (Exception unused) {
            cls = null;
        }
        if (cls == null) {
            try {
                return ReflectUtil.getClassByName("androidx.appcompat.app.AppCompatActivity");
            } catch (Exception unused2) {
                return cls;
            }
        }
        return cls;
    }

    public static String getActivityTitle(Activity activity) {
        PackageManager packageManager;
        if (activity != null) {
            try {
                String toolbarTitle = getToolbarTitle(activity);
                if (TextUtils.isEmpty(toolbarTitle)) {
                    toolbarTitle = null;
                }
                if (TextUtils.isEmpty(toolbarTitle)) {
                    toolbarTitle = activity.getTitle().toString();
                }
                if (TextUtils.isEmpty(toolbarTitle) && (packageManager = activity.getPackageManager()) != null) {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(activity.getComponentName(), 0);
                    if (!TextUtils.isEmpty(activityInfo.loadLabel(packageManager))) {
                        return activityInfo.loadLabel(packageManager).toString();
                    }
                    return toolbarTitle;
                }
                return toolbarTitle;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @SuppressLint({"HardwareIds"})
    public static String getAndroidID(Context context) {
        try {
            if (TextUtils.isEmpty(androidID)) {
                String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                androidID = string;
                if (!isValidAndroidId(string)) {
                    androidID = "";
                }
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
        return androidID;
    }

    public static String getCarrier(Context context) {
        try {
            try {
                if (TextUtils.isEmpty(mCurrentCarrier) && checkHasPermission(context, "android.permission.READ_PHONE_STATE")) {
                    try {
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(AttributeType.PHONE);
                        if (telephonyManager != null) {
                            SALog.i(TAG, "SensorsData getCarrier");
                            String simOperator = telephonyManager.getSimOperator();
                            if (!TextUtils.isEmpty(simOperator)) {
                                String operatorToCarrier = operatorToCarrier(context, simOperator, telephonyManager);
                                mCurrentCarrier = operatorToCarrier;
                                return operatorToCarrier;
                            }
                        }
                    } catch (Exception e) {
                        SALog.printStackTrace(e);
                    }
                }
            } catch (Exception e2) {
                SALog.printStackTrace(e2);
            }
        } catch (Error e3) {
            SALog.i(TAG, e3.toString());
        }
        return mCurrentCarrier;
    }

    private static String getCarrierFromJsonObject(String str, String str2) {
        if (str != null && !TextUtils.isEmpty(str2)) {
            try {
                String optString = new JSONObject(str).optString(str2);
                if (!TextUtils.isEmpty(optString)) {
                    sCarrierMap.put(str2, optString);
                    return optString;
                }
            } catch (JSONException e) {
                SALog.printStackTrace(e);
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String getCarrierName(android.content.Context r2, android.telephony.TelephonyManager r3) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L15
            java.lang.CharSequence r0 = o.y27.a(r3)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L15
            java.lang.String r0 = r0.toString()
            goto L16
        L15:
            r0 = 0
        L16:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L2e
            int r0 = r3.getSimState()
            r1 = 5
            if (r0 != r1) goto L28
            java.lang.String r0 = r3.getSimOperatorName()
            goto L2e
        L28:
            int r3 = com.sensorsdata.analytics.android.sdk.R.string.sensors_analytics_carrier_unknown
            java.lang.String r0 = r2.getString(r3)
        L2e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils.getCarrierName(android.content.Context, android.telephony.TelephonyManager):java.lang.String");
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    private static String getDeviceID(Context context, int i) {
        TelephonyManager telephonyManager;
        String deviceId;
        String str = "";
        try {
            String str2 = "deviceID" + i;
            Map<String, String> map = deviceUniqueIdentifiersMap;
            if (map.containsKey(str2)) {
                str = map.get(str2);
            }
            if (TextUtils.isEmpty(str) && hasReadPhoneStatePermission(context) && (telephonyManager = (TelephonyManager) context.getSystemService(AttributeType.PHONE)) != null) {
                if (i == -1) {
                    deviceId = telephonyManager.getDeviceId();
                } else if (i == -2 && Build.VERSION.SDK_INT >= 26) {
                    deviceId = telephonyManager.getMeid();
                } else {
                    if (Build.VERSION.SDK_INT >= 23) {
                        deviceId = telephonyManager.getDeviceId(i);
                    }
                    map.put(str2, str);
                }
                str = deviceId;
                map.put(str2, str);
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
        return str;
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    public static String getIMEI(Context context) {
        TelephonyManager telephonyManager;
        String imei;
        boolean hasCarrierPrivileges;
        String str = "";
        try {
            Map<String, String> map = deviceUniqueIdentifiersMap;
            if (map.containsKey("IMEI")) {
                str = map.get("IMEI");
            }
            if (TextUtils.isEmpty(str) && hasReadPhoneStatePermission(context) && (telephonyManager = (TelephonyManager) context.getSystemService(AttributeType.PHONE)) != null) {
                int i = Build.VERSION.SDK_INT;
                if (i > 28) {
                    hasCarrierPrivileges = telephonyManager.hasCarrierPrivileges();
                    if (hasCarrierPrivileges) {
                        imei = telephonyManager.getImei();
                    }
                    map.put("IMEI", str);
                } else {
                    imei = i >= 26 ? telephonyManager.getImei() : telephonyManager.getDeviceId();
                }
                str = imei;
                map.put("IMEI", str);
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
        return str;
    }

    public static String getIMEIOld(Context context) {
        return getDeviceID(context, -1);
    }

    public static String getMEID(Context context) {
        return getDeviceID(context, -2);
    }

    @SuppressLint({"MissingPermission"})
    public static String getMacAddress(Context context) {
        WifiManager wifiManager;
        String str = marshmallowMacAddress;
        String str2 = "";
        try {
            Map<String, String> map = deviceUniqueIdentifiersMap;
            if (map.containsKey("macAddress")) {
                str2 = map.get("macAddress");
            }
            if (TextUtils.isEmpty(str2) && checkHasPermission(context, "android.permission.ACCESS_WIFI_STATE") && (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) != null) {
                SALog.i(TAG, "SensorsData getMacAddress");
                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                if (connectionInfo != null) {
                    str2 = connectionInfo.getMacAddress();
                    if (!TextUtils.isEmpty(str2)) {
                        if (marshmallowMacAddress.equals(str2)) {
                            String macAddressByInterface = getMacAddressByInterface();
                            if (macAddressByInterface != null) {
                                str = macAddressByInterface;
                            }
                        } else {
                            str = str2;
                        }
                        try {
                            map.put("macAddress", str);
                            return str;
                        } catch (Exception e) {
                            e = e;
                            str2 = str;
                            SALog.printStackTrace(e);
                            return str2;
                        }
                    }
                    return str2;
                }
                return str2;
            }
            return str2;
        } catch (Exception e2) {
            e = e2;
        }
    }

    private static String getMacAddressByInterface() {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if ("wlan0".equalsIgnoreCase(networkInterface.getName())) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    int length = hardwareAddress.length;
                    for (int i = 0; i < length; i++) {
                        sb.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getScreenUrl(Object obj) {
        String str = null;
        if (obj == null) {
            return null;
        }
        try {
            if (obj instanceof ScreenAutoTracker) {
                str = ((ScreenAutoTracker) obj).getScreenUrl();
            } else {
                SensorsDataAutoTrackAppViewScreenUrl sensorsDataAutoTrackAppViewScreenUrl = (SensorsDataAutoTrackAppViewScreenUrl) obj.getClass().getAnnotation(SensorsDataAutoTrackAppViewScreenUrl.class);
                if (sensorsDataAutoTrackAppViewScreenUrl != null) {
                    str = sensorsDataAutoTrackAppViewScreenUrl.url();
                }
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
        if (str == null) {
            return obj.getClass().getCanonicalName();
        }
        return str;
    }

    public static String getSlot(Context context, int i) {
        return getDeviceID(context, i);
    }

    public static String getToolbarTitle(Activity activity) {
        Object invoke;
        CharSequence charSequence;
        try {
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
        if ("com.tencent.connect.common.AssistActivity".equals(SnapCache.getInstance().getCanonicalName(activity.getClass()))) {
            if (TextUtils.isEmpty(activity.getTitle())) {
                return null;
            }
            return activity.getTitle().toString();
        }
        ActionBar actionBar = activity.getActionBar();
        if (actionBar != null) {
            if (!TextUtils.isEmpty(actionBar.getTitle())) {
                return actionBar.getTitle().toString();
            }
        } else {
            try {
                Class<?> compatActivity = compatActivity();
                if (compatActivity != null && compatActivity.isInstance(activity) && (invoke = activity.getClass().getMethod("getSupportActionBar", null).invoke(activity, null)) != null && (charSequence = (CharSequence) invoke.getClass().getMethod("getTitle", null).invoke(invoke, null)) != null) {
                    return charSequence.toString();
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static void handleSchemeUrl(Activity activity, Intent intent) {
        SASchemeHelper.handleSchemeUrl(activity, intent);
    }

    private static boolean hasReadPhoneStatePermission(Context context) {
        if (Build.VERSION.SDK_INT > 28) {
            if (!checkHasPermission(context, "android.permission.READ_PRECISE_PHONE_STATE")) {
                SALog.i(TAG, "Don't have permission android.permission.READ_PRECISE_PHONE_STATE,getDeviceID failed");
                return false;
            }
            return true;
        } else if (!checkHasPermission(context, "android.permission.READ_PHONE_STATE")) {
            SALog.i(TAG, "Don't have permission android.permission.READ_PHONE_STATE,getDeviceID failed");
            return false;
        } else {
            return true;
        }
    }

    private static void initDefaultCarrier(Context context) {
        Map<String, String> map = sCarrierMap;
        if (map.size() == 0) {
            String string = context.getString(R.string.sensors_analytics_carrier_mobile);
            map.put("46000", string);
            map.put("46002", string);
            map.put("46007", string);
            map.put("46008", string);
            String string2 = context.getString(R.string.sensors_analytics_carrier_unicom);
            map.put("46001", string2);
            map.put("46006", string2);
            map.put("46009", string2);
            map.put("46010", string2);
            String string3 = context.getString(R.string.sensors_analytics_carrier_telecom);
            map.put("46003", string3);
            map.put("46005", string3);
            map.put("46011", string3);
            map.put("46004", context.getString(R.string.sensors_analytics_carrier_satellite));
            map.put("46020", context.getString(R.string.sensors_analytics_carrier_tietong));
        }
    }

    public static void initUniAppStatus() {
    }

    public static boolean isDoubleClick(View view) {
        long elapsedRealtime;
        int i;
        String str;
        if (view == null) {
            return false;
        }
        try {
            elapsedRealtime = SystemClock.elapsedRealtime();
            i = R.id.sensors_analytics_tag_view_onclick_timestamp;
            str = (String) view.getTag(i);
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
        if (!TextUtils.isEmpty(str) && elapsedRealtime - Long.parseLong(str) < 500) {
            return true;
        }
        view.setTag(i, String.valueOf(elapsedRealtime));
        return false;
    }

    public static boolean isUniApp() {
        return isUniApp;
    }

    public static boolean isValidAndroidId(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return !mInvalidAndroidId.contains(str.toLowerCase(Locale.getDefault()));
    }

    public static void mergeJSONObject(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject.get(next);
                if ((obj instanceof Date) && !"$time".equals(next)) {
                    jSONObject2.put(next, TimeUtils.formatDate((Date) obj, TimeUtils.SDK_LOCALE));
                } else {
                    jSONObject2.put(next, obj);
                }
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    public static JSONObject mergeSuperJSONObject(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject2 == null) {
            return jSONObject;
        }
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Iterator<String> keys2 = jSONObject2.keys();
                while (keys2.hasNext()) {
                    String next2 = keys2.next();
                    if (!TextUtils.isEmpty(next) && next.equalsIgnoreCase(next2)) {
                        keys2.remove();
                    }
                }
            }
            mergeJSONObject(jSONObject, jSONObject2);
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
        return jSONObject2;
    }

    private static String operatorToCarrier(Context context, String str, TelephonyManager telephonyManager) {
        try {
            Map<String, String> map = sCarrierMap;
            if (map.containsKey(str)) {
                return map.get(str);
            }
            if (TextUtils.isEmpty(str)) {
                return getCarrierName(context, telephonyManager);
            }
            initDefaultCarrier(context);
            if (map.containsKey(str)) {
                return map.get(str);
            }
            String carrierFromJsonObject = getCarrierFromJsonObject(context.getString(R.string.sensors_analytics_carrier), str);
            if (TextUtils.isEmpty(carrierFromJsonObject)) {
                carrierFromJsonObject = getCarrierFromJsonObject(context.getString(R.string.sensors_analytics_carrier1), str);
                if (TextUtils.isEmpty(carrierFromJsonObject)) {
                    carrierFromJsonObject = getCarrierFromJsonObject(context.getString(R.string.sensors_analytics_carrier2), str);
                }
            }
            if (TextUtils.isEmpty(carrierFromJsonObject)) {
                String carrierName = getCarrierName(context, telephonyManager);
                map.put(str, carrierName);
                return carrierName;
            }
            map.put(str, carrierFromJsonObject);
            return carrierFromJsonObject;
        } catch (Throwable th) {
            SALog.i(TAG, th.getMessage());
            return getCarrierName(context, telephonyManager);
        }
    }
}
