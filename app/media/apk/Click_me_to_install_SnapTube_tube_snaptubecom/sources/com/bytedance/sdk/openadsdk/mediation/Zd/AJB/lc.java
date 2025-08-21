package com.bytedance.sdk.openadsdk.mediation.Zd.AJB;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.mediation.EW.lc.Zd;
import com.bytedance.sdk.openadsdk.mediation.YB.MsH;
import com.bytedance.sdk.openadsdk.mediation.YB.Mw;
import com.bytedance.sdk.openadsdk.mediation.YB.UtC;
import com.bytedance.sdk.openadsdk.mediation.YB.phC;
import com.bytedance.sdk.openadsdk.mediation.YB.seu;
import com.bytedance.sdk.openadsdk.mediation.dZO.bTk;
import com.bytedance.sdk.openadsdk.mediation.oA.NP.oA;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import net.pubnative.library.request.PubnativeRequest;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc implements Zd.EW {
    private static volatile boolean EW = false;
    @SuppressLint({"StaticFieldLeak"})
    private static volatile lc Zd;
    private final com.bytedance.sdk.openadsdk.mediation.Zd.AJB.EW NP;
    private final Context lc;
    private final com.bytedance.sdk.openadsdk.mediation.EW.lc.Zd seu;
    private final AtomicInteger oA = new AtomicInteger(0);
    private final AtomicBoolean bTk = new AtomicBoolean(false);
    private final AtomicBoolean oIF = new AtomicBoolean(false);
    private Boolean dZO = null;
    private final AtomicBoolean AJB = new AtomicBoolean(false);
    private int YB = -1;

    /* loaded from: classes.dex */
    public class EW implements Runnable {
        private final com.bytedance.sdk.openadsdk.mediation.NP.Zd.lc NP;
        private int lc;

        public EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.lc lcVar, int i) {
            this.NP = lcVar;
            this.lc = i;
        }

        @Override // java.lang.Runnable
        @JProtect
        public void run() {
            if (!UtC.EW(lc.this.lc)) {
                try {
                    lc.this.NP.EW(false);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            lc.this.bTk.set(true);
            boolean oA = Zd.lc().oA("is_config_from_assert");
            boolean xW = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().xW();
            if (!lc.EW) {
                boolean unused2 = lc.EW = true;
                bTk.EW(xW);
            }
            lc.this.EW(xW, this.NP, this.lc, oA);
        }
    }

    private lc(com.bytedance.sdk.openadsdk.mediation.Zd.AJB.EW ew) {
        this.NP = ew == null ? com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc() : ew;
        this.lc = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
        this.seu = new com.bytedance.sdk.openadsdk.mediation.EW.lc.Zd(Looper.getMainLooper(), this);
    }

    private static int dZO() {
        int AJB = com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().AJB();
        if (AJB == 1) {
            return 0;
        }
        if (AJB == 0) {
            return 1;
        }
        return AJB;
    }

    private boolean oIF() {
        Boolean bool = this.dZO;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.dZO = Boolean.TRUE;
            Class.forName("com.bytedance.sdk.openadsdk.mtestsuite.api.PAGMTestSuite");
            return true;
        } catch (Throwable unused) {
            Boolean bool2 = Boolean.FALSE;
            this.dZO = bool2;
            return bool2.booleanValue();
        }
    }

    public static JSONObject Zd() {
        Map<String, String> EW2;
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.Zd ypP = com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().ypP();
        if (ypP != null && (EW2 = ypP.EW()) != null) {
            try {
                for (String str : EW2.keySet()) {
                    jSONObject.put(str, EW2.get(str));
                }
                return jSONObject;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private boolean bTk() {
        long NP = Zd.lc().NP("max_expire_time", 0L);
        if (this.oIF.get() && System.currentTimeMillis() > NP) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("SdkSettingsHelper", "setting cache expires, initiate a request again ...");
            this.oIF.set(false);
            EW();
        }
        return System.currentTimeMillis() > NP;
    }

    public void NP(int i) {
        if (this.AJB.get()) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("SdkSettingsHelper", "setting is trying to draw configuration ...");
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("SdkSettingsHelper", "setting attempt to draw configuration ...");
        EW();
        lc(i);
    }

    @JProtect
    public void lc(int i) {
        Mw.EW(this.lc);
        try {
            if (!bTk()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("SdkSettingsHelper", "setting cache has not expired, no need to initiate a request ...");
            } else if (this.bTk.get()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("SdkSettingsHelper", "setting is loading, no need to initiate a request ...");
            } else {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.lc(new EW(null, i));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("SdkSettingsHelper", "load sdk settings error: ", th);
        }
    }

    public static lc EW(com.bytedance.sdk.openadsdk.mediation.Zd.AJB.EW ew) {
        if (Zd == null) {
            synchronized (lc.class) {
                try {
                    if (Zd == null) {
                        Zd = new lc(ew);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Zd;
    }

    @JProtect
    private JSONObject NP(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("if_test", oIF() ? 2 : 0);
            jSONObject2.put(CampaignEx.JSON_KEY_ST_TS, System.currentTimeMillis());
            jSONObject2.put("media_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("app_id", com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().bTk());
            jSONObject2.put(CampaignEx.JSON_KEY_PACKAGE_NAME, MsH.EW());
            jSONObject2.put("app_version", MsH.lc());
            jSONObject2.put("muid", com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().fH());
            jSONObject2.put("user", NP());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("gaid", com.bytedance.sdk.openadsdk.mediation.YB.lc.EW().NP());
            jSONObject3.put("applog_did", Mw.EW(this.lc));
            jSONObject3.put("publisher_did", com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().oIF());
            jSONObject3.put("conn_type", UtC.lc(this.lc));
            jSONObject3.put("os", 1);
            jSONObject3.put("os_version", String.valueOf(Build.VERSION.RELEASE));
            jSONObject3.put("vendor", Build.MANUFACTURER);
            jSONObject3.put("device_model", Build.MODEL);
            jSONObject3.put("mcc", phC.NP());
            jSONObject3.put("mnc", phC.lc());
            try {
                jSONObject3.put("time_zone", TimeZone.getDefault().getDisplayName(false, 0));
            } catch (Throwable unused) {
            }
            jSONObject3.put("ip", seu.EW());
            jSONObject3.put("locale_language", seu.oIF());
            StringBuilder sb = new StringBuilder();
            sb.append(seu.oA());
            jSONObject3.put("total_space", sb.toString());
            jSONObject3.put("carrier_name", phC.EW());
            int i = Build.VERSION.SDK_INT;
            jSONObject3.put("device_name", Settings.Global.getString(this.lc.getContentResolver(), "device_name"));
            jSONObject3.put("pb", "");
            Formatter format = new Formatter().format("%.6f", Double.valueOf((System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000.0d));
            jSONObject3.put("boot", format.toString());
            jSONObject3.put("device_city", "");
            jSONObject3.put("city", MsH.oA());
            jSONObject3.put("country_code", com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().bTk());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(seu.Zd());
            jSONObject3.put("total_mem", sb2.toString());
            jSONObject3.put("device_type", Build.MODEL);
            jSONObject3.put("language", Locale.getDefault().getLanguage());
            jSONObject3.put("android_os_version_int", i);
            jSONObject2.put("device", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("init_time", com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().EW());
            jSONObject2.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
            jSONObject2.put("grouping_params", lc());
            JSONObject Zd2 = Zd();
            if (Zd2 != null) {
                jSONObject2.put("user_defined_grouping_params", Zd2);
            }
            if (!com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().NP()) {
                jSONObject2.put(DownloadModel.ETAG, com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().dms());
            }
            jSONObject2.put("adn_version_list", com.bytedance.sdk.openadsdk.mediation.EW.EW.EW().lc());
            NP.EW().EW(jSONObject2, jSONObject);
            NP.EW().EW(jSONObject2);
            List<String> dms = com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().dms();
            if (dms != null && dms.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (String str : dms) {
                    jSONArray.put(str);
                }
                jSONObject2.put("primerit_list", jSONArray);
            }
        } catch (Exception unused2) {
        }
        return jSONObject2;
    }

    public static JSONObject lc() {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.Zd ypP = com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().ypP();
        if (ypP != null) {
            try {
                jSONObject.put("user_id", ypP.NP());
                jSONObject.put("channel", ypP.lc());
                jSONObject.put("sub_channel", ypP.Zd());
                jSONObject.put(PubnativeRequest.Parameters.AGE, ypP.oA());
                jSONObject.put(PubnativeRequest.Parameters.GENDER, ypP.bTk());
                jSONObject.put("user_value_group", ypP.oIF());
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    public lc EW() {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("SdkSettingsHelper", "setting resetRetryCount...");
        this.oA.set(0);
        this.AJB.set(false);
        com.bytedance.sdk.openadsdk.mediation.EW.lc.Zd zd = this.seu;
        if (zd != null) {
            zd.removeCallbacksAndMessages(null);
        }
        return this;
    }

    public void EW(int i) {
        try {
            if (this.bTk.get()) {
                this.YB = i;
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("SdkSettingsHelper", "setting is loading, no need to initiate a request ...");
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.lc(new EW(null, i));
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("SdkSettingsHelper", "load sdk settings error: ", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.EW ew, int i) throws Throwable {
        long j;
        Zd.lc().oIF("server_dist_host");
        EW(lcVar, ew);
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("SdkSettingsHelper", "setting Configuration pull failed, try to pull again... mLoadingSuccess:" + this.oIF.get() + " mRetryCount:" + (this.oA.get() + 1));
        this.bTk.set(false);
        if (this.oIF.get()) {
            this.AJB.set(false);
            this.seu.removeCallbacksAndMessages(null);
        } else if (this.oA.get() > 3) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("SdkSettingsHelper", "setting at most tried four times to pick up ...");
        } else {
            this.AJB.set(true);
            Message obtain = Message.obtain();
            obtain.what = 1;
            obtain.arg1 = this.oA.get();
            obtain.arg2 = i;
            int i2 = this.oA.get();
            if (i2 < 3) {
                long j2 = 1;
                for (int i3 = 0; i3 <= i2; i3++) {
                    j2 *= 3;
                }
                j = j2 * 1000;
            } else {
                j = 120000;
            }
            this.oA.incrementAndGet();
            this.seu.removeCallbacksAndMessages(null);
            this.seu.sendMessageDelayed(obtain, j);
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("SdkSettingsHelper", "setting number of retries:" + (i2 + 1) + "  retry interval：" + j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> EW(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (String str : map.keySet()) {
            if (!TextUtils.isEmpty(str)) {
                hashMap.put(str.toLowerCase(), map.get(str));
            }
        }
        return hashMap;
    }

    private void EW(final com.bytedance.sdk.openadsdk.mediation.NP.Zd.lc lcVar, final com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.1
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    public void EW(final com.bytedance.sdk.openadsdk.mediation.NP.Zd.lc lcVar) {
        if (this.YB == 2) {
            this.YB = -1;
            EW(2);
        }
        if (lcVar != null) {
            final List<String> dms = com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().dms();
            com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.2
                @Override // java.lang.Runnable
                public void run() {
                    lcVar.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().EW(dms));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final boolean z, final com.bytedance.sdk.openadsdk.mediation.NP.Zd.lc lcVar, final int i, final boolean z2) {
        final int[] iArr = {0};
        final int[] iArr2 = new int[1];
        final long currentTimeMillis = System.currentTimeMillis();
        Map<String, JSONObject> NP = NP.EW().NP(i);
        final JSONObject jSONObject = NP.get("event_label_value_root");
        JSONObject jSONObject2 = NP.get("config_req_label_value_root");
        oA NP2 = com.bytedance.sdk.openadsdk.mediation.bTk.EW.EW().NP().NP();
        NP2.EW(com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW());
        String lc = com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().lc();
        if (!TextUtils.isEmpty(lc)) {
            NP2.EW("X-Tt-Env", lc);
            NP2.EW("x-use-ppe", "1");
        }
        NP2.EW("User-Agent", com.bytedance.sdk.openadsdk.mediation.lc.NP.EW);
        NP2.NP(com.bytedance.sdk.openadsdk.mediation.YB.NP.EW(NP(jSONObject2)).toString());
        NP2.EW(new com.bytedance.sdk.openadsdk.mediation.oA.NP.EW() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.3
            @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.EW
            public void EW(com.bytedance.sdk.openadsdk.mediation.oA.NP.NP np, final com.bytedance.sdk.openadsdk.mediation.oA.NP.lc lcVar2) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.3.1
                    /* JADX WARN: Can't wrap try/catch for region: R(10:(10:5|6|(1:8)(1:67)|9|(1:11)|12|(1:16)|17|(1:19)|20)|(6:22|23|24|(1:26)(1:31)|27|28)(1:(1:65)(11:49|50|51|(2:53|54)(1:62)|55|56|57|38|(1:40)(1:43)|41|42))|34|35|36|37|38|(0)(0)|41|42) */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x0233  */
                    /* JADX WARN: Removed duplicated region for block: B:63:0x0235  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void run() {
                        /*
                            Method dump skipped, instructions count: 576
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.AnonymousClass3.AnonymousClass1.run():void");
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.EW
            public void EW(com.bytedance.sdk.openadsdk.mediation.oA.NP.NP np, final IOException iOException) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.3.2
                    @Override // java.lang.Runnable
                    public void run() {
                        boolean z3;
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("SdkSettingsHelper", "---- network error, the server has no response, you will try to pull the configuration again later ----, setting request failed ..." + iOException.getMessage());
                        try {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            lc.this.EW(lcVar, new com.bytedance.sdk.openadsdk.mediation.NP.EW(-2, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(-2)), i);
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("SdkSettingsHelper", "----------- network error, re-pull configuration failure ----, >>>>> RetryloadSettingData");
                        } catch (Throwable unused) {
                        }
                        lc.this.bTk.set(false);
                        AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                        int[] iArr3 = iArr;
                        iArr3[0] = 0;
                        iArr2[0] = -2;
                        int i2 = iArr3[0];
                        long currentTimeMillis2 = System.currentTimeMillis();
                        AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                        long j = currentTimeMillis2 - currentTimeMillis;
                        boolean z4 = z;
                        if (i == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        bTk.EW(i2, -2, j, z4, z3, jSONObject, -1L, 0, z2);
                    }
                });
            }
        });
    }

    public static JSONObject NP() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("coppa", com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().YB());
            jSONObject.put("gdpr", dZO());
            jSONObject.put("ccpa", com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().ypP());
            jSONObject.put("personalized_ad", com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().bTk());
            jSONObject.put("lmt", com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().oIF());
            jSONObject.put("tcf_gdpr", com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().dZO());
            jSONObject.put("tcstring", com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().seu());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.optBoolean("remote_log_enabled")) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.EW.lc.Zd.EW
    public void EW(Message message) {
        if (message.what != 1) {
            return;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        if (i == 3) {
            this.AJB.set(false);
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("SdkSettingsHelper", "setting Initiate an attempt to pull configuration requests... mLoadingSuccess:" + this.oIF.get() + "tryCount:" + (i + 1));
        try {
            if (this.oIF.get()) {
                return;
            }
            lc(i2);
        } catch (Throwable unused) {
        }
    }
}
