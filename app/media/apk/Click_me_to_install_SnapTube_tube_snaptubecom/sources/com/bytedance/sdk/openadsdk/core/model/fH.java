package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.xW;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.snaptube.extractor.pluginlib.models.Format;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.pubnative.library.request.PubnativeAsset;
import o.e05;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class fH extends UtC {
    private String BNu;
    private boolean Bp;
    private int DF;
    private JSONObject Er;
    private boolean FEW;
    private int Fm;
    private JSONObject Fs;
    private JSONObject HYR;
    private rHn Ig;
    private int JWZ;
    private int Jd;
    private int Jjt;
    private int Jr;
    private XiW KO;
    private lc KW;
    private String MP;
    private PS Me;
    private Jjt Mw;
    private JSONObject OfG;
    private boolean PKB;
    private Jjt PS;
    private int PVN;
    private int Prr;
    private String Ps;
    private com.bytedance.sdk.openadsdk.core.ypP.bTk.EW QPg;
    private int QXx;
    private String Qz;
    private int TTc;
    private String UtC;
    private com.bytedance.sdk.openadsdk.core.ypP.bTk.EW VPP;
    private String VS;
    private String WDI;
    private int Wd;
    private int Ws;
    private boolean XDO;
    private AdSlot XS;
    private String XiW;
    private ypP YG;
    private com.bytedance.sdk.openadsdk.core.dms.EW YeO;
    private e05 Yx;
    private boolean Zw;
    private int aHt;
    private String aKF;
    private volatile boolean av;
    private String bG;
    private String bfb;
    private boolean bv;
    private int by;
    private String chG;
    public long dZO;
    private int dms;
    private String du;
    private String eUA;
    private int eZ;
    private int eg;
    private String fH;
    private int ke;
    private int kso;
    private e05 ktR;
    private Map<String, Object> ltG;
    private String ly;
    private YB nY;
    private dms nv;
    private e05 oKp;
    private String oO;
    private phC oPi;
    private UtC.EW ob;
    private int pW;
    private int pi;
    private long qcH;
    private String rHn;
    private String rkJ;
    private String sZ;
    private int tKy;
    private boolean uF;
    private Zd vn;
    private boolean vx;
    private boolean wtv;
    private int xPu;
    private String xW;
    private String xp;
    private String yf;
    private int yh;
    private boolean zFT;
    private String zLM;
    private oA ztV;
    private final List<Jjt> seu = new ArrayList();
    private final List<String> AJB = new ArrayList();
    private final List<FilterWord> YB = new ArrayList();
    private final xW ypP = xW.NP();
    public boolean oIF = false;
    private List<String> fg = new ArrayList();
    private List<String> phC = new ArrayList();
    private String MsH = MBridgeConstans.ENDCARD_URL_TYPE_PL;
    private String jio = "";
    private int Uo = 0;
    private int vWG = 2;
    private int uZU = 0;
    private int AVU = 0;
    private int sq = 1;
    private seu QK = new seu();
    private int gJT = -200;
    private int XN = 0;
    private int Gx = 1;
    private int Dz = 0;
    private int oKG = 0;
    private int ds = 0;
    private int fYV = 1;
    private int Xlf = 1;
    private float Do = 100.0f;
    private int ZdT = 2;
    private int Pfm = 1;
    private int TgP = 0;
    private int xQO = -1;
    private long xS = -1;
    private int Kps = 0;
    private boolean NG = false;
    private int xU = 0;
    private int amr = 50;
    private int GQq = -1;

    private com.bytedance.sdk.openadsdk.core.ypP.bTk.EW HWR() {
        XiW uZU = uZU();
        if (uZU == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.ypP.bTk.EW Zd = new com.bytedance.sdk.openadsdk.core.ypP.bTk.EW().EW(uZU.EW()).NP(uZU.NP()).lc(uZU.lc()).Zd(uZU.Zd());
        return Zd.oA(KO() + "_v3");
    }

    private static double bTk(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    private com.bytedance.sdk.openadsdk.core.ypP.bTk.EW lUZ() {
        UtC.EW Uo = Uo();
        if (Uo == null) {
            return null;
        }
        return UtC.EW.NP(Uo, String.valueOf(KO()));
    }

    public static boolean oIF(UtC utC) {
        if (utC == null) {
            return false;
        }
        int Gx = utC.Gx();
        return utC.ZdT() || Gx == 5 || Gx == 15 || Gx == 50;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public oA AJB() {
        return this.ztV;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String AVU() {
        return this.rHn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Abv() {
        this.bv = true;
    }

    public int Ax() {
        return this.Dz;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public JSONObject BNu() {
        if (this.OfG == null) {
            try {
                if (!TextUtils.isEmpty(this.WDI)) {
                    this.OfG = new JSONObject(this.WDI);
                }
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.ypP.EW("MaterialMeta", e.getMessage());
            }
        }
        return this.OfG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean Bp() {
        e05 e05Var = this.ktR;
        if (e05Var == null || e05Var.A() != 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public AdSlot DF() {
        return this.XS;
    }

    public String DKb() {
        return this.chG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean DQ() {
        return this.EW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public JSONObject Do() {
        JSONObject Xlf = Xlf();
        JSONObject UtC = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().UtC(String.valueOf(KO()));
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(Xlf);
            jSONObject.put("creatives", jSONArray);
            jSONObject.put("did", 1);
            jSONObject.put("processing_time_ms", 100);
            jSONObject.put("request_id", "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");
            jSONObject.put("s_receive_ts", 1);
            jSONObject.put("s_send_ts", 1);
            jSONObject.put("status_code", 20000);
            jSONObject.put("core_settings", UtC);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.ypP.EW("MaterialMeta", "toJsonObjPlus", e.getMessage());
        }
        return jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String Dz() {
        return this.VS;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(boolean z) {
        this.XDO = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public double Er() {
        return bTk(BNu());
    }

    public String FD() {
        return this.aKF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public List<Jjt> FEW() {
        return this.seu;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean Fm() {
        return this.Bp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public Map<String, Object> Fs() {
        return this.ltG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public xW GQq() {
        return this.ypP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Gx() {
        return this.DF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean HYR() {
        return this.av;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public JSONObject Ig() {
        return this.HYR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int JWZ() {
        int i = this.JWZ;
        if (i > 0) {
            return i;
        }
        return 20;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String Jd() {
        return this.du;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public rHn Jjt() {
        return this.Ig;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Jr() {
        return this.xQO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int KO() {
        JSONObject BNu = BNu();
        if (BNu == null) {
            return 0;
        }
        return BNu.optInt("rit", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int KW() {
        if (ZdT()) {
            return 5;
        }
        if (sZ() != 100.0f || Ps() == 2) {
            return 0;
        }
        return this.XN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean Kg() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Kps() {
        if (this.xQO < 0) {
            JSONObject BNu = BNu();
            if (BNu != null) {
                this.xQO = BNu.optInt("ad_slot_type", 0);
            } else {
                this.xQO = 0;
            }
        }
        return this.xQO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Lac() {
        try {
            JSONObject BNu = BNu();
            if (BNu == null) {
                return 0;
            }
            return BNu.optInt("rec_clk", 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int MOF() {
        return this.xU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int MP() {
        return this.gJT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Me() {
        JSONObject jSONObject = this.HYR;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.optInt("easy_playable_skip_duration", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int MsH() {
        return this.oKG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Mw() {
        return this.Wd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    @Nullable
    public String NG() {
        lc XN = XN();
        if (XN != null && !TextUtils.isEmpty(XN.EW())) {
            return XN.EW();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(boolean z) {
        this.vx = z;
    }

    public int NS() {
        return this.yh;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String OfG() {
        return this.Ps;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Oj() {
        e05 e05Var = this.ktR;
        if (e05Var != null && !TextUtils.isEmpty(e05Var.N())) {
            try {
                if (this.ktR.N().contains("style_id")) {
                    this.uF = true;
                    this.oO = Uri.parse(this.ktR.N()).getQueryParameters("style_id").get(0);
                    return;
                }
                this.uF = false;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.NP(th.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public com.bytedance.sdk.openadsdk.core.ypP.bTk.EW Opr() {
        return this.QPg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean PKB() {
        if (DF() == null || DF().getDurationSlotType() != 8 || !TgP()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int PS() {
        return this.Jjt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void PVN(String str) {
        this.bG = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public com.bytedance.sdk.openadsdk.core.dms.EW Pfm() {
        return this.YeO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Prr() {
        if (this.Xlf != 2) {
            this.Xlf = 1;
        }
        return this.Xlf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Ps() {
        int i = this.Wd;
        if (i == 5 || i == 6 || i == 33) {
            return 1;
        }
        if (PKB()) {
            return 2;
        }
        return this.vWG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String QK() {
        return this.MsH;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean QPg() {
        if (Kps() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int QXx() {
        return this.tKy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Qw() {
        if (this.GQq < 0) {
            try {
                JSONObject BNu = BNu();
                if (BNu != null) {
                    this.GQq = BNu.optInt("is_drop_to_retargeting_sample", 0);
                } else {
                    this.GQq = 0;
                }
            } catch (Throwable unused) {
                this.GQq = 0;
            }
        }
        return this.GQq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Qz() {
        this.av = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String Rif() {
        return this.bG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean Sp() {
        return this.zFT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean TTc() {
        return this.NG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean TgP() {
        if (this.Kps == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public UtC.EW Uo() {
        return this.ob;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int UtC() {
        return this.Pfm;
    }

    public int UuK() {
        return this.fYV;
    }

    public String VF() {
        return this.XiW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean VPP() {
        if (Kps() == 5) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean VS() {
        if (this.seu.isEmpty()) {
            return false;
        }
        if (this.DF == 4 && this.seu.size() < 3) {
            return false;
        }
        for (Jjt jjt : this.seu) {
            if (!jjt.oA()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String VdK() {
        JSONObject BNu;
        if (this.xp == null && (BNu = BNu()) != null) {
            this.xp = BNu.optString(BidResponsedEx.KEY_CID, "");
        }
        return this.xp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean WDI() {
        return Yep() == 100 || this.Wd == 20;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public long Wd() {
        Zd zd = this.vn;
        if (zd == null) {
            return 0L;
        }
        return zd.lc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int Ws() {
        return this.Ws;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int XDO() {
        return this.Fm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public lc XN() {
        return this.KW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public YB XS() {
        return this.nY;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void XiW(String str) {
        this.zLM = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public JSONObject Xlf() {
        JSONObject lc;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("interaction_type", ktR());
            jSONObject.put(UtC.Zd, wCI());
            jSONObject.put("interaction_method", PS());
            jSONObject.put(UtC.lc, bT());
            jSONObject.put(UtC.oA, XDO());
            jSONObject.put("target_url", eZ());
            jSONObject.put("app_log_url", gJT());
            jSONObject.put("gecko_id", Dz());
            jSONObject.put("extension", Ig());
            jSONObject.put("ad_id", QK());
            jSONObject.put("source", pi());
            jSONObject.put("app_name", VF());
            jSONObject.put("screenshot", ds());
            jSONObject.put("dislike_control", eUP());
            jSONObject.put("play_bar_show_time", MP());
            jSONObject.put("play_bar_style", KW());
            jSONObject.put("if_block_lp", Ax());
            jSONObject.put("cache_sort", UuK());
            jSONObject.put("if_sp_cache", thc());
            jSONObject.put("render_control", Ps());
            jSONObject.put("mrc_report", this.ke);
            jSONObject.put("isMrcReportFinish", this.av);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(PubnativeAsset.CALL_TO_ACTION, du());
            jSONObject2.put("other", UtC());
            jSONObject.put("set_click_type", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(CampaignEx.JSON_KEY_REWARD_NAME, fg());
            jSONObject3.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, phC());
            jSONObject.put("reward_data", jSONObject3);
            if (!TextUtils.isEmpty(bTk()) && !TextUtils.isEmpty(oIF())) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("adchoices_icon", bTk());
                jSONObject4.put("adchoices_url", oIF());
                jSONObject.put("dsp_adchoices", jSONObject4);
            }
            Jjt vx = vx();
            if (vx != null && !TextUtils.isEmpty(vx.EW())) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("url", vx.EW());
                jSONObject5.put("height", vx.lc());
                jSONObject5.put("width", vx.NP());
                jSONObject.put("icon", jSONObject5);
            }
            Jjt Zw = Zw();
            if (Zw != null && !TextUtils.isEmpty(Zw.EW())) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("url", Zw.EW());
                jSONObject6.put("height", Zw.lc());
                jSONObject6.put("width", Zw.NP());
                jSONObject.put("cover_image", jSONObject6);
            }
            JSONObject fYV = fYV();
            if (fYV != null) {
                jSONObject.put("session_params", fYV);
            }
            seu nY = nY();
            if (nY != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("click_upper_content_area", nY.EW);
                jSONObject7.put("click_upper_non_content_area", nY.NP);
                jSONObject7.put("click_lower_content_area", nY.lc);
                jSONObject7.put("click_lower_non_content_area", nY.Zd);
                jSONObject7.put("click_button_area", nY.oA);
                jSONObject7.put("click_video_area", nY.bTk);
                jSONObject.put("click_area", jSONObject7);
            }
            oA AJB = AJB();
            if (AJB != null) {
                jSONObject.put("arbitrage_interceptor_params", AJB.dZO());
            }
            AdSlot DF = DF();
            if (DF != null) {
                jSONObject.put("adslot", DF.toJsonObj());
            }
            List<Jjt> FEW = FEW();
            if (FEW != null) {
                JSONArray jSONArray = new JSONArray();
                for (Jjt jjt : FEW) {
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("url", jjt.EW());
                    jSONObject8.put("height", jjt.lc());
                    jSONObject8.put("width", jjt.NP());
                    jSONObject8.put("image_preview", jjt.bTk());
                    jSONObject8.put("image_key", jjt.oIF());
                    jSONArray.put(jSONObject8);
                }
                jSONObject.put(AppearanceType.IMAGE, jSONArray);
            }
            List<String> ltG = ltG();
            if (ltG != null) {
                JSONArray jSONArray2 = new JSONArray();
                for (String str : ltG) {
                    jSONArray2.put(str);
                }
                jSONObject.put("show_url", jSONArray2);
            }
            List<String> ob = ob();
            if (ob != null) {
                JSONArray jSONArray3 = new JSONArray();
                for (String str2 : ob) {
                    jSONArray3.put(str2);
                }
                jSONObject.put(CampaignEx.JSON_KEY_CLICK_URL, jSONArray3);
            }
            List<String> eUA = eUA();
            if (eUA != null) {
                JSONArray jSONArray4 = new JSONArray();
                for (String str3 : eUA) {
                    jSONArray4.put(str3);
                }
                jSONObject.put("play_start", jSONArray4);
            }
            jSONObject.put("phone_num", Jd());
            jSONObject.put("title", OfG());
            jSONObject.put(PubnativeAsset.DESCRIPTION, AVU());
            jSONObject.put(Format.Fields.EXT, yh());
            jSONObject.put("image_mode", Gx());
            jSONObject.put("cover_click_area", Yep());
            jSONObject.put("intercept_flag", NS());
            jSONObject.put("button_text", sq());
            jSONObject.put("ad_logo", hN());
            jSONObject.put("video_adaptation", MsH());
            jSONObject.put("feed_video_opentype", fH());
            jSONObject.put("orientation", Prr());
            jSONObject.put("aspect_ratio", sZ());
            lc XN = XN();
            if (XN != null) {
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("app_name", XN.NP());
                jSONObject9.put(CampaignEx.JSON_KEY_PACKAGE_NAME, XN.lc());
                jSONObject9.put(DownloadModel.DOWNLOAD_URL, XN.EW());
                jSONObject9.put("score", XN.Zd());
                jSONObject9.put("comment_num", XN.oA());
                jSONObject9.put(CampaignEx.JSON_KEY_APP_SIZE, XN.bTk());
                jSONObject9.put("app_category", XN.oIF());
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject9);
            }
            YB XS = XS();
            if (XS != null) {
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put("deeplink_url", XS.EW());
                jSONObject10.put("fallback_url", XS.NP());
                jSONObject10.put("fallback_type", XS.lc());
                jSONObject.put(CampaignEx.JSON_KEY_DEEP_LINK_URL, jSONObject10);
            }
            phC drW = drW();
            if (drW != null && (lc = drW.lc()) != null) {
                jSONObject.put("oem", lc);
            }
            List<FilterWord> chG = chG();
            if (chG != null) {
                JSONArray jSONArray5 = new JSONArray();
                for (FilterWord filterWord : chG) {
                    JSONObject NP = NP(filterWord);
                    if (NP != null) {
                        jSONArray5.put(NP);
                    }
                }
                jSONObject.put("filter_words", jSONArray5);
            }
            Jjt().EW(jSONObject);
            jSONObject.put("count_down", fo());
            jSONObject.put("expiration_time", oKG());
            e05 nv = nv();
            if (nv != null) {
                jSONObject.put("video", nv.o());
            }
            e05 bfb = bfb();
            if (bfb != null) {
                jSONObject.put("h265_video", bfb.o());
            }
            jSONObject.put("video_encode_type", QXx());
            JSONObject jSONObject11 = new JSONObject();
            jSONObject11.put("if_send_click", qcH());
            jSONObject.put("download_conf", jSONObject11);
            if (Fs() != null) {
                JSONObject jSONObject12 = new JSONObject();
                Set<Map.Entry<String, Object>> entrySet = Fs().entrySet();
                if (!entrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : entrySet) {
                        jSONObject12.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject12);
            }
            UtC.EW Uo = Uo();
            if (Uo != null) {
                JSONObject jSONObject13 = new JSONObject();
                jSONObject13.put("id", Uo.bTk());
                jSONObject13.put("md5", Uo.oIF());
                jSONObject13.put("url", Uo.dZO());
                jSONObject13.put("data", Uo.seu());
                jSONObject13.put("diff_data", Uo.AJB());
                jSONObject13.put("version", Uo.oA());
                jSONObject13.put("dynamic_creative", Uo.YB());
                jSONObject13.put("engine_version", Uo.dms());
                jSONObject13.put("ugen_data", Uo.PS());
                jSONObject13.put("ugen_md5", Uo.Mw());
                jSONObject13.put("ugen_url", Uo.Jjt());
                jSONObject.put("tpl_info", jSONObject13);
            }
            XiW xiW = this.KO;
            if (xiW != null) {
                jSONObject.put("tpl_info_v3", xiW.bTk());
            }
            jSONObject.put("dynamic_creative", nsq());
            jSONObject.put("creative_extra", xW());
            jSONObject.put("market_url", DKb());
            jSONObject.put("auction_price", PVN());
            jSONObject.put("ad_info", FD());
            jSONObject.put("is_package_open", aKF());
            jSONObject.put("playable_duration_time", JWZ());
            jSONObject.put("playable_endcard_close_time", xPu());
            jSONObject.put("endcard_close_time", Ws());
            JSONObject jSONObject14 = new JSONObject();
            jSONObject14.put("render_sequence", rkJ());
            jSONObject14.put("backup_render_control", XiW());
            jSONObject14.put("reserve_time", ke());
            jSONObject14.put("render_thread", av());
            jSONObject.put("render", jSONObject14);
            if (this.Me == null) {
                PS ps = new PS();
                this.Me = ps;
                ps.EW("");
                this.Me.EW(10L);
                this.Me.NP(20L);
                this.Me.lc(10L);
                this.Me.Zd(20L);
            }
            JSONObject jSONObject15 = new JSONObject();
            jSONObject15.put("onlylp_loading_maxtime", this.Me.EW());
            jSONObject15.put("straight_lp_showtime", this.Me.NP());
            jSONObject15.put("onlyagg_loading_maxtime", this.Me.lc());
            jSONObject15.put("straight_agg_showtime", this.Me.Zd());
            jSONObject15.put("loading_text", this.Me.oA());
            jSONObject.put("interaction_method_params", jSONObject15);
            JSONObject jSONObject16 = new JSONObject();
            jSONObject16.put("splash_clickarea", ypP());
            jSONObject16.put("splash_layout_id", dms());
            jSONObject16.put("load_wait_time", Wd());
            jSONObject.put("splash_control", jSONObject16);
            if (TgP()) {
                jSONObject.put("dsp_html", this.Qz);
            }
            if (ZdT()) {
                jSONObject.put("vast_json", this.YeO.AJB());
            }
            jSONObject.put("dsp_material_type", bv());
            jSONObject.put("deep_link_appname", this.rkJ);
            jSONObject.put("landing_page_download_clicktype", this.PVN);
            dms dmsVar = this.nv;
            if (dmsVar != null) {
                jSONObject.put("dsp_style", dmsVar.oA());
            }
            jSONObject.put("jump_probability", this.Jr);
            jSONObject.put("identificationOverlayContent", this.zLM);
            if (this.QPg != null) {
                JSONObject jSONObject17 = new JSONObject();
                jSONObject17.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, this.QPg.EW(this.VPP));
                jSONObject.put("ugen", jSONObject17);
            }
            jSONObject.put("preload_h5_type", MOF());
            jSONObject.put("hasReportShow", this.zFT);
            jSONObject.put("endcard_creative", this.bG);
            jSONObject.put("image_stay", this.by);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public Zd YB() {
        return this.vn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean YG() {
        if (ZdT() || eUP() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean YeO() {
        if (this.ke == 1) {
            return true;
        }
        return false;
    }

    public int Yep() {
        return this.pi;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean YoF() {
        return this.bv;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean Yx() {
        if (this.pW == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean Zd() {
        return this.XDO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean ZdT() {
        int i = this.Kps;
        if ((i == 1 || i == 3) && Pfm() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public Jjt Zw() {
        return this.PS;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean aHt() {
        return this.oIF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int aKF() {
        return this.TTc;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[RETURN] */
    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean amr() {
        /*
            r3 = this;
            boolean r0 = r3.bG()
            r1 = 0
            if (r0 != 0) goto L2f
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            r2 = 100
            int r0 = r0.nextInt(r2)
            boolean r2 = r3.ZdT()
            if (r2 == 0) goto L21
            com.bytedance.sdk.openadsdk.core.model.dms r2 = r3.nv
            if (r2 == 0) goto L2a
            int r2 = r2.NP()
            goto L2b
        L21:
            boolean r2 = com.bytedance.sdk.openadsdk.core.model.rHn.NP(r3)
            if (r2 != 0) goto L2a
            int r2 = r3.Jr
            goto L2b
        L2a:
            r2 = 0
        L2b:
            if (r0 >= r2) goto L2f
            r0 = 1
            return r0
        L2f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.model.fH.amr():boolean");
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int av() {
        return this.QXx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean bG() {
        if (this.ypP.EW > 0) {
            return true;
        }
        return false;
    }

    public int bT() {
        return this.aHt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public e05 bfb() {
        return this.Yx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int bv() {
        return this.Kps;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void by() {
        this.ypP.Zd();
        oIF(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public List<FilterWord> chG() {
        return this.YB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean ck() {
        if (this.xQO <= 0) {
            this.xQO = Kps();
        }
        int i = this.xQO;
        if ((i == 7 || i == 8) && !oIF(this) && PS() != 21 && this.by == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public com.bytedance.sdk.openadsdk.core.ypP.bTk.EW cl() {
        return this.VPP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean dZO() {
        return (TextUtils.isEmpty(bTk()) || TextUtils.isEmpty(oIF())) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int dms() {
        if (nt()) {
            return 5;
        }
        if (TgP()) {
            return 4;
        }
        Zd zd = this.vn;
        if (zd == null) {
            return 1;
        }
        return zd.NP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public phC drW() {
        return this.oPi;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean ds() {
        return this.FEW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int du() {
        return this.ZdT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean eO() {
        return this.wtv;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public List<String> eUA() {
        return this.AJB;
    }

    public int eUP() {
        return this.uZU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String eZ() {
        return this.UtC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int eg() {
        return this.TgP;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            UtC utC = (UtC) obj;
            if (this.MsH.equals(utC.QK()) && this.WDI.equals(utC.yh())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int fH() {
        return this.ds;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public JSONObject fYV() {
        return this.Fs;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String fg() {
        return this.jio;
    }

    public int fo() {
        return this.kso;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String gJT() {
        return this.xW;
    }

    public int hN() {
        return this.Gx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void irZ() {
        this.PKB = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int jio() {
        return this.Jd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int ke() {
        return this.eg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void kso(int i) {
        this.amr = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int ktR() {
        return this.dms;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void lc(boolean z) {
        this.Zw = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public List<String> ltG() {
        return this.fg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String ly() {
        return this.rkJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public seu nY() {
        return this.QK;
    }

    public JSONObject nsq() {
        return this.Er;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean nt() {
        List<Integer> lc;
        if (Uo() != null && (lc = Uo().lc()) != null && lc.contains(57)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public e05 nv() {
        return this.oKp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean oA() {
        return this.vx;
    }

    public com.bytedance.sdk.component.adexpress.EW.lc.Zd oEn() {
        UtC.EW Uo = Uo();
        if (Uo == null) {
            return null;
        }
        return UtC.EW.EW(Uo, String.valueOf(KO()));
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public long oKG() {
        return this.qcH;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean oKp() {
        if (this.aHt == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean oO() {
        if (Kps() == 7) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String oPi() {
        return this.zLM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public List<String> ob() {
        return this.phC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public long pW() {
        return this.dZO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int pZ() {
        return this.amr;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int phC() {
        return this.Uo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void pi(int i) {
        this.by = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void qcH(int i) {
        this.xU = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean rHn() {
        return this.Dz == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void rkJ(String str) {
        this.BNu = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public float sZ() {
        if (this.Do <= 0.0f) {
            this.Do = 100.0f;
        }
        return (this.Do * 1000.0f) / 1000.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public PS seu() {
        return this.Me;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String sq() {
        if (!TextUtils.isEmpty(this.fH)) {
            return this.fH;
        }
        Context EW = com.bytedance.sdk.openadsdk.core.PS.EW();
        int ktR = ktR();
        if (ktR != 2 && ktR != 3) {
            if (ktR != 4) {
                if (ktR != 8) {
                    return this.fH;
                }
            } else if (EW != null) {
                return com.bytedance.sdk.component.utils.du.EW(EW, "tt_video_download_apk");
            } else {
                return this.fH;
            }
        }
        if (EW != null) {
            return com.bytedance.sdk.component.utils.du.EW(EW, "tt_video_mobile_go_detail");
        }
        return this.fH;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String tKy() {
        return this.Qz;
    }

    public int thc() {
        return this.Prr;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean uF() {
        if (Kps() == 8) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean uKl() {
        return this.uF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void uZU(int i) {
        this.Jr = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean uqo() {
        return this.PKB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean vWG() {
        UtC.EW ew = this.ob;
        if (ew != null) {
            return !TextUtils.isEmpty(ew.dms());
        }
        int i = this.AVU;
        return i == 9 || i == 10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int vn() {
        return this.PVN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public Jjt vx() {
        return this.Mw;
    }

    public int wCI() {
        return this.pW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean wtv() {
        dms dmsVar;
        if (!ZdT() || bG() || (dmsVar = this.nv) == null || dmsVar.EW() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int xPu() {
        return this.xPu;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public dms xQO() {
        return this.nv;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int xS() {
        return this.eZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String xU() {
        JSONObject BNu;
        String str = this.yf;
        if (TextUtils.isEmpty(str) && (BNu = BNu()) != null) {
            str = BNu.optString("req_id", "");
            MsH(str);
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String xW() {
        return this.eUA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean xp() {
        if (ZdT() && !bG()) {
            int nextInt = new Random().nextInt(100);
            dms dmsVar = this.nv;
            if (dmsVar != null && nextInt < dmsVar.lc()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String xs() {
        return this.oO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public com.bytedance.sdk.component.seu.NP.EW yf() {
        com.bytedance.sdk.component.seu.NP.EW ew = new com.bytedance.sdk.component.seu.NP.EW();
        ew.EW(this.Jd);
        ew.NP(this.MsH);
        ew.EW(yh());
        return ew;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String yh() {
        return this.WDI;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int ypP() {
        Zd zd = this.vn;
        if (zd == null) {
            return 2;
        }
        return zd.EW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean zFT() {
        int i = this.Wd;
        if ((i == 2 || i == 1) && 3 == this.dms) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public boolean zLM() {
        if (Kps() != 3 && Kps() != 4) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String ztV() {
        return this.BNu;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void AJB(int i) {
        this.Gx = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void DF(int i) {
        this.eg = Math.max(0, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(oA oAVar) {
        this.ztV = oAVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Jjt(int i) {
        this.Prr = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void MP(int i) {
        this.QXx = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void MsH(int i) {
        this.xPu = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Mw(int i) {
        this.pi = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(com.bytedance.sdk.openadsdk.core.ypP.bTk.EW ew) {
        this.VPP = ew;
        com.bytedance.sdk.openadsdk.core.ypP.EW.NP.EW().EW(ew, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void PS(int i) {
        this.Jd = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String PVN() {
        return this.sZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Uo(int i) {
        this.PVN = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void UtC(int i) {
        this.pW = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void WDI(int i) {
        this.TgP = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Wd(int i) {
        this.fYV = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int XiW() {
        return this.sq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void YB(int i) {
        this.XN = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Zd(int i) {
        this.vWG = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String bTk() {
        return this.bfb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void dZO(boolean z) {
        this.zFT = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void du(int i) {
        this.dms = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void fH(int i) {
        this.Xlf = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void fg(int i) {
        this.aHt = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void jio(int i) {
        this.tKy = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public e05 kso() {
        return this.ktR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void lc(int i) {
        this.Uo = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void nY(int i) {
        this.ke = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oA(String str) {
        this.bfb = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void phC(int i) {
        this.Fm = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String pi() {
        return this.MP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int qcH() {
        ypP ypp = this.YG;
        if (ypp == null) {
            return 0;
        }
        return ypp.EW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void rHn(int i) {
        this.kso = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public int rkJ() {
        return this.AVU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void seu(boolean z) {
        this.wtv = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public XiW uZU() {
        return this.KO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void xW(int i) {
        this.eZ = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void ypP(int i) {
        this.yh = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void AJB(String str) {
        this.eUA = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(PS ps) {
        this.Me = ps;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Jjt(String str) {
        this.Ps = str;
    }

    public void MsH(String str) {
        this.yf = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Mw(String str) {
        this.rHn = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void PS(String str) {
        this.fH = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void PVN(int i) {
        this.JWZ = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void UtC(String str) {
        this.MsH = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Wd(String str) {
        this.du = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void XiW(int i) {
        this.TTc = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void YB(String str) {
        this.MP = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Zd(boolean z) {
        this.FEW = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void bTk(String str) {
        this.ly = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void dZO(String str) {
        this.aKF = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void du(String str) {
        this.xW = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void fH(String str) {
        this.rkJ = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void fg(String str) {
        this.WDI = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void lc(Jjt jjt) {
        this.seu.add(jjt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oA(int i) {
        this.Dz = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public String oIF() {
        return this.ly;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void phC(String str) {
        this.VS = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void rHn(String str) {
        this.Qz = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void rkJ(int i) {
        this.uZU = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void seu(String str) {
        this.sZ = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void ypP(String str) {
        this.XiW = str;
    }

    private String KW(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return com.bytedance.sdk.component.oA.lc.lc.lc.EW(str);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("MaterialMeta", "generate icon key error", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void AJB(boolean z) {
        this.NP = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(com.bytedance.sdk.openadsdk.core.ypP.bTk.EW ew) {
        this.QPg = ew;
        com.bytedance.sdk.openadsdk.core.ypP.EW.NP.EW().EW(ew, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(int i) {
        this.Wd = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Ps(int i) {
        this.DF = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Zd(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.dms = 4;
        this.MsH = jSONObject.optString("id");
        this.MP = jSONObject.optString("source");
        lc lcVar = new lc();
        this.KW = lcVar;
        lcVar.lc(jSONObject.optString("pkg_name"));
        this.KW.NP(jSONObject.optString("name"));
        this.KW.EW(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void bTk(int i) {
        this.ds = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void dZO(int i) {
        this.sq = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void dms(int i) {
        this.gJT = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void lc(JSONObject jSONObject) {
        this.Fs = jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oA(JSONObject jSONObject) {
        this.HYR = jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oIF(boolean z) {
        this.Bp = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void seu(int i) {
        this.oKG = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void vWG(int i) {
        this.Kps = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.ZdT = 2;
        } else {
            this.ZdT = (int) d;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void Ps(String str) {
        this.chG = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void bTk(boolean z) {
        this.oIF = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void dms(String str) {
        this.UtC = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void lc(e05 e05Var) {
        this.Yx = e05Var;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oA(boolean z) {
        this.NG = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oIF(String str) {
        this.jio = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(Zd zd) {
        this.vn = zd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void lc(long j) {
        this.dZO = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void oIF(int i) {
        this.AVU = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(rHn rhn) {
        this.Ig = rhn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void KW(int i) {
        this.Ws = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(JSONObject jSONObject) {
        this.Er = jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(int i) {
        EW(i, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(Jjt jjt) {
        this.PS = jjt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(int i, int i2) {
        this.Jjt = i;
        this.Wd = i;
        if (this.XS == null) {
            this.Wd = 0;
            return;
        }
        if (i2 <= 0) {
            i2 = Kps();
        }
        if (this.XS.getNativeAdType() != 3 && this.XS.getDurationSlotType() != 3 && i2 != 3) {
            if (this.XS.getNativeAdType() != 7 && this.XS.getNativeAdType() != 8 && this.XS.getDurationSlotType() != 7 && this.XS.getDurationSlotType() != 8 && i2 != 7 && i2 != 8) {
                if (rHn.NP(this)) {
                    this.Wd = 4;
                    return;
                }
                if (this.Jjt == 4 && !rHn.NP(this)) {
                    this.Wd = 0;
                }
                if (i >= 5) {
                    this.Wd = 0;
                    return;
                } else if (this.Jjt == 2 && ktR() != 3) {
                    this.Wd = 0;
                    return;
                } else if (i == 0 || (i == 1 && ktR() != 3)) {
                    this.Wd = 0;
                    return;
                } else {
                    return;
                }
            } else if (rHn.lc(this)) {
                this.Wd = 12;
                return;
            } else if (rHn.NP(this)) {
                this.Wd = 9;
                return;
            } else {
                if (this.Jjt == 5 && !Mw.lc(this)) {
                    this.Wd = 7;
                }
                if (this.Jjt == 6 && !Mw.NP(this)) {
                    this.Wd = 7;
                }
                if (this.Jjt == 8 && Yep() != 100) {
                    this.Wd = 7;
                }
                if (this.Jjt == 19 && TextUtils.isEmpty(this.UtC)) {
                    this.Wd = 7;
                }
                if (this.Jjt == 20 && TextUtils.isEmpty(this.UtC)) {
                    this.Wd = 7;
                }
                if (i < 5) {
                    this.Wd = 7;
                    return;
                }
                return;
            }
        }
        this.Wd = 14;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(long j) {
        this.qcH = j;
    }

    private JSONObject NP(FilterWord filterWord) {
        if (filterWord == null) {
            return null;
        }
        try {
            if (filterWord.isValid()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", filterWord.getId());
                jSONObject.put("name", filterWord.getName());
                jSONObject.put("is_selected", filterWord.getIsSelected());
                if (filterWord.hasSecondOptions()) {
                    JSONArray jSONArray = new JSONArray();
                    for (FilterWord filterWord2 : filterWord.getOptions()) {
                        jSONArray.put(NP(filterWord2));
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put("options", jSONArray);
                    }
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void NP(e05 e05Var) {
        this.oKp = e05Var;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.Pfm = 1;
        } else {
            this.Pfm = (int) d;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(seu seuVar) {
        this.QK = seuVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(AdSlot adSlot) {
        this.XS = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(UtC.EW ew) {
        this.ob = ew;
        com.bytedance.sdk.component.adexpress.EW.lc.Zd oEn = oEn();
        if (oEn != null && !vWG()) {
            com.bytedance.sdk.component.adexpress.EW.NP.NP.EW(oEn);
        }
        if (ew == null || TextUtils.isEmpty(ew.Jjt())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ypP.EW.NP.EW().EW(lUZ(), "ad");
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(XiW xiW) {
        this.KO = xiW;
        if (xiW == null || TextUtils.isEmpty(xiW.lc())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ypP.EW.NP.EW().EW(HWR(), "adv3");
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(e05 e05Var) {
        this.ktR = e05Var;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(ypP ypp) {
        this.YG = ypp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(Jjt jjt) {
        EW(jjt, UtC.bTk);
        String KW = KW(jjt.EW());
        if (!TextUtils.isEmpty(KW)) {
            jjt.NP(KW);
        }
        this.Mw = jjt;
    }

    private void EW(Jjt jjt, int i) {
        if (jjt != null) {
            try {
                if (TextUtils.isEmpty(jjt.EW())) {
                    return;
                }
                if (jjt.NP() == 0 && jjt.lc() == 0) {
                    jjt.EW(i);
                    jjt.NP(i);
                } else if (jjt.NP() == 0) {
                    if (jjt.lc() > i) {
                        jjt.NP(i);
                        jjt.EW(i);
                        return;
                    }
                    jjt.EW(jjt.lc());
                } else if (jjt.lc() == 0) {
                    if (jjt.NP() > i) {
                        jjt.NP(i);
                        jjt.EW(i);
                        return;
                    }
                    jjt.NP(jjt.NP());
                } else if (jjt.NP() > jjt.lc()) {
                    if (jjt.NP() > i) {
                        jjt.NP((int) (i / (jjt.NP() / jjt.lc())));
                        jjt.EW(i);
                    }
                } else if (jjt.lc() > i) {
                    jjt.EW((int) (i * (jjt.NP() / jjt.lc())));
                    jjt.NP(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(lc lcVar) {
        this.KW = lcVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(YB yb) {
        this.nY = yb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(FilterWord filterWord) {
        this.YB.add(filterWord);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(Map<String, Object> map) {
        this.ltG = map;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(float f) {
        this.Do = f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(com.bytedance.sdk.openadsdk.core.dms.EW ew) {
        this.YeO = ew;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(dms dmsVar) {
        this.nv = dmsVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.UtC
    public void EW(phC phc) {
        this.oPi = phc;
    }
}
