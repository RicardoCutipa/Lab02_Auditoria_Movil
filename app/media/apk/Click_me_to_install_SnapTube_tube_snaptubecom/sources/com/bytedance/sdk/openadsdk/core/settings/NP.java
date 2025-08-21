package com.bytedance.sdk.openadsdk.core.settings;

import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    public int AJB;
    public boolean DF;
    public String EW;
    public int Jjt;
    public boolean KW;
    public int MP;
    public int MsH;
    public int Mw;
    public int NP;
    public int PS;
    public int PVN;
    public int Ps;
    public int Uo;
    public int UtC;
    public boolean WDI;
    public int Wd;
    public int XiW;
    public int YB;
    public int Zd;
    public int bTk;
    public int dZO;
    public int dms;
    public int du;
    public int fH;
    public int fg;
    public int jio;
    public String kso;
    public JSONObject ktR;
    public int lc;
    public boolean nY;
    public int oA;
    public int oIF;
    public boolean phC;
    public String pi;
    public long qcH;
    public List<String> rHn;
    public int rkJ;
    public int seu;
    public int uZU;
    public int vWG;
    public int xW;
    public int ypP;

    public NP(JSONObject jSONObject) {
        this.NP = 1;
        this.lc = 1;
        this.Zd = 2;
        this.oA = 1;
        this.bTk = 100;
        this.oIF = 0;
        this.dZO = 2;
        this.seu = 1;
        this.AJB = 3;
        this.YB = 30;
        this.ypP = 30;
        this.dms = 1;
        this.Wd = 1;
        this.Jjt = 2;
        this.Mw = 1500;
        this.PS = 2;
        this.UtC = 3500;
        this.du = 0;
        this.fg = 5;
        this.phC = false;
        this.Ps = 0;
        this.fH = 2;
        this.rkJ = -1;
        this.XiW = 0;
        this.PVN = 0;
        this.MsH = 5;
        this.KW = true;
        this.nY = false;
        this.DF = false;
        this.MP = 0;
        this.xW = -1;
        this.WDI = false;
        this.jio = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
        this.Uo = 2;
        this.vWG = 1000;
        this.uZU = 1;
        new JSONObject();
        this.ktR = jSONObject;
        if (jSONObject == null) {
            return;
        }
        this.EW = jSONObject.optString("code_id");
        this.NP = jSONObject.optInt("auto_play", 1);
        this.xW = jSONObject.optInt("endcard_close_time", -1);
        this.lc = jSONObject.optInt("voice_control", 1);
        this.Zd = jSONObject.optInt("rv_preload", 2);
        this.oA = jSONObject.optInt("nv_preload", 1);
        this.bTk = Math.min(100, Math.max(0, jSONObject.optInt("proportion_watching", 100)));
        this.oIF = jSONObject.optInt("skip_time_displayed", 0);
        this.dZO = jSONObject.optInt("video_skip_result", 2);
        this.seu = jSONObject.optInt("reg_creative_control", 1);
        this.AJB = jSONObject.optInt("play_bar_show_time", 3);
        int optInt = jSONObject.optInt("rv_skip_time", 30);
        this.YB = optInt;
        if (optInt < 0) {
            this.YB = 30;
        }
        this.dms = jSONObject.optInt("voice_control", 2);
        this.Wd = jSONObject.optInt("if_show_win", 1);
        this.Jjt = jSONObject.optInt("sp_preload", 2);
        this.Mw = jSONObject.optInt("stop_time", 1500);
        this.PS = jSONObject.optInt("native_playable_delay", 2);
        this.UtC = jSONObject.optInt("time_out_control", -1);
        this.rkJ = jSONObject.optInt("playable_close_time", -1);
        this.du = jSONObject.optInt("playable_reward_type", 0);
        this.Ps = jSONObject.optInt("reward_is_callback", 0);
        int optInt2 = jSONObject.optInt("iv_skip_time", 5);
        this.fg = optInt2;
        if (optInt2 < 0) {
            this.fg = 5;
        }
        EW(jSONObject.optJSONArray("parent_tpl_ids"));
        this.fH = jSONObject.optInt("slot_type", 2);
        this.phC = jSONObject.optBoolean("close_on_click", false);
        this.XiW = jSONObject.optInt("allow_system_back", 0);
        this.PVN = jSONObject.optInt("splash_skip_time", 0);
        this.MsH = jSONObject.optInt("splash_image_count_down_time", 5);
        this.nY = jSONObject.optBoolean("splash_count_down_time_off", false);
        this.DF = jSONObject.optBoolean("splash_close_on_click", false);
        int optInt3 = jSONObject.optInt("splash_load_strategy", 0);
        this.MP = optInt3;
        if (optInt3 < 0 || optInt3 > 1) {
            this.MP = 0;
        }
        this.KW = jSONObject.optBoolean("allow_mediaview_click", true);
        int optInt4 = jSONObject.optInt("total_time_out", MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
        this.jio = optInt4;
        if (optInt4 <= 0 || optInt4 > 1800000) {
            this.jio = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
        }
        int optInt5 = jSONObject.optInt("req_parallel_num", 2);
        this.Uo = optInt5;
        if (optInt5 <= 0 || optInt5 > 4) {
            this.Uo = 2;
        }
        this.vWG = jSONObject.optInt("bidding_token_tmax", 1000);
        int optInt6 = jSONObject.optInt("ad_load_type", 1);
        this.uZU = optInt6;
        if (optInt6 <= 0 || optInt6 > 2) {
            this.uZU = 1;
        }
        this.WDI = jSONObject.optBoolean("is_mediation", false);
        if (!EW(this.lc)) {
            this.lc = 1;
        }
        if (!EW(this.dms)) {
            this.dms = 1;
        }
        this.qcH = jSONObject.optLong("waterfall_id");
        String optString = jSONObject.optString("waterfall_version");
        this.kso = optString;
        this.pi = optString;
        this.ypP = jSONObject.optInt("multi_rv_skip_time", 30);
    }

    private static boolean EW(int i) {
        return i == 1 || i == 2;
    }

    public void EW(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        this.rHn = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                this.rHn.add(jSONArray.get(i).toString());
            } catch (Exception unused) {
                return;
            }
        }
    }

    public NP(String str, int i) {
        this.NP = 1;
        this.lc = 1;
        this.Zd = 2;
        this.oA = 1;
        this.bTk = 100;
        this.oIF = 0;
        this.dZO = 2;
        this.seu = 1;
        this.AJB = 3;
        this.YB = 30;
        this.ypP = 30;
        this.dms = 1;
        this.Wd = 1;
        this.Jjt = 2;
        this.Mw = 1500;
        this.PS = 2;
        this.UtC = 3500;
        this.du = 0;
        this.fg = 5;
        this.phC = false;
        this.Ps = 0;
        this.fH = 2;
        this.rkJ = -1;
        this.XiW = 0;
        this.PVN = 0;
        this.MsH = 5;
        this.KW = true;
        this.nY = false;
        this.DF = false;
        this.MP = 0;
        this.xW = -1;
        this.WDI = false;
        this.jio = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
        this.Uo = 2;
        this.vWG = 1000;
        this.uZU = 1;
        this.ktR = new JSONObject();
        this.EW = str;
        this.lc = i;
    }
}
