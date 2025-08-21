package com.bytedance.sdk.openadsdk.mediation.Zd.oIF;

import android.text.TextUtils;
import com.bytedance.JProtect;
import com.mbridge.msdk.MBridgeConstans;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
@JProtect
/* loaded from: classes.dex */
public class Jjt implements Comparable<Jjt> {
    private String AJB;
    private String EW;
    private int Jjt;
    private int KW;
    private boolean MsH;
    private int Mw;
    private String NP;
    private int PS;
    private boolean PVN;
    private int Ps;
    private YB UtC;
    private int Wd;
    private boolean XiW;
    private String YB;
    private int bTk;
    private int dZO;
    private int dms;
    private Map<String, String> du;
    private com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF fH;
    private int fg;
    private String lc;
    private int oIF;
    private String phC;
    private com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu rHn;
    private JSONObject rkJ;
    private int seu;
    private String ypP;
    private String Zd = "1";
    private String oA = MBridgeConstans.ENDCARD_URL_TYPE_PL;
    private int nY = 5000;

    public int AJB() {
        return this.Mw;
    }

    public boolean DF() {
        if (this.bTk == 3) {
            return true;
        }
        return false;
    }

    public com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF EW() {
        return this.fH;
    }

    public String Jjt() {
        return this.NP;
    }

    public boolean KW() {
        if (this.bTk == 1) {
            return true;
        }
        return false;
    }

    public boolean MP() {
        return com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().oA(this.EW);
    }

    public boolean MsH() {
        if (this.bTk == 2) {
            return true;
        }
        return false;
    }

    public String Mw() {
        return this.lc;
    }

    public com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu NP() {
        return this.rHn;
    }

    public int PS() {
        return this.bTk;
    }

    public Map<String, String> PVN() {
        return this.du;
    }

    public int Ps() {
        return this.oIF;
    }

    public boolean Uo() {
        return this.PVN;
    }

    public boolean UtC() {
        int i = this.bTk;
        if (i == 0 || i == 100 || (i == 1 && !this.MsH)) {
            return true;
        }
        return false;
    }

    public boolean WDI() {
        return this.MsH;
    }

    public String Wd() {
        return this.EW;
    }

    public YB XiW() {
        return this.UtC;
    }

    public int YB() {
        return this.PS;
    }

    public Jjt Zd() {
        ConcurrentHashMap concurrentHashMap;
        List<String> NP = com.bytedance.sdk.openadsdk.mediation.YB.dZO.NP();
        Jjt jjt = new Jjt();
        jjt.EW = this.EW;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mAdnetworkName");
        jjt.lc = this.lc;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mAdnetwokrSlotId");
        jjt.Zd = this.Zd;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mExchangeRate");
        jjt.oA = this.oA;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mEcpm");
        jjt.bTk = this.bTk;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mAdnetworkSlotType");
        jjt.oIF = this.oIF;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mLoadSort");
        jjt.dZO = this.dZO;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mShowSort");
        jjt.seu = this.seu;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mRitType");
        jjt.Jjt = this.Jjt;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "originType");
        jjt.fg = this.fg;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mSubAdType");
        jjt.AJB = this.AJB;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mLoaderAdapterName");
        jjt.YB = this.YB;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mWaterfallAbTestParam");
        jjt.ypP = this.ypP;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mServerBiddingExtra");
        jjt.dms = this.dms;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "adExpiredTime");
        jjt.Wd = this.Wd;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "ifReuseAds");
        jjt.Mw = this.Mw;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "ifPreRequest");
        jjt.PS = this.PS;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "ifIsReady");
        jjt.NP = this.NP;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mCustomAdnetworkName");
        Map<String, String> map = this.du;
        if (map == null || map.size() <= 0) {
            concurrentHashMap = null;
        } else {
            concurrentHashMap = new ConcurrentHashMap();
            concurrentHashMap.putAll(this.du);
        }
        jjt.du = concurrentHashMap;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mMultilevelSlotCpm");
        jjt.phC = this.phC;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mCustomAdapterJson");
        jjt.Ps = this.Ps;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mAdnRitTimingMode");
        jjt.fH = this.fH;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mIntervalFreqctlBean");
        jjt.rHn = this.rHn;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mIntervalPacingBean");
        jjt.XiW = this.XiW;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mBottom");
        jjt.PVN = this.PVN;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(NP, "mDef");
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.NP(NP, "WaterFallConfig");
        return jjt;
    }

    public String bTk() {
        return this.AJB;
    }

    public int dZO() {
        return this.Wd;
    }

    public String dms() {
        return this.Zd;
    }

    public double du() {
        YB yb = this.UtC;
        if (yb != null && !TextUtils.isEmpty(yb.bTk())) {
            try {
                return Double.valueOf(this.UtC.bTk()).doubleValue();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("WaterFallConfig", "getServerBiddingShowEcpm error " + e.toString());
            }
        }
        return -1.0d;
    }

    public String fH() {
        return this.YB;
    }

    public double fg() {
        YB yb = this.UtC;
        if (yb != null && !TextUtils.isEmpty(yb.oIF())) {
            try {
                return Double.valueOf(this.UtC.oIF()).doubleValue();
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("WaterFallConfig", "getServerBiddingLoadEcpm error " + e.toString());
            }
        }
        return -1.0d;
    }

    public boolean jio() {
        return this.XiW;
    }

    public boolean lc() {
        return this.Ps == 1;
    }

    public boolean nY() {
        if (this.bTk == 100) {
            return true;
        }
        return false;
    }

    public int oA() {
        return this.fg;
    }

    public int oIF() {
        return this.dms;
    }

    public double phC() {
        try {
            return Double.valueOf(this.oA).doubleValue() * Double.valueOf(this.Zd).doubleValue();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("WaterFallConfig", "getEcpm error " + e.toString());
            return 0.0d;
        }
    }

    public int rHn() {
        return this.dZO;
    }

    public String rkJ() {
        return this.ypP;
    }

    public int seu() {
        return this.Jjt;
    }

    public String toString() {
        return "WaterFallConfig{mAdnetworkName='" + this.EW + "', mCustomAdnetworkName='" + this.NP + "', mAdnetwokrSlotId='" + this.lc + "', mExchangeRate=" + this.Zd + ", mSlotEcpm=" + this.oA + ", mAdnetworkSlotType=" + this.bTk + ", mLoadSort=" + this.oIF + ", mShowSort=" + this.dZO + ", mBottom=" + this.XiW + ", mLL=" + this.MsH + ", mDef=" + this.PVN + '}';
    }

    public int uZU() {
        return this.nY;
    }

    public int vWG() {
        return this.KW;
    }

    public JSONObject xW() {
        return this.rkJ;
    }

    public int ypP() {
        return this.seu;
    }

    public void AJB(int i) {
        this.oIF = i;
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF oif) {
        this.fH = oif;
    }

    public void NP(int i) {
        this.fg = i;
    }

    public void YB(int i) {
        this.dZO = i;
    }

    public void bTk(int i) {
        this.Mw = i;
    }

    public void dZO(int i) {
        this.seu = i;
    }

    public void dms(int i) {
        this.nY = i;
    }

    public void lc(int i) {
        this.dms = i;
    }

    public void oA(int i) {
        this.Jjt = i;
    }

    public void oIF(int i) {
        this.PS = i;
    }

    public void seu(int i) {
        this.bTk = i;
    }

    public void ypP(int i) {
        this.KW = i;
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu seuVar) {
        this.rHn = seuVar;
    }

    public void NP(String str) {
        this.Zd = str;
    }

    public void bTk(String str) {
        if (TextUtils.isEmpty(str)) {
            str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        this.oA = str;
    }

    public void dZO(String str) {
        this.ypP = str;
    }

    public void lc(String str) {
        this.EW = str;
    }

    public void oA(String str) {
        this.lc = str;
    }

    public void oIF(String str) {
        this.YB = str;
    }

    public void seu(String str) {
        this.phC = str;
    }

    public void EW(int i) {
        this.Ps = i;
    }

    public void NP(boolean z) {
        this.PVN = z;
    }

    public void lc(boolean z) {
        this.MsH = z;
    }

    public void EW(String str) {
        this.AJB = str;
    }

    public void EW(YB yb) {
        this.UtC = yb;
    }

    public void EW(Map<String, String> map) {
        this.du = map;
    }

    @Override // java.lang.Comparable
    /* renamed from: EW */
    public int compareTo(Jjt jjt) {
        if (jjt != null && this.oIF <= jjt.Ps()) {
            return this.oIF < jjt.Ps() ? -1 : 0;
        }
        return 1;
    }

    public void EW(JSONObject jSONObject) {
        this.rkJ = jSONObject;
    }

    public void EW(boolean z) {
        this.XiW = z;
    }

    public void Zd(int i) {
        this.Wd = i;
    }

    public void Zd(String str) {
        this.NP = str;
    }
}
