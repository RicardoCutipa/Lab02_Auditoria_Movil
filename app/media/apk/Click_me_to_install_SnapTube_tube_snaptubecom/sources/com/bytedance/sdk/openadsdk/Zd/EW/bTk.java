package com.bytedance.sdk.openadsdk.Zd.EW;

import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class bTk {
    public static AtomicInteger EW = new AtomicInteger(0);
    public static AtomicInteger NP = new AtomicInteger(0);
    public static AtomicInteger lc = new AtomicInteger(0);
    public static AtomicInteger Zd = new AtomicInteger(0);
    public static AtomicInteger oA = new AtomicInteger(0);
    public static AtomicInteger bTk = new AtomicInteger(0);
    public static AtomicInteger oIF = new AtomicInteger(0);
    public static AtomicInteger dZO = new AtomicInteger(0);
    public static AtomicInteger seu = new AtomicInteger(0);

    public static void EW() {
        try {
            long EW2 = com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_get_ad", "get_ad_event_time_key", 0L);
            int i = (EW2 > 0L ? 1 : (EW2 == 0L ? 0 : -1));
            if (i > 0 && System.currentTimeMillis() - EW2 >= SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
                NP();
                com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
                return;
            }
            if (i <= 0 || EW2 > System.currentTimeMillis()) {
                com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
            }
            JSONObject jSONObject = new JSONObject(com.bytedance.sdk.openadsdk.multipro.Zd.EW.NP("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            int optInt = jSONObject.optInt("load_get_ad_version", 0);
            if (optInt >= 5702 && (optInt < 5800 || optInt >= 5802)) {
                EW.addAndGet(jSONObject.optInt("load_times"));
                NP.addAndGet(jSONObject.optInt("load_success"));
                lc.addAndGet(jSONObject.optInt("load_fail"));
                Zd.addAndGet(jSONObject.optInt("load_success_and_parse_success"));
                oA.addAndGet(jSONObject.optInt("load_success_and_parse_fail"));
                bTk.addAndGet(jSONObject.optInt("load_success_and_no_ad"));
                oIF.addAndGet(jSONObject.optInt("load_fail_by_no_net"));
                dZO.addAndGet(jSONObject.optInt("load_fail_by_io"));
                seu.addAndGet(jSONObject.optInt("load_fail_in_background"));
                return;
            }
            com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static void NP() {
        try {
            com.bytedance.sdk.openadsdk.Wd.lc.EW().EW("pangle_sdk_get_ad_track", com.bytedance.sdk.openadsdk.multipro.Zd.EW.NP("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static JSONObject Zd() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("load_times", EW.get());
            jSONObject.put("load_success", NP.get());
            jSONObject.put("load_fail", lc.get());
            jSONObject.put("load_fail_in_background", seu.get());
            jSONObject.put("load_success_and_parse_success", Zd.get());
            jSONObject.put("load_success_and_parse_fail", oA.get());
            jSONObject.put("load_success_and_no_ad", bTk.get());
            jSONObject.put("load_fail_by_no_net", oIF.get());
            jSONObject.put("load_fail_by_io", dZO.get());
            jSONObject.put("load_get_ad_version", BuildConfig.VERSION_CODE);
            return jSONObject;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public static void lc() {
        try {
            com.bytedance.sdk.openadsdk.multipro.Zd.EW.EW("tt_sdk_event_get_ad", "get_ad_event_key", Zd().toString());
        } catch (Throwable unused) {
        }
    }

    public static void oA() {
        try {
            if (!DeviceUtils.NP()) {
                seu.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public static void EW(int i, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put("msg", str);
            com.bytedance.sdk.openadsdk.Wd.lc.EW().EW("pangle_sdk_client_load_error", jSONObject);
        } catch (Throwable unused) {
        }
    }
}
