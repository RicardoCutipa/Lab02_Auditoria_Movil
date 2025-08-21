package com.bytedance.sdk.openadsdk.mediation.Zd.oIF;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
@JProtect
/* loaded from: classes.dex */
public class oA {
    private long AJB;
    private int DF;
    private String EW;
    private String FEW;
    private long Jd;
    private int Jjt;
    private double KW;
    private int MP;
    private int MsH;
    private long Mw;
    private int NP;
    private int PS;
    private boolean PVN;
    private int Ps;
    private com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu Uo;
    private String UtC;
    private int WDI;
    private int Wd;
    private String XDO;
    private boolean XiW;
    private int Yx;
    private long Zd;
    private long bTk;
    private String dZO;
    private double dms;
    private String du;
    private int fH;
    private int fg;
    private int jio;
    private Jjt kso;
    private int lc;
    private int nY;
    private long oA;
    private long oIF;
    private int oKp;
    private int phC;
    private boolean pi;
    private boolean qcH;
    private String rHn;
    private long rkJ;
    private JSONObject uZU;
    private com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF vWG;
    private int xW;
    private List<Jjt> seu = new CopyOnWriteArrayList();
    private Map<Integer, List<Jjt>> YB = new HashMap();
    private List<Integer> ypP = new ArrayList();
    private int ktR = 5;
    private int vx = -1;
    private int Zw = -1;
    private double eZ = -1.0d;

    public int AJB() {
        return this.MsH;
    }

    public long DF() {
        return this.oIF;
    }

    public com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF EW() {
        return this.vWG;
    }

    @Nullable
    public Jjt FEW() {
        return this.kso;
    }

    public int Jjt() {
        return this.Jjt;
    }

    public long KW() {
        return this.bTk;
    }

    public int MP() {
        return this.nY;
    }

    public long MsH() {
        return this.oA;
    }

    public double Mw() {
        return this.dms;
    }

    public com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu NP() {
        return this.Uo;
    }

    public Map<Integer, List<Jjt>> PS() {
        HashMap hashMap = new HashMap();
        Map<Integer, List<Jjt>> map = this.YB;
        if (map != null) {
            for (Map.Entry<Integer, List<Jjt>> entry : map.entrySet()) {
                Integer key = entry.getKey();
                key.intValue();
                hashMap.put(key, new ArrayList(entry.getValue()));
            }
        }
        return hashMap;
    }

    public long PVN() {
        return this.Zd;
    }

    public boolean Ps() {
        return this.PVN;
    }

    public int Uo() {
        return this.MP;
    }

    public long UtC() {
        return this.Mw;
    }

    public List<Jjt> WDI() {
        return this.seu;
    }

    public int Wd() {
        return this.Ps;
    }

    public String XDO() {
        return this.XDO;
    }

    public int XiW() {
        return this.NP;
    }

    public String YB() {
        return this.rHn;
    }

    public int Yx() {
        return this.Yx;
    }

    public boolean Zd() {
        int i = this.MP;
        return i == 3 || i == 4;
    }

    public int Zw() {
        return this.Zw;
    }

    public boolean bTk() {
        return false;
    }

    public int dZO() {
        return this.WDI;
    }

    public long dms() {
        return this.rkJ;
    }

    public int du() {
        return this.PS;
    }

    public double eZ() {
        return this.eZ;
    }

    public List<Integer> fH() {
        return this.ypP;
    }

    public String fg() {
        return this.UtC;
    }

    public String jio() {
        return this.du;
    }

    public boolean kso() {
        return this.qcH;
    }

    public int ktR() {
        return this.ktR;
    }

    public boolean lc() {
        int i = this.jio;
        return i == 1 || i == 2;
    }

    public long nY() {
        return Math.max(this.AJB, 10000L);
    }

    public boolean oA() {
        return this.MP == 4;
    }

    public oA oIF() {
        List<String> EW = com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW();
        oA oAVar = new oA();
        oAVar.EW = this.EW;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mRitId");
        oAVar.NP = this.NP;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mRitType");
        oAVar.lc = this.lc;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mLookType");
        oAVar.Zd = this.Zd;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mMinWaitTime");
        oAVar.oA = this.oA;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mSbFetchTimeOut");
        oAVar.AJB = this.AJB;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mLayerTimeOut");
        oAVar.bTk = this.bTk;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mTotalTimeOut");
        oAVar.oIF = this.oIF;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mCacheTimeOut");
        oAVar.dZO = this.dZO;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mVersion");
        oAVar.Mw = this.Mw;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mWaterFallId");
        oAVar.Ps = this.Ps;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "reqType");
        oAVar.du = this.du;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mWaterfallAbTestParam");
        oAVar.PS = this.PS;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "segmentId");
        oAVar.UtC = this.UtC;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "segmentVersion");
        oAVar.fg = this.fg;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "preLoadSortControl");
        oAVar.phC = this.phC;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "preShowSortControl");
        oAVar.rHn = this.rHn;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "waterfallExtra");
        oAVar.fH = this.fH;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mMultilevelAfterP");
        oAVar.rkJ = this.rkJ;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mMultilevelTimeOut");
        oAVar.MsH = this.MsH;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mRefreshTime");
        oAVar.KW = this.KW;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mBidFloor");
        oAVar.MP = this.MP;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mParallelType");
        oAVar.xW = this.xW;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mReqParallelNum");
        oAVar.WDI = this.WDI;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mAdCount");
        oAVar.nY = this.nY;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "serverSideVerifyPreRequestTime");
        oAVar.DF = this.DF;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "serverSideRewardType");
        oAVar.vWG = this.vWG;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mIntervalFreqctlBean");
        oAVar.Uo = this.Uo;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mIntervalPacingBean");
        oAVar.jio = this.jio;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mWaterFallTimingMode");
        oAVar.Jd = this.Jd;
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.EW(EW, "mAdUnitCache");
        com.bytedance.sdk.openadsdk.mediation.YB.dZO.NP(EW, "AdsenseRitConfig");
        return oAVar;
    }

    public int oKp() {
        return this.oKp;
    }

    public boolean phC() {
        return this.XiW;
    }

    public boolean pi() {
        return this.pi;
    }

    public String qcH() {
        return this.FEW;
    }

    public String rHn() {
        return this.dZO;
    }

    public String rkJ() {
        return this.EW;
    }

    public double seu() {
        return this.KW;
    }

    public String toString() {
        return super.toString();
    }

    public long uZU() {
        return this.Jd;
    }

    public int vWG() {
        return this.xW;
    }

    public int vx() {
        return this.vx;
    }

    public int xW() {
        return this.DF;
    }

    public int ypP() {
        return this.fH;
    }

    private void Jjt(int i) {
        this.ktR = i;
    }

    @JProtect
    private static Long Mw(int i) {
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 5) {
                    if (i != 7 && i != 8) {
                        return 0L;
                    }
                }
            }
            return 0L;
        }
        return 1000L;
    }

    private void Wd(int i) {
        this.Yx = i;
    }

    private void dms(int i) {
        this.oKp = i;
    }

    public void AJB(int i) {
        this.DF = i;
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.Zd.bTk.oIF oif) {
        this.vWG = oif;
    }

    public void NP(int i) {
        this.WDI = i;
    }

    public void YB(int i) {
        this.MP = i;
    }

    public void Zd(int i) {
        this.fH = i;
    }

    public void bTk(int i) {
        this.PS = i;
    }

    public void dZO(int i) {
        this.lc = i;
    }

    public void lc(int i) {
        this.MsH = i;
    }

    public void oA(int i) {
        this.Ps = i;
    }

    public void seu(int i) {
        this.nY = i;
    }

    public void ypP(int i) {
        this.xW = i;
    }

    private void dZO(long j) {
        this.Jd = j;
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu seuVar) {
        this.Uo = seuVar;
    }

    public void NP(double d) {
        this.dms = d;
    }

    public void Zd(String str) {
        this.EW = str;
    }

    public void bTk(long j) {
        this.AJB = j;
    }

    public void lc(String str) {
        this.dZO = str;
    }

    public void oA(long j) {
        this.bTk = j;
    }

    private void dZO(String str) {
        this.XDO = str;
    }

    public void EW(int i) {
        this.jio = i;
    }

    public void NP(long j) {
        this.Mw = j;
    }

    public void Zd(long j) {
        this.oA = j;
    }

    public Jjt bTk(String str) {
        List<Jjt> list;
        if (!TextUtils.isEmpty(str) && (list = this.seu) != null && list.size() != 0) {
            for (Jjt jjt : this.seu) {
                if (str.equals(jjt.Mw())) {
                    return jjt;
                }
            }
        }
        return null;
    }

    public void lc(long j) {
        this.Zd = j;
    }

    public void oA(String str) {
        this.du = str;
    }

    private void Zd(boolean z) {
        this.pi = z;
    }

    private void lc(boolean z) {
        this.qcH = z;
    }

    public void EW(double d) {
        this.KW = d;
    }

    public void NP(String str) {
        this.UtC = str;
    }

    private static Map<String, String> Zd(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        try {
            Iterator<String> keys = jSONObject.keys();
            if (keys == null) {
                return null;
            }
            while (keys.hasNext()) {
                String next = keys.next();
                String optString = jSONObject.optString(next);
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(optString)) {
                    hashMap.put(next, optString);
                }
            }
            if (hashMap.size() == 0) {
                return null;
            }
            return hashMap;
        } catch (Exception unused) {
            return null;
        }
    }

    private void lc(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.vx = jSONObject.optInt("upper", -1);
            this.Zw = jSONObject.optInt("lower", -1);
        }
    }

    public void EW(String str) {
        this.rHn = str;
    }

    public void NP(boolean z) {
        this.PVN = z;
    }

    public void EW(long j) {
        this.rkJ = j;
    }

    public void NP(List<Jjt> list) {
        ArrayList arrayList;
        int rHn;
        this.seu = list;
        if (list == null) {
            return;
        }
        this.Wd = 0;
        this.YB.clear();
        this.ypP.clear();
        this.Jjt = this.seu.size();
        int i = -1000;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Jjt jjt = list.get(i2);
            if (jjt != null) {
                if (jjt.PS() != 100 && jjt.PS() != 0) {
                    if (jjt.Ps() != i) {
                        this.Wd++;
                        arrayList = new ArrayList();
                        rHn = jjt.Ps();
                    } else {
                        rHn = i;
                        arrayList = this.YB.get(Integer.valueOf(i));
                    }
                } else {
                    this.Wd++;
                    arrayList = new ArrayList();
                    rHn = jjt.rHn();
                }
                if (arrayList != null) {
                    arrayList.add(jjt);
                    this.YB.put(Integer.valueOf(rHn), arrayList);
                }
                i = rHn;
            }
        }
        this.ypP.addAll(this.YB.keySet());
    }

    @JProtect
    private static Long PS(int i) {
        if (i != 1 && i != 2) {
            if (i == 3) {
                return Long.valueOf((long) DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
            if (i != 5) {
                if (i != 7 && i != 8) {
                    return 10000L;
                }
                return Long.valueOf((long) TTAdConstant.AD_MAX_EVENT_TIME);
            }
        }
        return 10000L;
    }

    public void EW(boolean z) {
        this.XiW = z;
    }

    public void lc(double d) {
        this.eZ = d;
    }

    public void EW(List<Jjt> list) {
        int i;
        List<Jjt> list2;
        this.seu = list;
        if (list == null) {
            return;
        }
        this.Wd = 0;
        this.YB.clear();
        this.ypP.clear();
        this.Jjt = this.seu.size();
        int i2 = -1000;
        for (int i3 = 0; i3 < list.size(); i3++) {
            Jjt jjt = list.get(i3);
            if (jjt != null) {
                if (jjt.Ps() != i2) {
                    this.Wd++;
                    list2 = new ArrayList<>();
                    i = jjt.Ps();
                } else {
                    i = i2;
                    list2 = this.YB.get(Integer.valueOf(i2));
                }
                if (list2 != null) {
                    list2.add(jjt);
                    this.YB.put(Integer.valueOf(i), list2);
                }
                i2 = i;
            }
        }
        this.ypP.addAll(this.YB.keySet());
    }

    public void EW(JSONObject jSONObject) {
        this.uZU = jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x045d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @com.bytedance.JProtect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA NP(org.json.JSONObject r27) {
        /*
            Method dump skipped, instructions count: 1169
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA.NP(org.json.JSONObject):com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA");
    }

    public void oIF(int i) {
        this.NP = i;
    }

    public void oIF(long j) {
        this.oIF = j;
    }

    private void oIF(String str) {
        this.FEW = str;
    }
}
