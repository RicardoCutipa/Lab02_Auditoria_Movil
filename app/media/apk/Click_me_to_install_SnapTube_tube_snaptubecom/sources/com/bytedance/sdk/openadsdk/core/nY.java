package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ad.guardian.GuardianManager;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import o.vi9;
import org.json.JSONObject;
@Deprecated
/* loaded from: classes.dex */
public class nY implements MsH {
    private static final Map<Integer, String> oA = new HashMap<Integer, String>(12) { // from class: com.bytedance.sdk.openadsdk.core.nY.1
        {
            put(1, "abtest");
            put(2, "user_data");
            put(3, "gaid");
            put(4, "apk-sign");
            put(5, "app_set_id_scope");
            put(6, "app_set_id");
            put(7, "installed_source");
            put(8, "app_running_time");
            put(9, "vendor");
            put(10, GuardianManager.MODEL);
            put(11, "user_agent_device");
            put(12, "user_agent_webview");
            put(13, "sys_compiling_time");
            put(14, "sec_did");
            put(15, "url");
            put(16, "X-Argus");
            put(17, "X-Ladon");
            put(18, "X-Khronos");
            put(19, "X-Gorgon");
            put(20, "pangle_m");
            put(21, "screen_height");
            put(22, "screen_width");
            put(23, "rom_version");
            put(24, "carrier_name");
            put(25, "os_version");
            put(26, "conn_type");
            put(27, "boot");
            put(28, "feature_data");
        }
    };
    boolean EW = false;
    boolean NP = false;
    String lc = "com.union_test.internationad";
    String Zd = "8025677";
    private int bTk = 0;

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    /* renamed from: Zd */
    public nY EW(String str) {
        seu.NP().EW(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public int bTk() {
        return seu.NP().fg();
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public MsH lc(int i) {
        seu.NP().lc(i);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    /* renamed from: oA */
    public nY NP(String str) {
        seu.NP().lc(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public int oIF() {
        return this.bTk;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public MsH EW(int i) {
        seu.NP().oA(i);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public MsH NP(int i) {
        seu.NP().NP(i);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public String Zd() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public MsH bTk(int i) {
        seu.NP().EW(i);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public int lc() {
        return seu.NP().seu();
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public String oA() {
        return lc((String) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public MsH EW() {
        com.bytedance.sdk.component.utils.ypP.EW("PangleSDK-6469");
        vi9.c("PangleSDK-6469");
        com.bytedance.sdk.component.utils.ypP.NP();
        com.bytedance.sdk.component.oIF.EW.EW();
        vi9.a();
        com.bytedance.sdk.openadsdk.utils.fg.EW();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public int NP() {
        return seu.NP().dZO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public MsH Zd(int i) {
        seu.NP().bTk(i);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public String lc(String str) {
        int i;
        com.bytedance.sdk.openadsdk.utils.WDI.AJB("getBiddingToken");
        com.bytedance.sdk.openadsdk.core.AJB.lc.EW();
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = false;
            jSONObject.put("is_init", Wd.oA() ? 1 : 0);
            String AJB = PS.Zd().AJB();
            String fg = PS.Zd().fg();
            if (AJB != null && fg != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("version", AJB);
                jSONObject2.put("param", fg);
                jSONObject.put("abtest", jSONObject2);
            }
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, com.bytedance.sdk.openadsdk.utils.WDI.oA());
            jSONObject.put("user_data", fg.EW(TextUtils.isEmpty(str) ? null : new AdSlot.Builder().setCodeId(str).build()));
            jSONObject.put(CampaignEx.JSON_KEY_ST_TS, System.currentTimeMillis() / 1000);
            if (jSONObject.toString().getBytes().length <= 2680) {
                com.bytedance.sdk.openadsdk.core.settings.bTk Zd = PS.Zd();
                if (Zd.MsH("gaid")) {
                    jSONObject.put("gaid", com.bytedance.sdk.openadsdk.UtC.EW.NP.EW.EW().NP());
                }
                Context EW = PS.EW();
                jSONObject.put("apk-sign", com.bytedance.sdk.openadsdk.common.NP.oIF());
                jSONObject.put("app_set_id_scope", com.bytedance.sdk.openadsdk.core.settings.Zd.NP());
                jSONObject.put("app_set_id", com.bytedance.sdk.openadsdk.core.settings.Zd.lc());
                jSONObject.put("installed_source", com.bytedance.sdk.openadsdk.core.settings.Zd.Zd());
                jSONObject.put("app_running_time", (System.currentTimeMillis() - Wd.EW()) / 1000);
                jSONObject.put("rewardedfull_link", com.bytedance.sdk.openadsdk.core.settings.dms.YeO().TTc() ? 1 : 0);
                jSONObject.put("js_render_ver", com.bytedance.sdk.openadsdk.core.seu.ypP.NP());
                jSONObject.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.seu.ypP.lc());
                jSONObject.put("vendor", Build.MANUFACTURER);
                jSONObject.put(GuardianManager.MODEL, Build.MODEL);
                jSONObject.put("user_agent_device", com.bytedance.sdk.openadsdk.utils.WDI.NP());
                jSONObject.put("user_agent_webview", com.bytedance.sdk.openadsdk.utils.WDI.lc());
                jSONObject.put("sys_compiling_time", ypP.NP(EW));
                jSONObject.put("screen_height", jio.Zd(EW));
                jSONObject.put("screen_width", jio.lc(EW));
                jSONObject.put("rom_version", com.bytedance.sdk.openadsdk.utils.rkJ.EW());
                jSONObject.put("carrier_name", com.bytedance.sdk.openadsdk.utils.PVN.EW());
                jSONObject.put("os_version", Build.VERSION.RELEASE);
                jSONObject.put("conn_type", com.bytedance.sdk.openadsdk.utils.WDI.ypP(EW));
                if (Zd.MsH("boot")) {
                    jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                }
                com.bytedance.sdk.openadsdk.utils.WDI.EW(jSONObject);
                com.bytedance.sdk.openadsdk.core.AJB.lc.EW(jSONObject);
                i = oA.size();
            } else {
                i = 2;
            }
            while (i > 0 && jSONObject.toString().getBytes().length > 2680) {
                jSONObject.remove(oA.get(Integer.valueOf(i)));
                i--;
            }
            com.bytedance.sdk.openadsdk.bTk.NP.EW().EW(jSONObject);
            if (com.bytedance.sdk.openadsdk.core.settings.dms.HYR() && com.bytedance.sdk.openadsdk.core.settings.dms.YeO().EW(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN)) {
                z = true;
            }
            JSONObject EW2 = EW(jSONObject, z);
            while (i > 0 && EW2.toString().getBytes().length > 4096) {
                jSONObject.remove(oA.get(Integer.valueOf(i)));
                EW2 = EW(jSONObject, z);
                i--;
            }
            if (com.bytedance.sdk.component.utils.ypP.Zd()) {
                Objects.toString(EW2);
                int length = EW2.toString().getBytes().length;
            }
            Objects.toString(EW2);
            return EW2.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public MsH oA(int i) {
        this.bTk = i;
        return this;
    }

    private JSONObject EW(JSONObject jSONObject, boolean z) {
        JSONObject EW;
        if (z) {
            EW = PangleEncryptManager.encryptType4(jSONObject, new phC(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN));
            rHn.EW(EW);
        } else {
            EW = com.bytedance.sdk.component.utils.EW.EW(jSONObject);
        }
        return EW != null ? EW : new JSONObject();
    }

    @Override // com.bytedance.sdk.openadsdk.core.MsH
    public boolean EW(String str, int i, String str2, String str3, String str4) {
        if (this.lc.equals(PS.EW().getPackageName()) && this.Zd.equals(seu.NP().Zd()) && !TextUtils.isEmpty(str)) {
            try {
                Method EW = com.bytedance.sdk.component.utils.fH.EW("com.bytedance.sdk.openadsdk.TTC3Proxy", "verityPlayable", String.class, Integer.TYPE, String.class, String.class, String.class);
                if (EW != null) {
                    EW.invoke(null, str, Integer.valueOf(i), str2, str3, str4);
                }
            } catch (Throwable unused) {
            }
            return true;
        }
        return false;
    }
}
