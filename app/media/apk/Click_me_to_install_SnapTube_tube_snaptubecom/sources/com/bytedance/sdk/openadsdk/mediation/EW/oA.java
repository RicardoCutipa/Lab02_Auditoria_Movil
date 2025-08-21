package com.bytedance.sdk.openadsdk.mediation.EW;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.UtC;
import com.bytedance.sdk.openadsdk.mediation.YB.Wd;
import com.bytedance.sdk.openadsdk.mediation.YB.fH;
import com.bytedance.sdk.openadsdk.mediation.YB.rHn;
import com.bytedance.sdk.openadsdk.mediation.Zd.EW.NP;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.YB;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.ypP;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.vungle.ads.internal.protos.Sdk;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class oA {
    private boolean DF;
    protected String EW;
    private int KW;
    private int MP;
    private int MsH;
    private EW Mw;
    protected Jjt NP;
    private String PS;
    private int PVN;
    private String Ps;
    private boolean Uo;
    private int UtC;
    private int WDI;
    private int XiW;
    protected com.bytedance.sdk.openadsdk.mediation.NP.lc Zd;
    protected com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP bTk;
    public PAGMAdapter dZO;
    private int du;
    private long fH;
    private double fg;
    private com.bytedance.sdk.openadsdk.mediation.Zd.EW.NP kso;
    protected YB lc;
    private String nY;
    protected ypP oA;
    protected int oIF;
    private String phC;
    private long rHn;
    private int rkJ;
    private com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA uZU;
    private boolean xW;
    private final int seu = 6;
    private final String AJB = "adload_ads";
    private final String YB = "adload_ad";
    private final String ypP = MetricTracker.Action.FAILED;
    private final String dms = "ad_video_cache";
    private boolean Wd = false;
    private boolean Jjt = false;
    private volatile long jio = -1;
    private String vWG = "1";
    private final NP.EW qcH = new NP.EW();

    /* loaded from: classes.dex */
    public interface EW {
        void EW();

        void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew, bTk btk);

        void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, bTk btk);

        void EW(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, bTk btk);
    }

    /* loaded from: classes.dex */
    public class NP implements Runnable {
        private String NP;
        private List<com.bytedance.sdk.openadsdk.mediation.lc.lc> Zd;
        private String bTk;
        private com.bytedance.sdk.openadsdk.mediation.lc.lc lc;
        private com.bytedance.sdk.openadsdk.mediation.NP.EW oA;
        private boolean oIF;

        public NP(String str, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, com.bytedance.sdk.openadsdk.mediation.NP.EW ew, String str2, boolean z) {
            this.NP = str;
            this.lc = lcVar;
            this.Zd = list;
            this.oA = ew;
            this.bTk = str2;
            this.oIF = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            oA oAVar;
            int i2;
            String str;
            String str2;
            if (oA.this.kso != null) {
                if (!"adload_ads".equals(this.NP) && !"adload_ad".equals(this.NP)) {
                    if (MetricTracker.Action.FAILED.equals(this.NP)) {
                        oA.this.kso.EW(oA.this.qcH, 3);
                    }
                } else {
                    oA.this.kso.EW(oA.this.qcH, 2);
                }
            }
            if (oA.this.Mw != null) {
                bTk btk = new bTk();
                btk.NP(oA.this.Zd.MsH()).EW(oA.this.MP).lc(oA.this.KW).Zd(oA.this.UtC).oA(oA.this.du).NP(oA.this.NP.Wd()).EW(oA.this.oIF()).lc(oA.this.nY);
                com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = null;
                if (!"adload_ads".equals(this.NP) && !"adload_ad".equals(this.NP)) {
                    if (MetricTracker.Action.FAILED.equals(this.NP)) {
                        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = this.lc;
                        if (lcVar2 != null) {
                            String valueOf = String.valueOf(lcVar2.MsH());
                            str2 = this.lc.Wd();
                            str = valueOf;
                        } else {
                            str = null;
                            str2 = null;
                        }
                        if (oA.this.KW != 2 && this.oIF) {
                            com.bytedance.sdk.openadsdk.mediation.NP.EW ew = this.oA;
                            oA oAVar2 = oA.this;
                            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(ew, oAVar2.Zd, oAVar2.NP, oAVar2.rkJ, oA.this.XiW, oA.this.PVN, oA.this.dZO(), oA.this.fH, str, str2, this.bTk);
                        } else {
                            com.bytedance.sdk.openadsdk.mediation.NP.EW ew2 = this.oA;
                            oA oAVar3 = oA.this;
                            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(ew2, oAVar3.Zd, oAVar3.NP, oAVar3.rkJ, oA.this.XiW, oA.this.PVN, oA.this.dZO(), oA.this.fH);
                        }
                        if (this.oA != null) {
                            if (com.bytedance.sdk.openadsdk.mediation.lc.NP.NP) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(oA.this.PS, "fill_fail"));
                                sb.append("AdNetWorkName[");
                                sb.append(oA.this.bTk());
                                sb.append("] AdUnitId[");
                                sb.append(oA.this.nY);
                                sb.append("] AdType[");
                                oA oAVar4 = oA.this;
                                com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar3 = oAVar4.Zd;
                                String oA = oAVar4.oA();
                                int MsH = oA.this.Zd.MsH();
                                int i3 = oA.this.MP;
                                oA oAVar5 = oA.this;
                                sb.append(oAVar4.EW(lcVar3, oA, com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(MsH, i3, oAVar5.NP, oAVar5.Zd.Wd())));
                                sb.append("] Request failure (loadsort =");
                                sb.append(oA.this.UtC);
                                sb.append(", showsort =");
                                sb.append(oA.this.du);
                                sb.append("), error =");
                                sb.append(this.oA.lc);
                                sb.append(",msg=");
                                sb.append(this.oA.Zd);
                                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, sb.toString());
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(oA.this.PS, "fill_fail"));
                                sb2.append("AdNetWorkName[");
                                sb2.append(oA.this.bTk());
                                sb2.append("] AdType[");
                                oA oAVar6 = oA.this;
                                com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar4 = oAVar6.Zd;
                                String oA2 = oAVar6.oA();
                                int MsH2 = oA.this.Zd.MsH();
                                int i4 = oA.this.MP;
                                oA oAVar7 = oA.this;
                                sb2.append(oAVar6.EW(lcVar4, oA2, com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(MsH2, i4, oAVar7.NP, oAVar7.Zd.Wd())));
                                sb2.append("] requested failure error = ");
                                sb2.append(this.oA.lc);
                                sb2.append(",msg=");
                                sb2.append(this.oA.Zd);
                                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, sb2.toString());
                            }
                            if (oA.this.NP != null) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(this.oA.lc);
                                String sb4 = sb3.toString();
                                String EW = oA.this.EW(this.oA.Zd);
                                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, "errorCode = " + sb4 + " errorCodeList = " + EW);
                                com.bytedance.sdk.openadsdk.mediation.Zd.bTk.lc EW2 = com.bytedance.sdk.openadsdk.mediation.Zd.bTk.lc.EW();
                                String Wd = oA.this.NP.Wd();
                                String Mw = oA.this.NP.Mw();
                                oA oAVar8 = oA.this;
                                EW2.EW(Wd, Mw, oAVar8.EW(oAVar8.NP.Wd(), sb4, EW));
                            }
                        }
                        if (oA.this.Mw != null) {
                            oA.this.Mw.EW(this.oA, btk);
                            return;
                        }
                        return;
                    } else if ("ad_video_cache".equals(this.NP)) {
                        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar5 = this.lc;
                        if (lcVar5 != null && ((i2 = (oAVar = oA.this).oIF) == 10 || i2 == 8 || i2 == 7)) {
                            oAVar.lc(lcVar5);
                            com.bytedance.sdk.openadsdk.mediation.NP.EW ew3 = this.oA;
                            if (ew3 != null && ew3.EW == 30010 && oA.this.YB()) {
                                com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.EW.oA.NP.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        NP.this.lc.NP(true);
                                        NP np = NP.this;
                                        oA.this.NP(np.lc);
                                        if (oA.this.EW()) {
                                            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar6 = NP.this.lc;
                                            oA oAVar9 = oA.this;
                                            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(lcVar6, oAVar9.Zd, oAVar9.NP);
                                        }
                                        if (oA.this.Mw != null) {
                                            oA.this.Mw.EW();
                                        }
                                    }
                                }, 1000L);
                                return;
                            }
                            this.lc.NP(true);
                            oA.this.NP(this.lc);
                            if (oA.this.EW()) {
                                com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar6 = this.lc;
                                oA oAVar9 = oA.this;
                                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(lcVar6, oAVar9.Zd, oAVar9.NP);
                            }
                            if (oA.this.Mw != null) {
                                oA.this.Mw.EW();
                                return;
                            }
                            return;
                        }
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(oA.this.PS, "fill") + "onAdVideoCache-----ttAd=" + this.lc);
                        return;
                    } else {
                        return;
                    }
                }
                boolean equals = "adload_ads".equals(this.NP);
                int i5 = Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE;
                if (equals) {
                    List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list = this.Zd;
                    if (list != null) {
                        i = list.size();
                    } else {
                        i = 0;
                    }
                    List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2 = this.Zd;
                    if (list2 != null && list2.size() > 0) {
                        i5 = 20000;
                    }
                    for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar7 : this.Zd) {
                        if (lcVar7 != null) {
                            oA.this.lc(lcVar7);
                            if (lcVar == null) {
                                lcVar = lcVar7;
                            }
                        }
                    }
                    if (!oA.this.NP() && !oA.this.lc() && !oA.this.EW()) {
                        oA.this.EW(i5, lcVar, i, this.bTk);
                    } else {
                        for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar8 : this.Zd) {
                            if (lcVar8 != null) {
                                oA.this.EW(i5, lcVar8, 1, this.bTk);
                            }
                        }
                    }
                    if (oA.this.Mw != null) {
                        oA.this.Mw.EW(this.Zd, btk);
                    }
                    if (oA.this.EW() && !rHn.NP(this.Zd)) {
                        oA oAVar10 = oA.this;
                        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.Zd.get(0), oAVar10.Zd, oAVar10.NP, oAVar10.fH);
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar9 = this.lc;
                if (lcVar9 != null) {
                    i5 = 20000;
                }
                oA.this.lc(lcVar9);
                oA.this.EW(i5, this.lc, 1, this.bTk);
                if (oA.this.Mw != null) {
                    oA.this.Mw.EW(this.lc, btk);
                }
                if (oA.this.EW()) {
                    com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar10 = this.lc;
                    oA oAVar11 = oA.this;
                    com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(lcVar10, oAVar11.Zd, oAVar11.NP, oAVar11.fH);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String EW(String str, String str2, String str3) {
        return str2;
    }

    public abstract void EW(Context context, Map<String, Object> map);

    public abstract String dZO();

    public abstract void seu();

    /* JADX INFO: Access modifiers changed from: private */
    public boolean YB() {
        boolean oA = UtC.oA(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
        boolean Zd = UtC.Zd(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Jjt()) {
            return oA || Zd;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        Jjt jjt;
        if (lcVar == null) {
            return;
        }
        int i = this.KW;
        if (i == 0 || i == 100) {
            double d = this.fg;
            if (d != 0.0d) {
                lcVar.EW(d);
            }
        }
        if (EW() && (jjt = this.NP) != null) {
            lcVar.NP(jjt.du());
            lcVar.lc(this.NP.fg());
            if (this.NP.XiW() != null) {
                lcVar.lc(this.NP.XiW().lc());
                lcVar.Zd(this.NP.XiW().Zd());
                lcVar.EW(this.NP.XiW().AJB());
                lcVar.NP(this.NP.XiW().YB());
                lcVar.EW(this.NP.XiW().EW());
            }
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.uZU;
        if (oAVar != null) {
            lcVar.dms(oAVar.du());
            lcVar.PS(this.uZU.qcH());
        }
        lcVar.AJB(this.KW);
        lcVar.ypP(this.UtC);
        lcVar.YB(this.du);
        lcVar.dms(dZO());
        Jjt jjt2 = this.NP;
        lcVar.YB(jjt2 != null ? jjt2.Wd() : oA());
        Jjt jjt3 = this.NP;
        lcVar.ypP(jjt3 != null ? jjt3.Jjt() : null);
        lcVar.seu(this.Ps);
        lcVar.AJB(this.vWG);
        lcVar.Jjt(this.nY);
        lcVar.Wd(this.PS);
        lcVar.NP("waterfall_abtest", this.EW);
        lcVar.dZO(com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(oA()));
        lcVar.Zd(this.XiW);
        lcVar.oA(this.PVN);
        lcVar.oA(this.phC);
        lcVar.bTk(this.XiW);
        lcVar.oIF(this.PVN);
        Jjt jjt4 = this.NP;
        lcVar.lc(jjt4 != null ? jjt4.seu() : -1);
        lcVar.NP(this.MP);
        lcVar.seu(this.oIF);
        lcVar.Zd(this.NP.Uo());
        lcVar.oA(this.NP.WDI());
        lcVar.bTk(this.NP.jio());
        lcVar.lc(this.Uo);
        fH.EW(lcVar, this.NP, this.Zd, false);
        ypP ypp = this.oA;
        if (ypp != null) {
            lcVar.NP("if_test", Integer.valueOf(ypp.NP));
            lcVar.NP("server_bidding_extra", this.oA.EW);
        }
        YB yb = this.lc;
        if (yb == null || yb.NP() == null) {
            return;
        }
        lcVar.EW("extra_data_and_no_parse", this.lc.NP());
    }

    public NP.EW AJB() {
        return this.qcH;
    }

    public final String Zd() {
        return this.nY;
    }

    public String bTk() {
        if (this.NP != null) {
            if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().oA(this.NP.Wd())) {
                return this.NP.Jjt() + "_" + this.NP.Wd();
            }
            return oA();
        }
        return oA();
    }

    public String oA() {
        Jjt jjt = this.NP;
        if (jjt != null) {
            if (this.Uo) {
                return jjt.Jjt();
            }
            return jjt.Wd();
        }
        return "";
    }

    public String oIF() {
        if (this.NP == null || !com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().oA(this.NP.Wd())) {
            return null;
        }
        return this.NP.Jjt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        if (this.KW != 2 && lcVar != null) {
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.Zd, lcVar, this.NP);
        }
        if (com.bytedance.sdk.openadsdk.mediation.lc.NP.NP) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.PS, "fill") + "AdNetWorkName[" + bTk() + "] AdUnitId[" + this.nY + "] AdType[" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(this.Zd.MsH(), this.MP, this.NP, this.Zd.Wd()) + "] Video cache success (loadsort =" + this.UtC + ", showsort =" + this.du + ")");
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.PS, "fill") + "AdNetWorkName[" + bTk() + "] AdType[" + com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(this.Zd.MsH(), this.MP, this.NP, this.Zd.Wd()) + "] Video cache successful ");
    }

    public final void EW(@NonNull Context context, @NonNull Jjt jjt, @NonNull Map<String, Object> map, @NonNull com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, ypP ypp, int i, com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP np, PAGMAdapter pAGMAdapter, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar, com.bytedance.sdk.openadsdk.mediation.Zd.EW.NP np2) {
        JSONObject NP2;
        this.Wd = false;
        this.Jjt = false;
        this.NP = jjt;
        this.PS = lcVar.Jjt();
        this.MsH = lcVar.phC();
        this.phC = lcVar.qcH();
        this.oIF = lcVar.MsH();
        this.MP = jjt.oA();
        this.UtC = jjt.Ps();
        this.du = jjt.rHn();
        this.nY = jjt.Mw();
        this.lc = jjt.XiW();
        this.Ps = jjt.dms();
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.lc EW2 = com.bytedance.sdk.openadsdk.mediation.AJB.EW.EW().EW(oA());
        if (EW2 != null && (NP2 = EW2.NP()) != null) {
            this.vWG = NP2.optString("usd_unit_type", "1");
        }
        this.Zd = lcVar;
        this.oA = ypp;
        this.KW = jjt.PS();
        this.EW = jjt.fH();
        this.rkJ = i;
        this.bTk = np;
        this.dZO = pAGMAdapter;
        this.uZU = oAVar;
        this.Uo = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().oA(jjt.Wd());
        Object obj = map.get("key_mediation_rit_req_type");
        this.XiW = obj != null ? ((Integer) obj).intValue() : 1;
        Object obj2 = map.get("key_mediation_rit_req_type_src");
        this.PVN = obj2 != null ? ((Integer) obj2).intValue() : 1;
        Object obj3 = map.get("key_is_from_developer_req");
        this.xW = obj3 != null && ((Boolean) obj3).booleanValue();
        Object obj4 = map.get("key_requestwfb_ms");
        long longValue = obj4 instanceof Long ? ((Long) obj4).longValue() : -1L;
        Object obj5 = map.get("const_is_custom");
        boolean z = obj5 != null && ((Boolean) obj5).booleanValue();
        if (!jjt.MsH()) {
            this.WDI = this.XiW == 4 ? 3 : 0;
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(jjt, lcVar, dZO(), this.xW, this.WDI, i, this.XiW, this.PVN, (com.bytedance.sdk.openadsdk.mediation.NP.EW) null, longValue);
        }
        if (!EW() && !NP() && !lc()) {
            this.fg = jjt.phC();
        } else {
            this.fg = 0.0d;
        }
        this.rHn = System.currentTimeMillis();
        if (!z) {
            com.bytedance.sdk.openadsdk.mediation.Zd.lc.EW.EW.EW().Zd(jjt.Mw(), dZO());
        }
        if (np2 != null) {
            try {
                this.kso = np2;
                NP.EW ew = this.qcH;
                ew.EW = this.nY;
                np2.EW(ew);
            } catch (Throwable th) {
                EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW("ADN request ad crash, " + th.getMessage()));
                return;
            }
        }
        EW(context, map);
    }

    public boolean NP() {
        return this.KW == 1;
    }

    public boolean lc() {
        return this.KW == 3;
    }

    public void EW(boolean z) {
        this.DF = z;
    }

    public final void EW(EW ew) {
        this.Mw = ew;
    }

    public final void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        int i;
        if (this.jio == -1) {
            this.jio = SystemClock.elapsedRealtime();
        }
        if (lcVar != null) {
            lcVar.AJB(this.KW);
            lcVar.seu(this.Ps);
            lcVar.AJB(this.vWG);
            lcVar.EW(SystemClock.elapsedRealtime());
            fH.EW(lcVar, this.NP, this.Zd, true);
            if (this.Zd != null && ((i = this.KW) == 1 || i == 3)) {
                int vWG = this.NP.vWG();
                if (vWG > 0 && vWG > lcVar.MsH()) {
                    EW(lcVar, new com.bytedance.sdk.openadsdk.mediation.NP.EW(95101, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(95101)), true);
                    return;
                } else if (!this.NP.jio()) {
                    double oA = this.Zd.oA();
                    if (oA > 0.0d && oA > lcVar.MsH()) {
                        EW(lcVar, new com.bytedance.sdk.openadsdk.mediation.NP.EW(50100, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(50100)), true);
                        return;
                    }
                }
            }
        }
        if (this.Wd) {
            return;
        }
        this.Wd = true;
        this.fH = System.currentTimeMillis() - this.rHn;
        EW("adload_ad", lcVar, (List<com.bytedance.sdk.openadsdk.mediation.lc.lc>) null, (com.bytedance.sdk.openadsdk.mediation.NP.EW) null, true);
        Jjt jjt = this.NP;
        if (jjt != null && jjt.ypP() == 10 && this.MP == 1) {
            EW(lcVar, (com.bytedance.sdk.openadsdk.mediation.NP.EW) null);
        }
    }

    public final void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
        EW((com.bytedance.sdk.openadsdk.mediation.lc.lc) null, ew, true);
    }

    private final void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.EW ew, boolean z) {
        this.Jjt = true;
        if (this.Wd) {
            return;
        }
        this.Wd = true;
        this.fH = System.currentTimeMillis() - this.rHn;
        EW(MetricTracker.Action.FAILED, lcVar, (List<com.bytedance.sdk.openadsdk.mediation.lc.lc>) null, ew, z);
    }

    public final void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
        if (this.Jjt) {
            return;
        }
        EW("ad_video_cache", lcVar, (List<com.bytedance.sdk.openadsdk.mediation.lc.lc>) null, ew, true);
    }

    private void EW(String str, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, com.bytedance.sdk.openadsdk.mediation.NP.EW ew, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new NP(str, lcVar, list, ew, Wd.EW(this.NP) ? Wd.NP(Thread.currentThread().getStackTrace()) : null, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String EW(String str) {
        ArrayList<String> arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        int i = 0;
        while (true) {
            if (i >= charArray.length) {
                break;
            }
            char c = charArray[i];
            if (c >= '0' && c <= '9') {
                sb.append(c);
                if (i == charArray.length - 1) {
                    arrayList.add(sb.toString());
                    break;
                }
            } else if (sb.length() > 0) {
                arrayList.add(sb.toString());
                sb.delete(0, sb.length());
            }
            if (arrayList.size() > 0) {
                return (String) arrayList.get(0);
            }
            i++;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : arrayList) {
            sb2.append(str2);
            sb2.append("_");
        }
        if (sb2.length() > 0) {
            sb2.delete(sb2.length() - 1, sb2.length());
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(int i, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, int i2, String str) {
        String str2 = i == 20000 ? "load success" : "The request was successful, but no ads are available";
        boolean z = this.DF;
        if (this.KW != 2 && lcVar != null) {
            com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(lcVar, i, str2, this.fH, this.Zd, this.rkJ, i2, z ? 1 : 0, str, this.jio != -1 ? SystemClock.elapsedRealtime() - this.jio : -1L, "");
        }
        if (com.bytedance.sdk.openadsdk.mediation.lc.NP.NP) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.PS, "fill") + "AdNetWorkName[" + bTk() + "] AdUnitId[" + this.nY + "] AdType[" + EW(this.Zd, oA(), com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(this.Zd.MsH(), this.MP, this.NP, this.Zd.Wd())) + "] Request success (loadSort =" + this.UtC + ", showSort =" + this.du + ")");
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.PS, "fill") + "AdNetWorkName[" + bTk() + "] AdType[" + EW(this.Zd, oA(), com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(this.Zd.MsH(), this.MP, this.NP, this.Zd.Wd())) + "] successful request ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, String str, String str2) {
        return lcVar == null ? "" : str2;
    }

    public boolean EW() {
        return this.KW == 2;
    }
}
