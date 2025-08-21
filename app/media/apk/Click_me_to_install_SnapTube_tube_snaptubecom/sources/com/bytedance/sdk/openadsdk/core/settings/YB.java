package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.rHn;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.KW;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.PVN;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ad.guardian.GuardianManager;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import o.g05;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class YB extends com.bytedance.sdk.component.dZO.dZO {
    private final EW EW;
    private final AJB NP;
    private final Set<oA> lc;

    /* loaded from: classes.dex */
    public interface EW {
        void EW(boolean z);
    }

    public YB(EW ew, AJB ajb, oA... oAVarArr) {
        super("SetF");
        HashSet hashSet = new HashSet();
        this.lc = hashSet;
        this.EW = ew;
        this.NP = ajb;
        hashSet.addAll(Arrays.asList(oAVarArr));
    }

    private JSONObject NP(JSONObject jSONObject) {
        return com.bytedance.sdk.component.utils.EW.EW(jSONObject);
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d("TTAD.SdkSettingsFetch", "Start Try");
        int EW2 = rHn.EW(PS.EW(), 0L);
        if (EW2 == 0) {
            Log.d("TTAD.SdkSettingsFetch", "No net");
            this.EW.EW(false);
            return;
        }
        final com.bytedance.sdk.openadsdk.Wd.EW.oA oAVar = new com.bytedance.sdk.openadsdk.Wd.EW.oA(1);
        JSONObject EW3 = EW(EW2);
        com.bytedance.sdk.component.oIF.NP.Zd NP = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().NP();
        try {
            String EW4 = com.bytedance.sdk.openadsdk.dZO.Zd.EW(NP, WDI.Zd("/api/ad/union/sdk/settings/"));
            NP.NP(EW4);
            NP.NP("User-Agent", WDI.lc());
            oAVar.EW(EW4);
        } catch (Exception unused) {
        }
        String jSONObject = NP(EW3).toString();
        if (PS.Zd().oKp() && KW.EW().oIF() == 1) {
            WDI.EW("Pangle_Debug_Mode", jSONObject, PS.EW());
        }
        NP.EW(jSONObject, PS.Zd().PS());
        oAVar.EW(NP.Zd()).EW();
        NP.EW(6);
        NP.EW("setting");
        com.bytedance.sdk.openadsdk.Mw.lc.EW(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.core.settings.YB.1
            @Override // com.bytedance.sdk.openadsdk.Mw.Zd
            public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                com.bytedance.sdk.openadsdk.Mw.NP.EW ew = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                ew.NP("settings_fetch");
                return ew;
            }
        });
        NP.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.core.settings.YB.2
            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                JSONObject jSONObject2;
                int optInt;
                int EW5 = np.EW();
                String Zd = np.Zd();
                if (PS.Zd().oKp() && KW.EW().oIF() == 1) {
                    WDI.EW("Pangle_Debug_Mode", Zd, PS.EW());
                }
                if (np.bTk() && !TextUtils.isEmpty(Zd)) {
                    oAVar.lc(Zd).EW(EW5).EW(true);
                    String str = null;
                    try {
                        jSONObject2 = new JSONObject(Zd);
                    } catch (JSONException unused2) {
                        jSONObject2 = null;
                    }
                    if (jSONObject2 != null && (optInt = jSONObject2.optInt("cypher", -1)) != -1) {
                        if (optInt == 3) {
                            str = com.bytedance.sdk.component.utils.EW.lc(jSONObject2.optString("message"));
                            if (!TextUtils.isEmpty(str)) {
                                try {
                                    jSONObject2 = new JSONObject(str);
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                        try {
                            YB.this.EW(str, np.lc());
                        } catch (Throwable unused4) {
                        }
                        try {
                            YB.this.EW(jSONObject2);
                            PS.Zd().EW(System.currentTimeMillis());
                            com.bytedance.sdk.openadsdk.Mw.lc.NP(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.core.settings.YB.2.1
                                @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                    com.bytedance.sdk.openadsdk.Mw.NP.EW ew = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                    ew.NP("settings_fetch");
                                    return ew;
                                }
                            });
                        } catch (Throwable unused5) {
                        }
                        YB.this.EW.EW(true);
                        com.bytedance.sdk.openadsdk.core.YB.EW.EW();
                        return;
                    }
                } else {
                    com.bytedance.sdk.openadsdk.Mw.lc.lc(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.core.settings.YB.2.2
                        @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                        public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                            com.bytedance.sdk.openadsdk.Mw.NP.EW ew = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                            ew.NP("settings_fetch");
                            return ew;
                        }
                    });
                }
                oAVar.lc(Zd).EW(EW5).Zd(np.NP()).EW(np.bTk());
                YB.this.EW.EW(false);
            }

            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                oAVar.Zd(iOException != null ? iOException.getMessage() : null).EW(false);
                YB.this.EW.EW(false);
                com.bytedance.sdk.openadsdk.core.YB.EW.EW();
                com.bytedance.sdk.openadsdk.Mw.lc.lc(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.core.settings.YB.2.3
                    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                        com.bytedance.sdk.openadsdk.Mw.NP.EW ew = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                        ew.NP("settings_fetch");
                        return ew;
                    }
                });
            }
        });
        DeviceUtils.YB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(String str, Map<String, String> map) {
        int i = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                HashMap hashMap = new HashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        hashMap.put(key.toLowerCase(Locale.US), entry.getValue());
                    }
                }
                int parseInt = Integer.parseInt((String) hashMap.get("active-control"));
                long parseLong = Long.parseLong((String) hashMap.get(CampaignEx.JSON_KEY_ST_TS));
                String str2 = (String) hashMap.get("pst");
                String a = g05.a(str + parseInt + parseLong);
                if (a != null) {
                    if (a.equalsIgnoreCase(str2)) {
                        i = parseInt;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        seu.EW(i);
    }

    public static JSONObject EW(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            bTk Zd = PS.Zd();
            jSONObject.put(GuardianManager.MODEL, Build.MODEL);
            jSONObject.put("device_city", WDI.Jjt());
            if (Zd.MsH("gaid")) {
                jSONObject.put("gaid", com.bytedance.sdk.openadsdk.UtC.EW.NP.EW.EW().NP());
            }
            jSONObject.put("gdpr", com.bytedance.sdk.openadsdk.core.seu.NP().seu());
            jSONObject.put("coppa", com.bytedance.sdk.openadsdk.core.seu.NP().dZO());
            jSONObject.put("ccpa", com.bytedance.sdk.openadsdk.core.seu.NP().fg());
            if (Zd.MsH("mcc")) {
                jSONObject.put("mcc", PVN.NP());
            }
            Context EW2 = PS.EW();
            jSONObject.put("conn_type", WDI.oIF(i));
            int i2 = 1;
            jSONObject.put("os", 1);
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("aos_api_level", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("language", com.bytedance.sdk.openadsdk.core.ypP.NP());
            jSONObject.put("time_zone", WDI.UtC());
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, WDI.oA());
            if (!WDI.EW()) {
                i2 = 2;
            }
            jSONObject.put("position", i2);
            jSONObject.put("app_version", WDI.oIF());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.ypP.lc(EW2));
            String Zd2 = com.bytedance.sdk.openadsdk.core.seu.NP().Zd();
            if (Zd2 != null) {
                jSONObject.put("app_id", Zd2);
            }
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put(CampaignEx.JSON_KEY_ST_TS, currentTimeMillis);
            String str = "";
            if (Zd2 != null) {
                str = Zd2.concat(String.valueOf(currentTimeMillis)).concat(BuildConfig.VERSION_NAME);
            }
            jSONObject.put("req_sign", com.bytedance.sdk.component.utils.oA.EW(str));
            jSONObject.put("tcstring", dms.lc(EW2));
            jSONObject.put("tcf_gdpr", dms.NP(EW2));
            jSONObject.put("lmt", DeviceUtils.lc());
            jSONObject.put("locale_language", DeviceUtils.Zd());
            jSONObject.put("channel", "main");
            JSONObject oA = Zd.oA();
            if (oA != null) {
                jSONObject.put("digest", oA);
            }
            jSONObject.put("data_time", Zd.bTk());
            jSONObject.put("app_set_id_scope", Zd.NP());
            jSONObject.put("app_set_id", Zd.lc());
            jSONObject.put("installed_source", Zd.Zd());
            if (Zd.MsH("gaid")) {
                jSONObject.put("did", com.bytedance.sdk.openadsdk.core.ypP.EW(PS.EW()));
            }
            String oA2 = com.bytedance.sdk.openadsdk.core.seu.NP().oA();
            if (!TextUtils.isEmpty(oA2)) {
                jSONObject.put("mediation", oA2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public boolean EW(@NonNull JSONObject jSONObject) {
        this.NP.EW(jSONObject);
        for (oA oAVar : this.lc) {
            if (oAVar != null) {
                oAVar.EW(jSONObject);
            }
        }
        return this.NP.lc;
    }

    public static boolean EW() {
        return BinderPoolService.EW;
    }
}
