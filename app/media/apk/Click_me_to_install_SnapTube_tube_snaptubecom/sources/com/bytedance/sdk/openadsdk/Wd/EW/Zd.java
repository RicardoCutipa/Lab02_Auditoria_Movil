package com.bytedance.sdk.openadsdk.Wd.EW;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.Jjt;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Wd.EW.Zd;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd<T extends Zd> implements lc {
    private String AJB;
    private String EW;
    private String NP;
    private String YB;
    private String lc;
    private String oIF;
    private String seu;
    private String ypP;
    private final String Zd = BuildConfig.VERSION_NAME;
    private long oA = System.currentTimeMillis() / 1000;
    private int bTk = 0;
    private int dZO = 0;

    @JProtect
    private JSONObject Jjt() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", 1);
            jSONObject.put(GuardianManager.MODEL, Build.MODEL);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, WDI.oA());
            jSONObject.put("ua", WDI.lc());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private T Mw() {
        return this;
    }

    public static Zd<Zd> NP() {
        return new Zd<>();
    }

    public String AJB() {
        return this.oIF;
    }

    @Override // com.bytedance.sdk.openadsdk.Wd.EW.lc
    @JProtect
    public JSONObject EW() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ad_sdk_version", oIF());
            jSONObject2.put("app_version", WDI.oIF());
            jSONObject2.put(CampaignEx.JSON_KEY_TIMESTAMP, dZO());
            jSONObject2.put("conn_type", Jjt.NP(PS.EW()));
            jSONObject2.put("appid", TextUtils.isEmpty(seu.NP().Zd()) ? "" : seu.NP().Zd());
            jSONObject2.put("device_info", Jjt());
            if (!TextUtils.isEmpty(lc())) {
                jSONObject2.put("type", lc());
            }
            jSONObject2.put("error_code", YB());
            if (!TextUtils.isEmpty(ypP())) {
                jSONObject2.put("error_msg", ypP());
            }
            if (!TextUtils.isEmpty(oA())) {
                jSONObject2.put("rit", oA());
            }
            if (!TextUtils.isEmpty(bTk())) {
                jSONObject2.put(CampaignEx.JSON_KEY_CREATIVE_ID, bTk());
            }
            if (seu() > 0) {
                jSONObject2.put("adtype", seu());
            }
            if (!TextUtils.isEmpty(AJB())) {
                jSONObject2.put("req_id", AJB());
            }
            if (!TextUtils.isEmpty(dms())) {
                jSONObject2.put("extra", dms());
            }
            String Zd = Zd();
            if (TextUtils.isEmpty(Zd)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(Zd);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            }
            if (jSONObject != null) {
                jSONObject.put("os_version_int", Build.VERSION.SDK_INT);
                jSONObject2.put("event_extra", jSONObject.toString());
            } else if (!TextUtils.isEmpty(Zd)) {
                jSONObject2.put("event_extra", Zd);
            }
            if (!TextUtils.isEmpty(Wd())) {
                jSONObject2.put(IntentUtil.DURATION, Wd());
            }
        } catch (Throwable th) {
            ypP.EW("LogStatsBase", th.getMessage());
        }
        return jSONObject2;
    }

    public String Wd() {
        return this.ypP;
    }

    public int YB() {
        return this.dZO;
    }

    public String Zd() {
        return this.YB;
    }

    public String bTk() {
        return this.lc;
    }

    public long dZO() {
        return this.oA;
    }

    public String dms() {
        return this.AJB;
    }

    public String lc() {
        return this.EW;
    }

    public String oA() {
        return this.NP;
    }

    public String oIF() {
        return TextUtils.isEmpty(BuildConfig.VERSION_NAME) ? "" : BuildConfig.VERSION_NAME;
    }

    public int seu() {
        return this.bTk;
    }

    public String ypP() {
        return this.seu;
    }

    public T NP(String str) {
        this.YB = str;
        return Mw();
    }

    public T Zd(String str) {
        this.lc = str;
        return Mw();
    }

    public T bTk(String str) {
        this.seu = str;
        return Mw();
    }

    public T dZO(String str) {
        this.ypP = str;
        return Mw();
    }

    public T lc(String str) {
        this.NP = str;
        return Mw();
    }

    public T oA(String str) {
        this.oIF = str;
        return Mw();
    }

    public T oIF(String str) {
        this.AJB = str;
        return Mw();
    }

    public T NP(int i) {
        this.dZO = i;
        return Mw();
    }

    public T EW(String str) {
        this.EW = str;
        return Mw();
    }

    public T EW(int i) {
        this.bTk = i;
        return Mw();
    }
}
