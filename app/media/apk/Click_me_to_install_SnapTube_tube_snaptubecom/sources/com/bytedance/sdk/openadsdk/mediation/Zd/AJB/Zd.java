package com.bytedance.sdk.openadsdk.mediation.Zd.AJB;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.dZO;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.seu;
import com.bytedance.sdk.openadsdk.mediation.YB.Mw;
import com.bytedance.sdk.openadsdk.mediation.YB.fg;
import com.bytedance.sdk.openadsdk.mediation.YB.ypP;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oIF;
import com.bytedance.sdk.openadsdk.mediation.dZO.bTk;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mopub.mraid.ImpressionData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd implements EW {
    private String AJB;
    private String EW;
    private long Jjt;
    private int MP;
    private long Mw;
    private long NP;
    private String PVN;
    private String XiW;
    private int YB;
    private String Zd;
    private String bTk;
    private int dZO;
    private int fH;
    private long lc;
    private JSONObject nY;
    private String oA;
    private String oIF;
    private long qcH;
    private String rkJ;
    private String seu;
    private String xW;
    private String ypP = null;
    private int dms = 0;
    private String Wd = "";
    private List<dZO> PS = new CopyOnWriteArrayList();
    private Map<String, Boolean> UtC = new HashMap();
    private final AtomicBoolean du = new AtomicBoolean(false);
    private int fg = 0;
    private Map<String, String> phC = new ConcurrentHashMap();
    private Map<String, List<String>> Ps = new ConcurrentHashMap();
    private boolean rHn = false;
    private Map<String, oIF> MsH = new ConcurrentHashMap();
    private int KW = 0;
    private final List<Object> DF = new CopyOnWriteArrayList();
    private List<seu> WDI = null;
    private AtomicBoolean jio = new AtomicBoolean(false);
    private String Uo = "USD";
    private Boolean vWG = null;
    private final AtomicBoolean uZU = new AtomicBoolean(false);
    private HashSet<String> kso = new HashSet<>(Arrays.asList("media_show_listen", "media_click_listen", "mediation_request", "mediation_request_end", "total_load_fail"));
    private int pi = 16;
    private int ktR = 16;
    private long Yx = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;

    /* JADX INFO: Access modifiers changed from: private */
    public void Zw() {
        if (this.DF.size() > 0) {
            synchronized (this.DF) {
                try {
                    Iterator<Object> it2 = this.DF.iterator();
                    while (it2.hasNext()) {
                        it2.next();
                    }
                    this.DF.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eZ() {
        if (!WDI()) {
            return;
        }
        synchronized (this.PS) {
            try {
                for (dZO dzo : this.PS) {
                    dzo.EW();
                }
                this.PS.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static fg oA() {
        return fg.EW(Zd(), com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
    }

    private boolean vx() {
        Boolean bool = this.UtC.get("active_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public int AJB() {
        return this.pi;
    }

    public int DF() {
        return com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().oIF();
    }

    public boolean Jjt() {
        if (this.YB == 1) {
            return true;
        }
        return false;
    }

    public boolean KW() {
        if (Integer.valueOf(this.seu).intValue() <= 1) {
            return false;
        }
        return true;
    }

    public long MP() {
        return com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().dZO();
    }

    public boolean MsH() {
        try {
            if (Integer.valueOf(this.seu).intValue() <= 0) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public String Mw() {
        return this.ypP;
    }

    public boolean PS() {
        if (!vx()) {
            return false;
        }
        Boolean bool = this.UtC.get("ad_event_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public boolean PVN() {
        if (this.dZO > 0) {
            return true;
        }
        return false;
    }

    public boolean Ps() {
        if (!vx()) {
            return false;
        }
        Boolean bool = this.UtC.get("type_full_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public boolean Uo() {
        if (this.fg == 1) {
            return true;
        }
        return false;
    }

    public boolean UtC() {
        if (!vx()) {
            return false;
        }
        Boolean bool = this.UtC.get("type_banner_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public boolean WDI() {
        if (!com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().oA() && EW()) {
            return true;
        }
        return false;
    }

    public String Wd() {
        return this.Wd;
    }

    public boolean XDO() {
        Boolean bool = this.vWG;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public String XiW() {
        return this.PVN;
    }

    public int YB() {
        return this.ktR;
    }

    public boolean Yx() {
        if (this.KW == 1) {
            return true;
        }
        return false;
    }

    public boolean bTk(String str) {
        return (com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().lc() || com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().oA() || com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().Zd(str) == null) ? false : true;
    }

    public String dZO() {
        return this.oIF;
    }

    public String dms() {
        if (this.EW == null) {
            this.EW = lc().NP(DownloadModel.ETAG);
        }
        return this.EW;
    }

    public boolean du() {
        if (!vx()) {
            return false;
        }
        Boolean bool = this.UtC.get("type_splash_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public String fH() {
        return this.rkJ;
    }

    public boolean fg() {
        if (!vx()) {
            return false;
        }
        Boolean bool = this.UtC.get("type_feed_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public void jio() {
        lc().NP();
        this.EW = null;
    }

    public Map<String, oIF> kso() {
        return this.MsH;
    }

    public String ktR() {
        return this.xW;
    }

    public int nY() {
        return com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().bTk();
    }

    public String oIF() {
        return this.Uo;
    }

    public boolean oKp() {
        return this.jio.get();
    }

    public boolean phC() {
        if (!vx()) {
            return false;
        }
        Boolean bool = this.UtC.get("type_reward_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public boolean pi() {
        if (this.MP == 1) {
            return true;
        }
        return false;
    }

    public int qcH() {
        return this.fH;
    }

    public boolean rHn() {
        if (!vx()) {
            return false;
        }
        Boolean bool = this.UtC.get("type_native_control");
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public String rkJ() {
        return this.XiW;
    }

    public HashSet<String> seu() {
        return this.kso;
    }

    public Map<String, List<String>> uZU() {
        return this.Ps;
    }

    public Map<String, String> vWG() {
        return this.phC;
    }

    public boolean xW() {
        if (!com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().oA() && !com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().lc()) {
            return true;
        }
        return false;
    }

    public long ypP() {
        return this.Yx;
    }

    public static String NP() {
        return "tt_sdk_settings_" + com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().bTk();
    }

    public static String Zd() {
        return "tt_sdk_adn_config_settings_" + com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().bTk();
    }

    private String dZO(JSONObject jSONObject) {
        this.UtC.clear();
        if (jSONObject != null) {
            try {
                if (jSONObject.optBoolean("ad_event_control")) {
                    this.UtC.put("ad_event_control", Boolean.TRUE);
                }
                if (jSONObject.optBoolean("type_banner_control")) {
                    this.UtC.put("type_banner_control", Boolean.TRUE);
                }
                if (jSONObject.optBoolean("type_interaction_control")) {
                    this.UtC.put("type_interaction_control", Boolean.TRUE);
                }
                if (jSONObject.optBoolean("type_interactionfull_control")) {
                    this.UtC.put("type_interactionfull_control", Boolean.TRUE);
                }
                if (jSONObject.optBoolean("type_splash_control")) {
                    this.UtC.put("type_splash_control", Boolean.TRUE);
                }
                if (jSONObject.optBoolean("type_feed_control")) {
                    this.UtC.put("type_feed_control", Boolean.TRUE);
                }
                if (jSONObject.optBoolean("type_reward_control")) {
                    this.UtC.put("type_reward_control", Boolean.TRUE);
                }
                if (jSONObject.optBoolean("type_full_control")) {
                    this.UtC.put("type_full_control", Boolean.TRUE);
                }
                if (jSONObject.optBoolean("type_native_control")) {
                    this.UtC.put("type_native_control", Boolean.TRUE);
                }
                return jSONObject.toString();
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    public static fg lc() {
        return fg.EW(NP(), com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
    }

    private void oIF(JSONObject jSONObject) {
        this.Ps.clear();
        if (jSONObject != null) {
            try {
                Iterator<String> keys = jSONObject.keys();
                if (keys != null) {
                    while (keys.hasNext()) {
                        String next = keys.next();
                        JSONArray optJSONArray = jSONObject.optJSONArray(next);
                        ArrayList arrayList = new ArrayList();
                        if (optJSONArray != null) {
                            for (int i = 0; i < optJSONArray.length(); i++) {
                                if (optJSONArray.get(i) != null) {
                                    arrayList.add(optJSONArray.get(i).toString());
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(next) && !arrayList.isEmpty()) {
                            this.Ps.put(next, arrayList);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public boolean EW() {
        return this.du.get();
    }

    public boolean oA(String str) {
        return com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().lc(str);
    }

    private String oA(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.YB = jSONObject.optInt("fetch_ad_type", 0);
            return jSONObject.toString();
        }
        return null;
    }

    public oA EW(String str) {
        return com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().Zd(str);
    }

    public long NP(String str) {
        oA EW = EW(str);
        if (EW != null) {
            return EW.DF();
        }
        return 3000L;
    }

    public com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW Zd(String str) {
        return com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().NP(str);
    }

    public com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW lc(String str) {
        return com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().NP(str);
    }

    private void Zd(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (jSONObject.has("ad_disable")) {
            this.vWG = Boolean.valueOf(jSONObject.optBoolean("ad_disable", false));
        } else {
            this.vWG = Boolean.FALSE;
        }
        lc().EW("ad_disable", this.vWG.booleanValue());
    }

    private String lc(JSONObject jSONObject) {
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                this.MsH.put(next, oIF.EW(next, jSONObject.optJSONObject(next)));
            }
            return jSONObject.toString();
        }
        return null;
    }

    public boolean EW(String str, int i) {
        oA Zd;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().oA() || (Zd = com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().Zd(str)) == null || Zd.XiW() == i;
    }

    public String bTk() {
        return this.bTk;
    }

    private void NP(JSONObject jSONObject) {
        if (jSONObject.has("perf_con")) {
            try {
                JSONObject optJSONObject = jSONObject.optJSONObject("perf_con");
                if (optJSONObject != null) {
                    EW(optJSONObject, (String) null);
                    lc().EW("perf_con", optJSONObject.toString());
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void bTk(JSONObject jSONObject) {
        this.phC.clear();
        this.fg = 0;
        if (jSONObject == null) {
            return;
        }
        this.fg = jSONObject.optInt("if_sample", 0);
        JSONObject optJSONObject = jSONObject.optJSONObject("call_stack_path");
        if (optJSONObject != null) {
            try {
                Iterator<String> keys = optJSONObject.keys();
                if (keys != null) {
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String optString = optJSONObject.optString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(optString)) {
                            this.phC.put(next, optString);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.AJB.EW
    @JProtect
    public void EW(JSONObject jSONObject, boolean z) {
        String EW;
        String EW2;
        String EW3;
        if (jSONObject == null) {
            return;
        }
        try {
            this.EW = jSONObject.optString(DownloadModel.ETAG);
            this.NP = jSONObject.optLong("max_age");
            this.lc = System.currentTimeMillis() + this.NP;
            this.Zd = jSONObject.optString("ab_version");
            this.oA = jSONObject.optString("ab_params");
            this.bTk = jSONObject.optString(ImpressionData.COUNTRY);
            this.Uo = jSONObject.optString(ImpressionData.CURRENCY, "USD");
            this.oIF = jSONObject.optString("transparent_params");
            this.fH = jSONObject.optInt("if_test");
            this.rkJ = jSONObject.optString("muid");
            this.XiW = jSONObject.optString("union_uuid");
            this.PVN = jSONObject.optString("union_uuid_source");
            Mw.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), jSONObject.optString("did"));
            this.dZO = jSONObject.optInt("if_get_detail_return");
            this.seu = jSONObject.optString("ecpm_precision_level");
            this.AJB = jSONObject.optString("fetch_primerit_level");
            String optString = jSONObject.optString("url");
            this.ypP = jSONObject.optString("app_abtest");
            this.dms = jSONObject.optInt("innerLog", 0);
            this.Wd = jSONObject.optString("app_log_url");
            this.Jjt = jSONObject.optLong("break_request_times", 0L);
            this.Mw = jSONObject.optLong("break_request_hold_time", 10000L);
            this.MP = jSONObject.optInt("ex_info", 0);
            this.xW = jSONObject.optString("ex_");
            this.KW = jSONObject.optInt("if_enable_label", 0);
            Zd(jSONObject);
            NP(jSONObject);
            com.bytedance.sdk.openadsdk.mediation.Zd.oA.EW.EW().EW(this.Jjt, this.Mw);
            JSONObject optJSONObject = jSONObject.optJSONObject("supervisor_feature");
            if (optJSONObject != null) {
                ypP.EW(true);
                ypP.EW(optJSONObject);
            } else {
                ypP.EW(false);
            }
            com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().lc(jSONObject.optJSONObject("app_common_config"));
            com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().EW(jSONObject.optJSONObject("adn_init_conf"));
            com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().NP(jSONObject.optJSONObject("adn_config"));
            String EW4 = EW(jSONObject.optJSONArray("adn_control_conf"));
            String oA = oA(jSONObject.optJSONObject("poor_network_config"));
            com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().EW(jSONObject.optJSONArray("rit_conf"));
            String dZO = dZO(jSONObject.optJSONObject("module_disable_control"));
            JSONObject optJSONObject2 = jSONObject.optJSONObject("call_stack_conf");
            bTk(optJSONObject2);
            JSONObject optJSONObject3 = jSONObject.optJSONObject("custom_adn_feature");
            oIF(optJSONObject3);
            JSONObject optJSONObject4 = jSONObject.optJSONObject("label_outputs");
            this.nY = optJSONObject4;
            String lc = lc(optJSONObject4);
            fg lc2 = lc();
            lc2.EW(DownloadModel.ETAG, this.EW);
            lc2.EW("max_age", this.NP);
            lc2.EW("max_expire_time", this.lc);
            lc2.EW("ab_version", this.Zd);
            lc2.EW("ab_params", this.oA);
            lc2.EW(ImpressionData.COUNTRY, this.bTk);
            lc2.EW(ImpressionData.CURRENCY, this.Uo);
            lc2.EW("transparent_params", this.oIF);
            lc2.EW("if_test", this.fH);
            lc2.EW("muid", this.rkJ);
            lc2.EW("union_uuid", this.XiW);
            lc2.EW("union_uuid_source", this.PVN);
            lc2.EW("network_permission", this.dZO);
            lc2.EW("ecpm_precision_level", this.seu);
            lc2.EW("fetch_primerit_level", this.AJB);
            lc2.EW("app_abtest", this.ypP);
            lc2.EW("module_control", dZO);
            lc2.EW("tt_app_log_url", this.Wd);
            lc2.EW("break_request_times", this.Jjt);
            lc2.EW("break_request_hold_time", this.Mw);
            lc2.EW("ex_info", this.MP);
            lc2.EW("if_enable_label", this.KW);
            lc2.EW("key_supervisor_feature", optJSONObject != null ? optJSONObject.toString() : "");
            if (optJSONObject2 != null) {
                lc2.EW("call_stack", optJSONObject2.toString());
            } else {
                lc2.EW("call_stack", "");
            }
            if (optJSONObject3 != null) {
                lc2.EW("custom_adn_feature", optJSONObject3.toString());
            } else {
                lc2.EW("custom_adn_feature", "");
            }
            if (optString != null && !TextUtils.isEmpty(optString)) {
                String EW5 = com.bytedance.sdk.openadsdk.mediation.YB.NP.EW(optString);
                if (EW5 != null) {
                    lc2.EW("server_dist_host", EW5);
                }
            } else {
                lc2.oIF("server_dist_host");
            }
            if (EW4 != null && (EW3 = com.bytedance.sdk.openadsdk.mediation.YB.NP.EW(EW4)) != null) {
                lc2.EW("adn_control_conf", EW3);
            }
            if (oA != null) {
                lc2.EW("network_conf", oA);
            }
            if (!TextUtils.isEmpty(lc) && (EW2 = com.bytedance.sdk.openadsdk.mediation.YB.NP.EW(lc)) != null) {
                lc2.EW("label_outputs", EW2);
            }
            if (!TextUtils.isEmpty(this.xW) && (EW = com.bytedance.sdk.openadsdk.mediation.YB.NP.EW(this.xW)) != null) {
                lc2.EW("ex_", EW);
            }
            lc2.EW("is_config_from_assert", z);
            lc2.EW("has_config_in_sp", true);
            NP(false);
        } catch (Throwable unused) {
            NP(false);
        }
    }

    public void NP(final boolean z) {
        if (this.uZU.compareAndSet(false, true)) {
            this.qcH = SystemClock.elapsedRealtime();
        }
        final boolean xW = xW();
        new com.bytedance.sdk.openadsdk.mediation.seu.EW().EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW(), new com.bytedance.sdk.openadsdk.mediation.Zd.Zd.EW() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd.1
            @Override // com.bytedance.sdk.openadsdk.mediation.Zd.Zd.EW
            public void EW() {
                int i;
                String str;
                long j;
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("PAGMediationSDK_SDK_Init", "MSDK init finish.........hasConfig:" + xW);
                if (xW) {
                    if (!Zd.this.du.get()) {
                        Zd.this.du.set(true);
                        int EW = com.bytedance.sdk.openadsdk.mediation.seu.EW.EW();
                        long elapsedRealtime = SystemClock.elapsedRealtime() - com.bytedance.sdk.openadsdk.mediation.seu.NP.EW();
                        long lc = com.bytedance.sdk.openadsdk.mediation.seu.NP.lc() - com.bytedance.sdk.openadsdk.mediation.seu.NP.EW();
                        long lc2 = Zd.this.qcH - com.bytedance.sdk.openadsdk.mediation.seu.NP.lc();
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - Zd.this.qcH;
                        if (!com.bytedance.sdk.openadsdk.mediation.seu.lc.NP()) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "------ == ---- Report sdk_init_end");
                            com.bytedance.sdk.openadsdk.mediation.seu.lc.EW(elapsedRealtime, EW, z ? 1 : 0, lc, lc2, elapsedRealtime2);
                            i = EW;
                            str = PAGUserInfoForSegment.TAG;
                            j = elapsedRealtime;
                        } else {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "------------ normal report to sdk_init_end");
                            boolean z2 = z;
                            i = EW;
                            str = PAGUserInfoForSegment.TAG;
                            j = elapsedRealtime;
                            bTk.EW(elapsedRealtime, EW, z2 ? 1 : 0, -1L, lc, lc2, elapsedRealtime2);
                        }
                        Zd.this.Zw();
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(str, "sdk init end, duration: " + j + ", initAdnCount: " + i + ", isFromLocalConfig: " + z);
                    }
                    lc.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc()).EW(new com.bytedance.sdk.openadsdk.mediation.NP.Zd.lc() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd.1.1
                        @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.lc
                        public void EW(List<String> list) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMediationSDK_SDK_Init", "initialized update pangle configuration");
                        }
                    });
                    Zd.this.eZ();
                    if (com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP()) {
                        com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().NP();
                        com.bytedance.sdk.openadsdk.mediation.seu.EW.NP();
                    }
                }
            }
        });
    }

    public void oIF(String str) {
        try {
            fg lc = lc();
            if (MBridgeConstans.API_REUQEST_CATEGORY_APP.equals(str)) {
                this.UtC.put("active_control", Boolean.TRUE);
                lc.EW("all_active_control", true);
                return;
            }
            this.UtC.put("active_control", Boolean.FALSE);
            lc.EW("all_active_control", false);
        } catch (Exception unused) {
        }
    }

    public boolean dZO(String str) {
        oA Zd;
        Map<Integer, List<Jjt>> PS;
        if (com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().oA()) {
            return true;
        }
        return (TextUtils.isEmpty(str) || (Zd = com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().Zd(str)) == null || (PS = Zd.PS()) == null || PS.size() == 0) ? false : true;
    }

    private void EW(JSONObject jSONObject, String str) {
        boolean z = jSONObject != null;
        if (jSONObject == null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    jSONObject = new JSONObject(str);
                }
            } catch (Throwable unused) {
                return;
            }
        }
        if (jSONObject != null) {
            if (jSONObject.has("perf_con_net_max_request")) {
                this.pi = jSONObject.optInt("perf_con_net_max_request", 16);
            }
            if (jSONObject.has("perf_con_log_net_max_request")) {
                this.ktR = jSONObject.optInt("perf_con_log_net_max_request", 16);
            }
            if (jSONObject.has("perf_con_net_connection_time_out")) {
                this.Yx = jSONObject.optLong("perf_con_net_connection_time_out", ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            }
            if (z) {
                com.bytedance.sdk.openadsdk.mediation.bTk.EW.EW().NP().EW(this.pi);
                com.bytedance.sdk.openadsdk.mediation.bTk.EW.EW().lc().EW(this.ktR);
                com.bytedance.sdk.openadsdk.mediation.bTk.EW.EW().Zd().EW(this.pi);
                com.bytedance.sdk.openadsdk.mediation.bTk.EW.EW().Zd().EW(this.Yx);
            }
            if (jSONObject.has("perf_con_high_priority_event")) {
                String optString = jSONObject.optString("perf_con_high_priority_event");
                if (TextUtils.isEmpty(optString)) {
                    JSONArray jSONArray = new JSONArray(optString);
                    HashSet<String> hashSet = new HashSet<>(jSONArray.length());
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string = jSONArray.getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            hashSet.add(string);
                        }
                    }
                    this.kso = hashSet;
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.AJB.EW
    public void EW(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.optInt("state_code") != 30004) {
            return;
        }
        fg lc = lc();
        this.NP = jSONObject.optLong("max_age");
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.NP;
        this.lc = currentTimeMillis + j;
        lc.EW("max_age", j);
        lc.EW("max_expire_time", this.lc);
        Zd(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.AJB.EW
    @JProtect
    public void EW(boolean z) {
        JSONObject Wd;
        try {
            fg lc = lc();
            if (!lc.oA("has_config_in_sp") && (Wd = com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().Wd()) != null) {
                JSONObject NP = com.bytedance.sdk.openadsdk.mediation.YB.NP.NP(Wd);
                if (NP != null) {
                    Wd = NP;
                }
                int optInt = Wd.optInt("state_code");
                String optString = Wd.optString("message");
                if (optInt != 20000 || TextUtils.isEmpty(Wd.toString())) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, "decrypt or analyze errors: stateCode =" + optInt + ", msg =" + optString);
                } else {
                    Wd.optJSONObject("adn_init_conf");
                    if (!Wd.optString("app_id").equals(com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().bTk())) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, "local configuration Appid or AppKey illegal");
                    } else {
                        EW(Wd, true);
                        com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().EW((JSONObject) null);
                        if (!z) {
                            NP(true);
                            return;
                        }
                        this.jio.set(true);
                        List<seu> list = this.WDI;
                        if (list == null || list.isEmpty()) {
                            return;
                        }
                        for (seu seuVar : this.WDI) {
                            seuVar.EW();
                        }
                        this.WDI = null;
                        return;
                    }
                }
            }
            com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().EW((JSONObject) null);
            this.EW = lc.NP(DownloadModel.ETAG);
            this.NP = lc.Zd("max_age");
            this.lc = lc.Zd("max_expire_time");
            this.Zd = lc.NP("ab_version");
            this.oA = lc.NP("ab_params");
            this.bTk = lc.NP(ImpressionData.COUNTRY);
            this.Uo = lc.NP(ImpressionData.CURRENCY);
            this.oIF = lc.NP("transparent_params");
            this.fH = lc.lc("if_test");
            this.rkJ = lc.NP("muid");
            this.XiW = lc.NP("union_uuid");
            this.PVN = lc.NP("union_uuid_source");
            this.dZO = lc.lc("network_permission");
            this.seu = lc.NP("ecpm_precision_level");
            this.AJB = lc.NP("fetch_primerit_level");
            this.Wd = lc.NP("tt_app_log_url");
            this.Jjt = lc.NP("break_request_times", 0L);
            this.Mw = lc.NP("break_request_hold_time", 10000L);
            this.MP = lc.NP("ex_info", 0);
            this.KW = lc.NP("if_enable_label", 0);
            com.bytedance.sdk.openadsdk.mediation.Zd.oA.EW.EW().EW(this.Jjt, this.Mw);
            if (!TextUtils.isEmpty(lc.NP("app_abtest"))) {
                this.ypP = lc.NP("app_abtest");
            }
            try {
                if (!TextUtils.isEmpty(lc.NP("perf_con"))) {
                    EW((JSONObject) null, lc.NP("perf_con"));
                }
            } catch (Throwable unused) {
            }
            String NP2 = lc.NP("network_conf");
            if (!TextUtils.isEmpty(NP2)) {
                oA(new JSONObject(NP2));
            }
            com.bytedance.sdk.openadsdk.mediation.AJB.lc.EW.EW().bTk();
            String NP3 = lc.NP("adn_control_conf");
            if (!TextUtils.isEmpty(NP3)) {
                if (!NP3.startsWith("[") && !NP3.startsWith("{")) {
                    NP3 = com.bytedance.sdk.openadsdk.mediation.YB.NP.NP(NP3);
                }
                EW(new JSONArray(NP3));
            }
            String NP4 = lc.NP("module_control");
            if (!TextUtils.isEmpty(NP4)) {
                dZO(new JSONObject(NP4));
            }
            boolean oA = lc.oA("all_active_control");
            if (oA) {
                this.UtC.put("active_control", Boolean.valueOf(oA));
            }
            String NP5 = lc.NP("call_stack");
            if (!TextUtils.isEmpty(NP5)) {
                bTk(new JSONObject(NP5));
            }
            String NP6 = lc.NP("custom_adn_feature");
            if (!TextUtils.isEmpty(NP6)) {
                oIF(new JSONObject(NP6));
            }
            String NP7 = lc.NP("key_supervisor_feature");
            if (!TextUtils.isEmpty(NP7)) {
                ypP.EW(true);
                ypP.EW(new JSONObject(NP7));
            } else {
                ypP.EW(false);
            }
            String NP8 = lc.NP("label_outputs");
            if (!TextUtils.isEmpty(NP8)) {
                if (!NP8.startsWith("[") && !NP8.startsWith("{")) {
                    NP8 = com.bytedance.sdk.openadsdk.mediation.YB.NP.NP(NP8);
                }
                if (!TextUtils.isEmpty(NP8)) {
                    JSONObject jSONObject = new JSONObject(NP8);
                    this.nY = jSONObject;
                    lc(jSONObject);
                }
            }
            String NP9 = lc.NP("ex_");
            if (!TextUtils.isEmpty(NP9) && !NP9.startsWith("[") && !NP9.startsWith("{")) {
                this.xW = com.bytedance.sdk.openadsdk.mediation.YB.NP.NP(NP9);
            }
            if (lc.bTk("ad_disable")) {
                this.vWG = Boolean.valueOf(lc.oA("ad_disable"));
            }
            if (!z) {
                NP(true);
                return;
            }
            this.jio.set(true);
            List<seu> list2 = this.WDI;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            for (seu seuVar2 : this.WDI) {
                seuVar2.EW();
            }
            this.WDI = null;
        } catch (Throwable unused2) {
            if (!z) {
                NP(true);
                return;
            }
            this.jio.set(true);
            List<seu> list3 = this.WDI;
            if (list3 == null || list3.isEmpty()) {
                return;
            }
            for (seu seuVar3 : this.WDI) {
                seuVar3.EW();
            }
            this.WDI = null;
        }
    }

    @JProtect
    private String EW(JSONArray jSONArray) {
        JSONArray optJSONArray;
        if (jSONArray != null) {
            ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.Zd.bTk.NP> concurrentHashMap = new ConcurrentHashMap<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("break_request_error_code")) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        arrayList.add(optJSONArray.optString(i2));
                    }
                    com.bytedance.sdk.openadsdk.mediation.Zd.bTk.NP np = new com.bytedance.sdk.openadsdk.mediation.Zd.bTk.NP();
                    np.EW(optJSONObject.optLong("break_request_duration"));
                    np.EW(arrayList);
                    concurrentHashMap.put(optJSONObject.optString("adn_name"), np);
                }
            }
            com.bytedance.sdk.openadsdk.mediation.Zd.bTk.lc.EW().EW(concurrentHashMap);
            return jSONArray.toString();
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.bTk.lc.EW().EW(null);
        return null;
    }

    public List<String> EW(List<String> list) {
        if (list != null && list.size() > 0) {
            if (com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().oA()) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW.EW().Zd(str) == null) {
                    arrayList.add(str);
                }
            }
            if (arrayList.size() > 0) {
                return arrayList;
            }
        }
        return null;
    }

    public void EW(dZO dzo) {
        if (dzo == null) {
            return;
        }
        if (WDI()) {
            dzo.EW();
            return;
        }
        synchronized (this.PS) {
            try {
                if (!this.PS.contains(dzo)) {
                    this.PS.add(dzo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void EW(seu seuVar) {
        if (this.jio.get()) {
            seuVar.EW();
            return;
        }
        if (this.WDI == null) {
            this.WDI = Collections.synchronizedList(new ArrayList());
        }
        this.WDI.add(seuVar);
    }
}
