package com.bytedance.sdk.openadsdk.Zd.EW;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.PVN;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.bytedance.sdk.openadsdk.utils.phC;
import com.bytedance.sdk.openadsdk.utils.rkJ;
import com.snaptube.ads.mraid.SnapAdConstants;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    private long EW;
    private int NP;
    private final boolean Zd;
    private final Context lc;
    private final String oA;

    /* loaded from: classes.dex */
    public static class EW {
        private static final lc EW = new lc();
    }

    public static lc EW() {
        return EW.EW;
    }

    private int Zd() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    @JProtect
    private String bTk() {
        StringBuilder sb = new StringBuilder();
        try {
            if (rkJ.oA()) {
                sb.append("MIUI-");
            } else if (rkJ.NP()) {
                sb.append("FLYME-");
            } else {
                String Wd = rkJ.Wd();
                if (rkJ.EW(Wd)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(Wd)) {
                    sb.append(Wd);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    private boolean lc() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private String oA() {
        if (DeviceUtils.lc(this.lc)) {
            return "tv";
        }
        if (DeviceUtils.NP(this.lc)) {
            return "android_pad";
        }
        return "android";
    }

    public List<com.bytedance.sdk.openadsdk.Zd.EW> NP(List<com.bytedance.sdk.openadsdk.Zd.EW> list) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.Zd.EW ew : list) {
            try {
                JSONObject lc = ew.lc();
                lc.putOpt("_ad_staging_flag", 1);
                arrayList.add(new com.bytedance.sdk.openadsdk.Zd.EW(ew.EW, lc));
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("AdLogParamsGenerate", e.getMessage());
            }
        }
        return arrayList;
    }

    private lc() {
        this.Zd = lc();
        this.lc = PS.EW().getApplicationContext();
        this.oA = oA();
    }

    public String EW(List<com.bytedance.sdk.openadsdk.Zd.EW> list) {
        String str;
        if (list.size() > 0 && list.get(0) != null && list.get(0).lc() != null) {
            str = list.get(0).lc().optString("app_log_url");
        } else {
            str = "";
        }
        return WDI.oA(str);
    }

    private void EW(com.bytedance.sdk.openadsdk.Zd.EW ew, boolean z) {
        if (ew == null) {
            return;
        }
        try {
            String optString = z ? ew.lc().optJSONObject(SnapAdConstants.KEY_PARAMS).optString("log_extra", "") : ew.lc().optString("log_extra", "");
            long EW2 = UtC.EW(optString);
            int Zd = UtC.Zd(optString);
            if (EW2 == 0) {
                EW2 = this.EW;
            }
            this.EW = EW2;
            if (Zd == 0) {
                Zd = this.NP;
            }
            this.NP = Zd;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("AdLogParamsGenerate", "getInfoFromLogExtra exception", e.getMessage());
        }
    }

    @SuppressLint({"HardwareIds"})
    @JProtect
    public JSONObject NP() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ua", WDI.lc());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("app_version", WDI.oIF());
            jSONObject.put("sim_op", EW(this.lc));
            jSONObject.put("root", this.Zd ? 1 : 0);
            jSONObject.put("timezone", Zd());
            jSONObject.put("access", phC.EW(this.lc));
            jSONObject.put("os", "Android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_type", this.oA);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("resolution", jio.Zd(this.lc) + SnapAdConstants.KEY_X + jio.lc(this.lc));
            jSONObject.put("display_density", EW(jio.oIF(this.lc)));
            jSONObject.put("density_dpi", jio.oIF(this.lc));
            jSONObject.put("aid", "1371");
            jSONObject.put("device_id", com.bytedance.sdk.openadsdk.core.ypP.EW(this.lc));
            jSONObject.put("rom", bTk());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("ut", this.NP);
            jSONObject.put("uid", this.EW);
            jSONObject.put("google_aid", com.bytedance.sdk.openadsdk.UtC.EW.NP.EW.EW().NP());
            jSONObject.put("locale_language", DeviceUtils.Zd());
            jSONObject.put("screen_bright", Math.ceil(DeviceUtils.oA() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", !DeviceUtils.NP() ? 1 : 0);
            com.bytedance.sdk.openadsdk.core.settings.bTk Zd = PS.Zd();
            jSONObject.put("force_language", du.EW(this.lc, "tt_choose_language"));
            if (Zd.MsH("mnc")) {
                jSONObject.put("mnc", PVN.lc());
            }
            if (Zd.MsH("mcc")) {
                jSONObject.put("mcc", PVN.NP());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public JSONObject EW(List<com.bytedance.sdk.openadsdk.Zd.EW> list, long j, JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            EW(list.get(0), z);
            jSONObject2.put("header", jSONObject);
            JSONArray jSONArray = new JSONArray();
            for (com.bytedance.sdk.openadsdk.Zd.EW ew : list) {
                jSONArray.put(ew.EW(z));
            }
            if (z) {
                jSONObject2.put("event_v3", jSONArray);
                jSONObject2.put("magic_tag", "ss_app_log");
            } else {
                jSONObject2.put(NotificationCompat.CATEGORY_EVENT, jSONArray);
            }
            jSONObject2.put("_gen_time", j);
            jSONObject2.put("local_time", j / 1000);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public List<com.bytedance.sdk.openadsdk.Zd.EW> EW(List<com.bytedance.sdk.openadsdk.Zd.EW> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.Zd.EW ew : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject lc = ew.lc();
                jSONObject.putOpt(NotificationCompat.CATEGORY_EVENT, lc.optString("label"));
                long optLong = lc.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(optLong));
                jSONObject.putOpt("datetime", com.bytedance.sdk.openadsdk.Zd.bTk.lc.format(new Date(optLong)));
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> keys = lc.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!TextUtils.equals(next, "label")) {
                        jSONObject2.putOpt(next, lc.opt(next));
                    }
                }
                if (z) {
                    jSONObject2.putOpt("_ad_staging_flag", 3);
                }
                jSONObject.putOpt(SnapAdConstants.KEY_PARAMS, jSONObject2);
                arrayList.add(new com.bytedance.sdk.openadsdk.Zd.bTk(ew.EW, jSONObject));
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("AdLogParamsGenerate", e.getMessage());
            }
        }
        return arrayList;
    }

    private String EW(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(AttributeType.PHONE);
            if (telephonyManager == null) {
                return "";
            }
            return telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    private String EW(int i) {
        if (i != 120) {
            if (i != 160) {
                if (i != 240) {
                    if (i != 320) {
                        if (i != 480) {
                            if (i != 640) {
                                return "mdpi";
                            }
                            return "xxxhdpi";
                        }
                        return "xxhdpi";
                    }
                    return "xhdpi";
                }
                return "hdpi";
            }
            return "mdpi";
        }
        return "ldpi";
    }
}
