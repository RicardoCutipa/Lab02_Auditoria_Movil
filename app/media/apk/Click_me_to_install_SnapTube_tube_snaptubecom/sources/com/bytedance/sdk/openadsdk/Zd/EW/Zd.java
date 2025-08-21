package com.bytedance.sdk.openadsdk.Zd.EW;

import android.content.Context;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd {
    public static AtomicInteger EW = new AtomicInteger(0);
    public static final AtomicBoolean NP = new AtomicBoolean(false);

    public static void EW(Context context, boolean z) {
        dZO.EW();
        if (dZO.NP()) {
            YB.EW(context, z);
        }
    }

    public static void NP() {
        YB.EW();
    }

    public static void lc() {
        YB.NP();
    }

    public static void EW(com.bytedance.sdk.openadsdk.Zd.EW ew) {
        if (ew == null) {
            return;
        }
        YB.EW(ew);
    }

    public static com.bytedance.sdk.openadsdk.Wd.lc.NP EW() {
        return Wd.EW;
    }

    public static void EW(List<String> list, int i, String str) {
        if (list == null) {
            return;
        }
        YB.EW(list, i, str);
    }

    public static void EW(String str) {
        EW(str, false);
    }

    public static void EW(String str, boolean z) {
        YB.EW(str, z);
    }

    public static void EW(JSONObject jSONObject, boolean z) {
        YB.EW(jSONObject, z);
    }
}
