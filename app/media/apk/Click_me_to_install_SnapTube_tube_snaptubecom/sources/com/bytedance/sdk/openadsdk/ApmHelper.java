package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.MonitorCrash;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.rkJ;
import com.bytedance.sdk.openadsdk.core.settings.bTk;
import com.bytedance.sdk.openadsdk.core.ypP;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.snaptube.extractor.pluginlib.models.Format;
import io.reactivex.annotations.SchedulerSupport;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ApmHelper {
    private static volatile boolean EW = false;
    private static boolean Zd;
    private static NP bTk;
    private static String lc;
    private static EW oIF;
    private static final AtomicBoolean NP = new AtomicBoolean(false);
    private static boolean oA = false;

    /* loaded from: classes.dex */
    public static class EW {
        public final String EW;
        public final String NP;
        public final Throwable lc;

        public EW(String str, String str2, Throwable th) {
            this.EW = str;
            this.NP = str2;
            this.lc = th;
        }
    }

    /* loaded from: classes.dex */
    public interface NP {
        void EW(String str, String str2, Throwable th);
    }

    public static void initApm(final Context context, final InitConfig initConfig) {
        if (!NP.compareAndSet(false, true) || EW) {
            return;
        }
        MP.EW(new dZO("init-apm") { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1
            @Override // java.lang.Runnable
            public void run() {
                if (!ApmHelper.EW) {
                    bTk Zd2 = PS.Zd();
                    boolean unused = ApmHelper.Zd = Zd2.pi();
                    if (ApmHelper.Zd && !TextUtils.isEmpty(Zd2.MP())) {
                        String unused2 = ApmHelper.lc = initConfig.getAppId();
                        String[] strArr = {"com.bytedance.sdk.component", "com.bytedance.sdk.mediation", BuildConfig.LIBRARY_PACKAGE_NAME, "com.com.bytedance.overseas.sdk", "com.pgl.ssdk", "com.bykv.vk", "com.iab.omid.library.bytedance2", "com.bytedance.adsdk"};
                        String EW2 = ypP.EW(context);
                        String MP = Zd2.MP();
                        try {
                            final MonitorCrash initSDK = MonitorCrash.initSDK(context, rkJ.EW, 6469L, BuildConfig.VERSION_NAME, strArr);
                            initSDK.setCustomDataCallback(new AttachUserData() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.1
                            });
                            if (Zd2.QK()) {
                                initSDK.config().setSoList(new String[]{"libnms.so", "libtobEmbedPagEncrypt.so", "tt_ugen_layout.so"});
                            }
                            initSDK.config().setDeviceId(EW2);
                            initSDK.setReportUrl(MP);
                            initSDK.addTags("host_appid", ApmHelper.lc);
                            initSDK.addTags("sdk_version", BuildConfig.VERSION_NAME);
                            NP unused3 = ApmHelper.bTk = new NP() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.2
                                @Override // com.bytedance.sdk.openadsdk.ApmHelper.NP
                                public void EW(String str, String str2, Throwable th) {
                                    initSDK.reportCustomErr(str, str2, th);
                                }
                            };
                            boolean unused4 = ApmHelper.EW = true;
                            ApmHelper.lc(EW2, MP);
                            initSDK.registerCrashCallback(new ICrashCallback() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.3
                            }, CrashType.ALL);
                            EW ew = ApmHelper.oIF;
                            EW unused5 = ApmHelper.oIF = null;
                            if (ew != null) {
                                ApmHelper.bTk.EW(ew.EW, ew.NP, ew.lc);
                            }
                        } catch (Throwable unused6) {
                            boolean unused7 = ApmHelper.EW = false;
                        }
                    }
                }
                ApmHelper.NP.set(false);
            }
        });
    }

    public static boolean isIsInit() {
        return EW;
    }

    public static void reportCustomError(String str, String str2, Throwable th) {
        NP np = bTk;
        if (np != null) {
            np.EW(str, str2, th);
        } else {
            oIF = new EW(str, str2, th);
        }
    }

    public static void reportPvFromBackGround() {
        if (Zd) {
            NP(ypP.EW(PS.EW()), PS.Zd().MP());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lc(String str, String str2) {
        NP(str, str2);
    }

    private static void NP(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        PS.lc().EW(NP(str), Format.DOWNLOAD_HTTPS + str2 + "/monitor/collect/c/session?version_code=6469&device_platform=android&aid=" + rkJ.EW);
    }

    private static JSONObject NP(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject3.put("host_app_id", lc);
            jSONObject2.putOpt(SchedulerSupport.CUSTOM, jSONObject3);
            jSONObject2.put("os", "Android");
            jSONObject2.put("os_version", Build.VERSION.RELEASE);
            jSONObject2.put("device_model", Build.MODEL);
            jSONObject2.put("device_brand", Build.BRAND);
            jSONObject2.put("sdk_version_name", "0.0.5");
            jSONObject2.put("aid", rkJ.EW);
            jSONObject2.put("update_version_code", BuildConfig.VERSION_CODE);
            jSONObject2.put("bd_did", str);
            jSONObject.putOpt("header", jSONObject2);
            jSONObject.putOpt("local_time", Long.valueOf(System.currentTimeMillis()));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(new JSONObject().put("local_time_ms", System.currentTimeMillis()));
            jSONObject.putOpt("launch", jSONArray);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.ypP.EW("ApmHelper", e.getMessage());
        }
        return jSONObject;
    }
}
