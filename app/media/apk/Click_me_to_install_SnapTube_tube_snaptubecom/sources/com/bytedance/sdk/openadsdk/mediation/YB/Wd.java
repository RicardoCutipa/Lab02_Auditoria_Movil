package com.bytedance.sdk.openadsdk.mediation.YB;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
/* loaded from: classes.dex */
public class Wd {
    private static final HashSet EW = new HashSet(Arrays.asList("dalvik.system.VMStack.getThreadStackTrace", "java.lang.Thread.getStackTrace"));

    public static String EW(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement != null) {
                if (!EW.contains(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName())) {
                    String className = stackTraceElement.getClassName();
                    if (className != null && className.startsWith(MBridgeConstans.APPLICATION_STACK_ANDROID_APP)) {
                        break;
                    }
                    jSONArray.put(stackTraceElement.toString());
                } else {
                    continue;
                }
            }
        }
        return jSONArray.toString();
    }

    public static String NP(StackTraceElement[] stackTraceElementArr) {
        Map<String, List<String>> uZU = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().uZU();
        if (uZU != null && !uZU.isEmpty()) {
            for (String str : uZU.keySet()) {
                if (EW(uZU.get(str), stackTraceElementArr)) {
                    return str;
                }
            }
            return null;
        }
        return null;
    }

    public static String EW(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : map.keySet()) {
            if (EW(map.get(str))) {
                jSONArray.put(str);
            }
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray.toString();
    }

    private static boolean EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean EW(List<String> list, StackTraceElement[] stackTraceElementArr) {
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    if (list.get(i) != null && stackTraceElement.toString().contains(list.get(i))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        return lcVar != null && lcVar.qcH() && lcVar.XS();
    }

    public static boolean EW(com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt jjt) {
        return jjt != null && jjt.KW() && jjt.MP();
    }
}
